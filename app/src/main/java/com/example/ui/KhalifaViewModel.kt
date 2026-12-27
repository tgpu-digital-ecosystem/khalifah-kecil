package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundEffects
import com.example.data.AppLanguage
import com.example.data.AppScreen
import com.example.data.AudioSettings
import com.example.data.BuildingType
import com.example.data.CharacterConfig
import com.example.data.ChildProfile
import com.example.data.CropPlot
import com.example.data.CropType
import com.example.data.GameCatalog
import com.example.data.InventionEntry
import com.example.data.KhalifaAppState
import com.example.data.LocalGameRepository
import com.example.data.MissionDef
import com.example.data.MissionRecord
import com.example.data.PlacedBuilding
import com.example.data.isMissionPlayable
import com.example.data.WorldRegion
import com.example.data.defaultVillageBuildings
import kotlinx.coroutines.delay
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class KhalifaViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = LocalGameRepository(application.applicationContext)

    private val _state = MutableStateFlow(KhalifaAppState())
    val state: StateFlow<KhalifaAppState> = _state.asStateFlow()

    private val _currentScreen = MutableStateFlow(AppScreen.WELCOME)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val _selectedRegion = MutableStateFlow(WorldRegion.MY_VILLAGE)
    val selectedRegion: StateFlow<WorldRegion> = _selectedRegion.asStateFlow()

    private val _activeMission = MutableStateFlow<MissionDef?>(null)
    val activeMission: StateFlow<MissionDef?> = _activeMission.asStateFlow()

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    private val _celebrationBanner = MutableStateFlow<String?>(null)
    val celebrationBanner: StateFlow<String?> = _celebrationBanner.asStateFlow()

    private sealed interface StorageCommand {
        data class Save(val state: KhalifaAppState) : StorageCommand
        data object Delete : StorageCommand
    }
    private val storageCommands = Channel<StorageCommand>(Channel.UNLIMITED)
    private val _ready = MutableStateFlow(false)
    val ready: StateFlow<Boolean> = _ready.asStateFlow()
    private val _freshLocalSetup = MutableStateFlow(false)
    val freshLocalSetup: StateFlow<Boolean> = _freshLocalSetup.asStateFlow()
    private var deleting = false
    private var deletionBlocked = false

    init {
        viewModelScope.launch {
            val loaded = try {
                repository.loadState().also { state ->
                    _freshLocalSetup.value = !state.parentConsentGiven && !repository.hasStoredRecords()
                }
            } catch (error: kotlinx.coroutines.CancellationException) {
                throw error
            } catch (_: Exception) {
                deletionBlocked = true
                _toastMessage.value = "Local data could not be opened or erased. Existing records are locked. A guardian may retry erasing local data."
                KhalifaAppState()
            }
            _state.value = loaded
            SoundEffects.syncAmbient(loaded.parentConsentGiven && loaded.audioSettings.ambientEnabled)
            if (loaded.hasEnteredWorld && loaded.parentConsentGiven) {
                _currentScreen.value = AppScreen.VILLAGE
            }
            _ready.value = true
            for (command in storageCommands) {
                try {
                    when (command) {
                        is StorageCommand.Save -> repository.saveState(command.state)
                        StorageCommand.Delete -> {
                            val reset = repository.deleteAllData()
                            _activeMission.value = null
                            _celebrationBanner.value = null
                            _toastMessage.value = null
                            _selectedRegion.value = WorldRegion.MY_VILLAGE
                            _currentScreen.value = AppScreen.WELCOME
                            deletionBlocked = false
                            _state.value = reset
                            _freshLocalSetup.value = true
                        }
                    }
                } catch (error: kotlinx.coroutines.CancellationException) {
                    throw error
                } catch (_: Exception) {
                    if (command == StorageCommand.Delete) {
                        // Do not resurrect partially erased state. Only authenticated erase may retry.
                        deletionBlocked = true
                        _freshLocalSetup.value = false
                        _state.update { it.copy(parentConsentGiven = false) }
                        _currentScreen.value = AppScreen.WELCOME
                        _activeMission.value = null
                        _toastMessage.value = "Deletion incomplete. Authenticate and retry erasing local data."
                    } else {
                        _toastMessage.value = "Local storage operation failed. Please retry."
                    }
                } finally {
                    if (command == StorageCommand.Delete) deleting = false
                }
            }
        }
        // Gentle playtime break timer (ticks once per minute while app is alive)
        viewModelScope.launch {
            while (true) {
                delay(60_000L)
                _state.update { s ->
                    val nextMinutes = s.sessionMinutesPlayed + 1
                    val shouldShow = s.audioSettings.breakRemindersEnabled &&
                        nextMinutes >= s.audioSettings.dailyLimitMinutes &&
                        !s.breakReminderShown
                    s.copy(sessionMinutesPlayed = nextMinutes, breakReminderShown = s.breakReminderShown || shouldShow)
                }
            }
        }
    }

    override fun onCleared() {
        SoundEffects.stopAmbient()
        super.onCleared()
    }

    fun dismissBreakReminder() {
        _state.update { it.copy(breakReminderShown = false) }
    }

    fun clearToast() {
        _toastMessage.value = null
    }

    fun clearCelebration() {
        _celebrationBanner.value = null
    }

    fun navigate(screen: AppScreen) {
        if (!_ready.value || deleting || !_state.value.parentConsentGiven) return
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
        _currentScreen.value = screen
    }

    fun enterWorld(name: String, age: Int) {
        if (!_ready.value || deleting || !_state.value.parentConsentGiven) return
        val cleanName = name.trim().ifEmpty { "Explorer" }.take(24)
        updateState(persist = true) { s ->
            val active = s.activeProfile.copy(name = cleanName, age = age.coerceIn(4, 12))
            s.copy(
                hasEnteredWorld = true,
                profiles = s.profiles.map { if (it.id == active.id) active else it }
            )
        }
        SoundEffects.playMissionChime(_state.value.audioSettings.sfxEnabled)
        _currentScreen.value = AppScreen.VILLAGE
    }

    fun setLanguage(lang: AppLanguage) {
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
        updateState(persist = true) { it.copy(language = lang) }
    }

    fun selectRegion(region: WorldRegion) {
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
        _selectedRegion.value = region
    }

    fun openMission(mission: MissionDef) {
        if (!_ready.value || deleting || deletionBlocked || !_state.value.parentConsentGiven || !isMissionPlayable(mission)) return
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
        _activeMission.value = mission
    }

    fun closeMission() {
        _activeMission.value = null
    }

    fun updateCharacter(config: CharacterConfig, newName: String? = null) {
        updateActiveProfile { p ->
            p.copy(
                name = if (!newName.isNullOrBlank()) newName.trim().take(24) else p.name,
                character = config,
                resources = p.resources.copy(xp = p.resources.xp + 10)
            )
        }
        SoundEffects.playMissionChime(_state.value.audioSettings.sfxEnabled)
        _toastMessage.value = when (_state.value.language) {
            AppLanguage.EN -> "Explorer saved! +10 XP"
            AppLanguage.MS -> "Watak disimpan! +10 XP"
            AppLanguage.AR -> "تم حفظ شخصيتك! +10 خبرة"
        }
    }

    fun placeOrUpdateBuilding(gridX: Int, gridY: Int, type: BuildingType): Boolean {
        if (gridX !in 0..5 || gridY !in 0..5) return false
        val p = _state.value.activeProfile
        val existing = p.buildings.firstOrNull { it.gridX == gridX && it.gridY == gridY }
        if (existing != null) {
            updateActiveProfile { prof ->
                prof.copy(
                    buildings = prof.buildings.map {
                        if (it.id == existing.id) it.copy(tintIndex = (it.tintIndex + 1) % 5) else it
                    }
                )
            }
            SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
            return true
        }
        if (p.resources.coins < type.coinCost || p.resources.wood < type.woodCost) {
            SoundEffects.playGentleHint(_state.value.audioSettings.sfxEnabled)
            _toastMessage.value = com.example.data.UiStrings.notEnoughResources(_state.value.language)
            return false
        }
        val newBuilding = PlacedBuilding(
            id = "b-${System.currentTimeMillis()}-${gridX}-${gridY}",
            type = type,
            gridX = gridX,
            gridY = gridY,
            tintIndex = 0,
            level = 1
        )
        updateActiveProfileWithProgression { prof ->
            prof.copy(
                buildings = prof.buildings + newBuilding,
                resources = prof.resources.copy(
                    coins = prof.resources.coins - type.coinCost,
                    wood = prof.resources.wood - type.woodCost,
                    xp = prof.resources.xp + 20
                )
            )
        }
        SoundEffects.playBuildThud(_state.value.audioSettings.sfxEnabled)
        return true
    }

    fun upgradeBuilding(buildingId: String): Boolean {
        val p = _state.value.activeProfile
        val target = p.buildings.firstOrNull { it.id == buildingId } ?: return false
        if (target.level >= 3) {
            _toastMessage.value = when (_state.value.language) {
                AppLanguage.EN -> "Already at Master Tier 3!"
                AppLanguage.MS -> "Sudah mencapai Tahap 3!"
                AppLanguage.AR -> "المبنى في المستوى الأعلى 3 بالفعل!"
            }
            return false
        }
        val cCost = target.upgradeCoinCost
        val wCost = target.upgradeWoodCost
        val clCost = target.upgradeClayCost
        if (p.resources.coins < cCost || p.resources.wood < wCost || p.resources.clay < clCost) {
            SoundEffects.playGentleHint(_state.value.audioSettings.sfxEnabled)
            _toastMessage.value = when (_state.value.language) {
                AppLanguage.EN -> "Need $cCost Coins, $wCost Wood, $clCost Clay to upgrade."
                AppLanguage.MS -> "Perlukan $cCost Syiling, $wCost Kayu, $clCost Tanah Liat."
                AppLanguage.AR -> "تحتاج $cCost عملة و $wCost خشب و $clCost طين للتطوير."
            }
            return false
        }
        updateActiveProfileWithProgression { prof ->
            prof.copy(
                buildings = prof.buildings.map {
                    if (it.id == buildingId) it.copy(level = (it.level + 1).coerceAtMost(3)) else it
                },
                resources = prof.resources.copy(
                    coins = prof.resources.coins - cCost,
                    wood = prof.resources.wood - wCost,
                    clay = prof.resources.clay - clCost,
                    xp = prof.resources.xp + 35
                )
            )
        }
        SoundEffects.playUpgradeFanfare(_state.value.audioSettings.sfxEnabled)
        val newLvl = target.level + 1
        _toastMessage.value = when (_state.value.language) {
            AppLanguage.EN -> "Upgraded to Tier $newLvl! +35 XP"
            AppLanguage.MS -> "Dinaik taraf ke Tahap $newLvl! +35 XP"
            AppLanguage.AR -> "تم التطوير إلى المستوى $newLvl! +35 خبرة"
        }
        return true
    }

    fun recolorBuilding(buildingId: String) {
        updateActiveProfile { prof ->
            prof.copy(
                buildings = prof.buildings.map {
                    if (it.id == buildingId) it.copy(tintIndex = (it.tintIndex + 1) % 5) else it
                }
            )
        }
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
    }

    fun removeBuilding(buildingId: String) {
        val p = _state.value.activeProfile
        val target = p.buildings.firstOrNull { it.id == buildingId } ?: return
        if (target.type == BuildingType.HOME) return // Protect home base
        updateActiveProfile { prof ->
            prof.copy(
                buildings = prof.buildings.filterNot { it.id == buildingId },
                resources = prof.resources.copy(
                    coins = prof.resources.coins + target.type.coinCost / 2,
                    wood = prof.resources.wood + target.type.woodCost / 2,
                    clay = prof.resources.clay + 2
                )
            )
        }
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
    }

    fun cycleWorldTheme() {
        updateActiveProfile { p ->
            val nextTint = (p.worldThemeTint + 1) % 4
            val mappedTime = when (nextTint) {
                0 -> 0.25f // Sunlit Morning
                1 -> 0.56f // Golden Sunset
                2 -> 0.82f // Starlit Lantern Night
                else -> 0.08f // Rose Dawn
            }
            p.copy(worldThemeTint = nextTint, dayTimeNormalized = mappedTime, autoDayCycle = false)
        }
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
    }

    fun toggleAutoDayCycle() {
        updateActiveProfile { it.copy(autoDayCycle = !it.autoDayCycle) }
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
    }

    fun setDayTime(normalized: Float) {
        val clamped = ((normalized % 1f) + 1f) % 1f
        updateState(persist = false) { s ->
            s.copy(
                profiles = s.profiles.map {
                    if (it.id == s.activeProfile.id) it.copy(dayTimeNormalized = clamped) else it
                }
            )
        }
    }

    fun recordNpcChoice(npcId: String, choice: com.example.data.NpcChoiceOption) {
        val alreadyChosen = _state.value.activeProfile.npcChoices.containsKey(npcId)
        updateActiveProfileWithProgression { prof ->
            prof.copy(
                npcChoices = prof.npcChoices + (npcId to choice.id),
                resources = if (!alreadyChosen) {
                    prof.resources.copy(
                        coins = prof.resources.coins + choice.bonusCoins,
                        seeds = prof.resources.seeds + choice.bonusSeeds,
                        clay = prof.resources.clay + choice.bonusClay,
                        xp = prof.resources.xp + choice.bonusXp
                    )
                } else prof.resources
            )
        }
        SoundEffects.playMissionChime(_state.value.audioSettings.sfxEnabled)
        if (!alreadyChosen) {
            val parts = buildList {
                if (choice.bonusCoins > 0) add("+${choice.bonusCoins} Coins")
                if (choice.bonusSeeds > 0) add("+${choice.bonusSeeds} Seeds")
                if (choice.bonusClay > 0) add("+${choice.bonusClay} Clay")
                add("+${choice.bonusXp} XP")
            }
            _toastMessage.value = parts.joinToString(" · ")
        }
    }

    fun plantPlot(index: Int, crop: CropType) {
        val p = _state.value.activeProfile
        if (p.resources.seeds < crop.seedCost) {
            SoundEffects.playGentleHint(_state.value.audioSettings.sfxEnabled)
            _toastMessage.value = when (_state.value.language) {
                AppLanguage.EN -> "Complete a mission or clean the garden for more seeds!"
                AppLanguage.MS -> "Lengkapkan misi atau jaga taman untuk tambah benih!"
                AppLanguage.AR -> "أكمل مهمة أو نظّف الحديقة للحصول على مزيد من البذور!"
            }
            return
        }
        updateActiveProfile { prof ->
            prof.copy(
                resources = prof.resources.copy(seeds = prof.resources.seeds - crop.seedCost),
                plots = prof.plots.map {
                    if (it.index == index) CropPlot(index, crop, stage = 1, needsWater = true) else it
                }
            )
        }
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
    }

    fun waterPlot(index: Int) {
        updateActiveProfile { prof ->
            prof.copy(
                plots = prof.plots.map {
                    if (it.index == index && it.cropType != null) {
                        val nextStage = (it.stage + 1).coerceAtMost(3)
                        it.copy(stage = nextStage, needsWater = nextStage < 3)
                    } else it
                }
            )
        }
        SoundEffects.playWaterDrop(_state.value.audioSettings.sfxEnabled)
    }

    fun harvestPlot(index: Int) {
        val plot = _state.value.activeProfile.plots.firstOrNull { it.index == index } ?: return
        val crop = plot.cropType ?: return
        if (plot.stage < 3) return
        updateActiveProfileWithProgression { prof ->
            prof.copy(
                resources = prof.resources.copy(
                    coins = prof.resources.coins + crop.harvestCoins,
                    wood = prof.resources.wood + crop.harvestWood,
                    seeds = prof.resources.seeds + 1,
                    clay = prof.resources.clay + 2,
                    xp = prof.resources.xp + 15
                ),
                plots = prof.plots.map {
                    if (it.index == index) CropPlot(index, null, stage = 0, needsWater = false) else it
                }
            )
        }
        SoundEffects.playMissionChime(_state.value.audioSettings.sfxEnabled)
        _toastMessage.value = "+${crop.harvestCoins} Coins · +${crop.harvestWood} Wood · +2 Clay · +15 XP"
    }

    fun careForAnimal(animalId: String) {
        val already = _state.value.activeProfile.caredAnimals.contains(animalId)
        updateActiveProfileWithProgression { prof ->
            prof.copy(
                caredAnimals = prof.caredAnimals + animalId,
                resources = if (!already) {
                    prof.resources.copy(
                        coins = prof.resources.coins + 8,
                        seeds = prof.resources.seeds + 1,
                        clay = prof.resources.clay + 2,
                        xp = prof.resources.xp + 15
                    )
                } else prof.resources,
                stats = prof.stats.copy(gardenPetsCared = prof.stats.gardenPetsCared + if (!already) 1 else 0)
            )
        }
        SoundEffects.playWaterDrop(_state.value.audioSettings.sfxEnabled)
        if (!already) {
            _toastMessage.value = "+8 Coins · +1 Seed · +2 Clay · +15 XP"
        }
    }

    fun rewardGardenCleanup(litterCleared: Int, petHelped: Boolean) {
        updateActiveProfileWithProgression { prof ->
            prof.copy(
                resources = prof.resources.copy(
                    coins = prof.resources.coins + 12 + litterCleared * 3,
                    wood = prof.resources.wood + 4,
                    seeds = prof.resources.seeds + 2,
                    clay = prof.resources.clay + 4,
                    xp = prof.resources.xp + 25
                ),
                stats = prof.stats.copy(
                    gardenCleans = prof.stats.gardenCleans + 1,
                    gardenPetsCared = prof.stats.gardenPetsCared + if (petHelped) 1 else 0
                )
            )
        }
        SoundEffects.playMissionChime(_state.value.audioSettings.sfxEnabled)
    }

    fun rewardSouqTrade(returnedExtraHonestly: Boolean) {
        val bonus = if (returnedExtraHonestly) 8 else 0
        updateActiveProfileWithProgression { prof ->
            prof.copy(
                resources = prof.resources.copy(
                    coins = prof.resources.coins + 10 + bonus,
                    wood = prof.resources.wood + 2,
                    clay = prof.resources.clay + 3,
                    xp = prof.resources.xp + if (returnedExtraHonestly) 30 else 20
                ),
                stats = prof.stats.copy(
                    souqFairTrades = prof.stats.souqFairTrades + 1,
                    souqHonestReturns = prof.stats.souqHonestReturns + if (returnedExtraHonestly) 1 else 0
                )
            )
        }
        SoundEffects.playCoinClink(_state.value.audioSettings.sfxEnabled)
    }

    fun rewardArabicWordFound(wordId: String) {
        updateActiveProfileWithProgression { prof ->
            prof.copy(
                resources = prof.resources.copy(
                    coins = prof.resources.coins + 9,
                    seeds = prof.resources.seeds + 1,
                    clay = prof.resources.clay + 2,
                    xp = prof.resources.xp + 18,
                    badges = prof.resources.badges + "arabic_finder"
                ),
                stats = prof.stats.copy(arabicWordsFound = prof.stats.arabicWordsFound + 1)
            )
        }
        SoundEffects.playChestUnlock(_state.value.audioSettings.sfxEnabled)
    }

    fun completeMission(mission: MissionDef, reflection: String, stage: String) {
        if (!_ready.value || deleting || deletionBlocked || !_state.value.parentConsentGiven || !isMissionPlayable(mission) || _activeMission.value?.id != mission.id) return
        val cleanRefl = reflection.trim().ifEmpty { "-" }.take(280)
        val alreadyDone = _state.value.activeProfile.missionRecords.containsKey(mission.id)
        updateActiveProfileWithProgression { prof ->
            val rec = MissionRecord(
                missionId = mission.id,
                reflection = cleanRefl,
                stage = stage,
                completedAtEpochMs = System.currentTimeMillis()
            )
            val newResources = if (!alreadyDone) {
                prof.resources.copy(
                    coins = prof.resources.coins + mission.rewardCoins,
                    wood = prof.resources.wood + mission.rewardWood,
                    seeds = prof.resources.seeds + mission.rewardSeeds,
                    clay = prof.resources.clay + 5,
                    xp = prof.resources.xp + 35,
                    badges = prof.resources.badges + mission.badgeId
                )
            } else prof.resources
            prof.copy(
                missionRecords = prof.missionRecords + (mission.id to rec),
                resources = newResources
            )
        }
        SoundEffects.playMissionChime(_state.value.audioSettings.sfxEnabled)
        _activeMission.value = null
        val lang = _state.value.language
        _celebrationBanner.value = when (lang) {
            AppLanguage.EN -> "${mission.title.en} saved! +${mission.rewardCoins} Coins · +35 XP"
            AppLanguage.MS -> "${mission.title.ms} disimpan! +${mission.rewardCoins} Syiling · +35 XP"
            AppLanguage.AR -> "تم حفظ ${mission.title.ar}! +${mission.rewardCoins} عملات · +35 خبرة"
        }
    }

    fun saveQuickNote(key: String, note: String) {
        updateActiveProfile { prof ->
            prof.copy(quickNotes = prof.quickNotes + (key to note.take(180)))
        }
    }

    fun addInvention(problem: String, ideas: String, improvement: String) {
        if (problem.isBlank()) return
        val entry = InventionEntry(
            id = "inv-${System.currentTimeMillis()}",
            problem = problem.trim().take(160),
            ideas = ideas.trim().take(280),
            improvement = improvement.trim().take(220)
        )
        updateActiveProfileWithProgression { prof ->
            prof.copy(
                inventions = listOf(entry) + prof.inventions,
                resources = prof.resources.copy(
                    coins = prof.resources.coins + 12,
                    wood = prof.resources.wood + 4,
                    clay = prof.resources.clay + 4,
                    xp = prof.resources.xp + 30,
                    badges = prof.resources.badges + "inventor_spark"
                )
            )
        }
        SoundEffects.playMissionChime(_state.value.audioSettings.sfxEnabled)
    }

    fun addChildProfile(name: String, age: Int) {
        val clean = name.trim().take(24).ifEmpty { "Explorer ${_state.value.profiles.size + 1}" }
        val id = "p-${System.currentTimeMillis()}"
        val newProfile = ChildProfile(id = id, name = clean, age = age.coerceIn(4, 12))
        updateState(persist = true) { s ->
            s.copy(
                profiles = s.profiles + newProfile,
                activeProfileId = id
            )
        }
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
    }

    fun switchChildProfile(profileId: String) {
        updateState(persist = true) { it.copy(activeProfileId = profileId) }
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
    }

    fun addAdultObservation(missionId: String, stage: String, note: String) {
        if (GameCatalog.missions.none { it.id == missionId && isMissionPlayable(it) }) return
        updateActiveProfile { prof ->
            val existing = prof.missionRecords[missionId] ?: return@updateActiveProfile prof
            prof.copy(
                missionRecords = prof.missionRecords + (missionId to existing.copy(
                    adultObserved = true,
                    stage = stage,
                    adultNote = note.trim().take(240)
                ))
            )
        }
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
    }

    fun updateAudioSettings(transform: (AudioSettings) -> AudioSettings) {
        updateState(persist = true) { s ->
            val updated = transform(s.audioSettings)
            SoundEffects.syncAmbient(updated.ambientEnabled)
            s.copy(audioSettings = updated)
        }
    }

    fun toggleQualityMode() {
        updateAudioSettings { a ->
            a.copy(qualityMode = if (a.qualityMode == "high") "smooth" else "high")
        }
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
    }

    fun acknowledgeFreshLocalSetup() {
        if (!_freshLocalSetup.value) return
        confirmGuardianConsent()
    }

    fun confirmGuardianConsent() {
        if (!_ready.value || deleting || deletionBlocked || _state.value.parentConsentGiven) return
        _freshLocalSetup.value = false
        updateState(persist = true) { it.copy(parentConsentGiven = true) }
        SoundEffects.syncAmbient(_state.value.audioSettings.ambientEnabled)
        if (_state.value.hasEnteredWorld) _currentScreen.value = AppScreen.VILLAGE
    }

    fun testChime() {
        SoundEffects.playMissionChime(true)
    }

    fun deleteAllLocalData() {
        if (!_ready.value || deleting) return
        SoundEffects.stopAmbient()
        deleting = true
        check(storageCommands.trySend(StorageCommand.Delete).isSuccess)
    }

    /**
     * Evaluates Story Quests, Achievements, and Level-Up milestones after any progression action.
     */
    private fun updateActiveProfileWithProgression(transform: (ChildProfile) -> ChildProfile) {
        if (!_state.value.parentConsentGiven || !_ready.value || deleting || deletionBlocked) return
        val before = _state.value.activeProfile
        val oldLevel = before.resources.explorerLevel
        var unlockedBanner: String? = null
        var leveledUp = false

        updateState(persist = true) { s ->
            val updatedProfiles = s.profiles.map { prof ->
                if (prof.id != s.activeProfile.id) return@map prof
                var next = transform(prof)

                // 1. Evaluate Story Quests
                val newlyCompletedQuests = mutableListOf<com.example.data.StoryQuestDef>()
                GameCatalog.storyQuests.forEach { q ->
                    if (!next.completedQuests.contains(q.id) && isQuestSatisfied(q.id, next)) {
                        newlyCompletedQuests.add(q)
                    }
                }
                if (newlyCompletedQuests.isNotEmpty()) {
                    var res = next.resources
                    val qIds = next.completedQuests.toMutableSet()
                    newlyCompletedQuests.forEach { q ->
                        qIds.add(q.id)
                        res = res.copy(
                            coins = res.coins + q.rewardCoins,
                            wood = res.wood + q.rewardWood,
                            clay = res.clay + q.rewardClay,
                            xp = res.xp + q.rewardXp
                        )
                    }
                    next = next.copy(completedQuests = qIds, resources = res)
                    val firstQ = newlyCompletedQuests.first()
                    unlockedBanner = when (s.language) {
                        AppLanguage.EN -> "Chapter ${firstQ.chapter} Complete: ${firstQ.title.en}!"
                        AppLanguage.MS -> "Bab ${firstQ.chapter} Selesai: ${firstQ.title.ms}!"
                        AppLanguage.AR -> "اكتمل الفصل ${firstQ.chapter}: ${firstQ.title.ar}!"
                    }
                }

                // 2. Evaluate Achievements
                val newlyUnlockedAchs = mutableListOf<com.example.data.AchievementDef>()
                GameCatalog.achievements.forEach { a ->
                    if (!next.resources.achievements.contains(a.id) && isAchievementSatisfied(a.id, next)) {
                        newlyUnlockedAchs.add(a)
                    }
                }
                if (newlyUnlockedAchs.isNotEmpty()) {
                    var res = next.resources
                    val aIds = res.achievements.toMutableSet()
                    newlyUnlockedAchs.forEach { a ->
                        aIds.add(a.id)
                        res = res.copy(
                            coins = res.coins + a.rewardCoins,
                            xp = res.xp + a.rewardXp,
                            achievements = aIds
                        )
                    }
                    next = next.copy(resources = res)
                    if (unlockedBanner == null) {
                        val a = newlyUnlockedAchs.first()
                        unlockedBanner = when (s.language) {
                            AppLanguage.EN -> "Milestone Unlocked: ${a.title.en}!"
                            AppLanguage.MS -> "Pencapaian Dibuka: ${a.title.ms}!"
                            AppLanguage.AR -> "إنجاز جديد: ${a.title.ar}!"
                        }
                    }
                }

                if (next.resources.explorerLevel > oldLevel) {
                    leveledUp = true
                    val newLvl = next.resources.explorerLevel
                    val title = GameCatalog.titleForLevel(newLvl).get(s.language)
                    unlockedBanner = when (s.language) {
                        AppLanguage.EN -> "Level $newLvl Unlocked — $title!"
                        AppLanguage.MS -> "Tahap $newLvl Dibuka — $title!"
                        AppLanguage.AR -> "تم فتح المستوى $newLvl — $title!"
                    }
                }
                next
            }
            s.copy(profiles = updatedProfiles)
        }

        if (leveledUp) {
            SoundEffects.playLevelUpFanfare(_state.value.audioSettings.sfxEnabled)
        }
        if (unlockedBanner != null) {
            _celebrationBanner.value = unlockedBanner
        }
    }

    private fun updateActiveProfile(transform: (ChildProfile) -> ChildProfile) {
        if (!_state.value.parentConsentGiven || !_ready.value || deleting || deletionBlocked) return
        updateState(persist = true) { s ->
            val updatedProfiles = s.profiles.map {
                if (it.id == s.activeProfile.id) transform(it) else it
            }
            s.copy(profiles = updatedProfiles)
        }
    }

    private fun updateState(persist: Boolean, transform: (KhalifaAppState) -> KhalifaAppState) {
        if (!_ready.value || deleting || deletionBlocked) return
        val next = transform(_state.value)
        _state.value = next
        if (persist && next.parentConsentGiven) {
            check(storageCommands.trySend(StorageCommand.Save(next)).isSuccess)
        }
    }

    companion object {
        fun isQuestSatisfied(questId: String, profile: ChildProfile): Boolean = when (questId) {
            "q-chap-1" -> profile.buildings.size > defaultVillageBuildings().size || profile.buildings.any { it.level >= 2 }
            "q-chap-2" -> profile.caredAnimals.size >= 2 || profile.stats.gardenCleans >= 1 || profile.plots.any { it.stage == 0 && it.cropType == null && profile.resources.xp >= 15 }
            "q-chap-3" -> profile.stats.souqFairTrades >= 1 || profile.npcChoices.containsKey("npc_baker")
            "q-chap-4" -> profile.stats.arabicWordsFound >= 2 || profile.missionRecords.keys.any { it.startsWith("m-kno-") }
            "q-chap-5" -> profile.buildings.size >= 7 || profile.buildings.any { it.level >= 2 }
            else -> false
        }

        fun isAchievementSatisfied(achId: String, profile: ChildProfile): Boolean = when (achId) {
            "ach_first_build" -> profile.buildings.size > defaultVillageBuildings().size
            "ach_grand_architect" -> profile.buildings.any { it.level >= 2 }
            "ach_gentle_heart" -> profile.caredAnimals.size >= 3
            "ach_honest_scales" -> profile.stats.souqFairTrades >= 2
            "ach_word_seeker" -> profile.stats.arabicWordsFound >= 3
            "ach_good_neighbour" -> profile.npcChoices.size >= 2
            "ach_real_world" -> profile.missionRecords.size >= 3
            "ach_inventor" -> profile.inventions.isNotEmpty()
            else -> false
        }
    }
}
