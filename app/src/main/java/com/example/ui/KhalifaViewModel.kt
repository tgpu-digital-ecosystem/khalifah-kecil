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
import com.example.data.WorldRegion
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
    private var deleting = false
    private var deletionBlocked = false

    init {
        viewModelScope.launch {
            val loaded = try {
                repository.loadState()
            } catch (error: kotlinx.coroutines.CancellationException) {
                throw error
            } catch (_: Exception) {
                deletionBlocked = true
                _toastMessage.value = "Local data could not be opened or erased. Existing records are locked. A guardian may retry erasing local data."
                KhalifaAppState()
            }
            _state.value = loaded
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
                        }
                    }
                } catch (error: kotlinx.coroutines.CancellationException) {
                    throw error
                } catch (_: Exception) {
                    if (command == StorageCommand.Delete) {
                        // Do not resurrect partially erased state. Only authenticated erase may retry.
                        deletionBlocked = true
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
        val cleanName = name.trim().ifEmpty { "Aiman" }.take(24)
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
                character = config
            )
        }
        SoundEffects.playMissionChime(_state.value.audioSettings.sfxEnabled)
        _toastMessage.value = when (_state.value.language) {
            AppLanguage.EN -> "Explorer saved!"
            AppLanguage.MS -> "Watak disimpan!"
            AppLanguage.AR -> "تم حفظ شخصيتك!"
        }
    }

    fun placeOrUpdateBuilding(gridX: Int, gridY: Int, type: BuildingType): Boolean {
        val p = _state.value.activeProfile
        val existing = p.buildings.firstOrNull { it.gridX == gridX && it.gridY == gridY }
        if (existing != null) {
            // Tap same tile recolors gracefully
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
            tintIndex = 0
        )
        updateActiveProfile { prof ->
            prof.copy(
                buildings = prof.buildings + newBuilding,
                resources = prof.resources.copy(
                    coins = prof.resources.coins - type.coinCost,
                    wood = prof.resources.wood - type.woodCost
                )
            )
        }
        SoundEffects.playCoinClink(_state.value.audioSettings.sfxEnabled)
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
                    wood = prof.resources.wood + target.type.woodCost / 2
                )
            )
        }
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
    }

    fun cycleWorldTheme() {
        updateActiveProfile { it.copy(worldThemeTint = (it.worldThemeTint + 1) % 3) }
        SoundEffects.playTapPop(_state.value.audioSettings.sfxEnabled)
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
        updateActiveProfile { prof ->
            prof.copy(
                resources = prof.resources.copy(
                    coins = prof.resources.coins + crop.harvestCoins,
                    wood = prof.resources.wood + crop.harvestWood,
                    seeds = prof.resources.seeds + 1
                ),
                plots = prof.plots.map {
                    if (it.index == index) CropPlot(index, null, stage = 0, needsWater = false) else it
                }
            )
        }
        SoundEffects.playMissionChime(_state.value.audioSettings.sfxEnabled)
        _toastMessage.value = "+${crop.harvestCoins} 🪙  +${crop.harvestWood} 🪵  +1 🌱"
    }

    fun careForAnimal(animalId: String) {
        val already = _state.value.activeProfile.caredAnimals.contains(animalId)
        updateActiveProfile { prof ->
            prof.copy(
                caredAnimals = prof.caredAnimals + animalId,
                resources = if (!already) {
                    prof.resources.copy(coins = prof.resources.coins + 6, seeds = prof.resources.seeds + 1)
                } else prof.resources,
                stats = prof.stats.copy(gardenPetsCared = prof.stats.gardenPetsCared + if (!already) 1 else 0)
            )
        }
        SoundEffects.playWaterDrop(_state.value.audioSettings.sfxEnabled)
        if (!already) {
            _toastMessage.value = "+6 🪙  +1 🌱"
        }
    }

    fun rewardGardenCleanup(litterCleared: Int, petHelped: Boolean) {
        updateActiveProfile { prof ->
            prof.copy(
                resources = prof.resources.copy(
                    coins = prof.resources.coins + 12 + litterCleared * 3,
                    wood = prof.resources.wood + 4,
                    seeds = prof.resources.seeds + 2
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
        updateActiveProfile { prof ->
            prof.copy(
                resources = prof.resources.copy(
                    coins = prof.resources.coins + 10 + bonus,
                    wood = prof.resources.wood + 2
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
        updateActiveProfile { prof ->
            prof.copy(
                resources = prof.resources.copy(
                    coins = prof.resources.coins + 9,
                    seeds = prof.resources.seeds + 1,
                    badges = prof.resources.badges + "arabic_finder"
                ),
                stats = prof.stats.copy(arabicWordsFound = prof.stats.arabicWordsFound + 1)
            )
        }
        SoundEffects.playMissionChime(_state.value.audioSettings.sfxEnabled)
    }

    fun completeMission(mission: MissionDef, reflection: String, stage: String) {
        val cleanRefl = reflection.trim().ifEmpty { "-" }.take(280)
        val alreadyDone = _state.value.activeProfile.missionRecords.containsKey(mission.id)
        updateActiveProfile { prof ->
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
            AppLanguage.EN -> "${mission.emoji} ${mission.title.en} saved! +${mission.rewardCoins} coins"
            AppLanguage.MS -> "${mission.emoji} ${mission.title.ms} disimpan! +${mission.rewardCoins} syiling"
            AppLanguage.AR -> "${mission.emoji} تم حفظ ${mission.title.ar}! +${mission.rewardCoins} عملات"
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
        updateActiveProfile { prof ->
            prof.copy(
                inventions = listOf(entry) + prof.inventions,
                resources = prof.resources.copy(
                    coins = prof.resources.coins + 12,
                    wood = prof.resources.wood + 4,
                    badges = prof.resources.badges + "inventor_spark"
                )
            )
        }
        SoundEffects.playMissionChime(_state.value.audioSettings.sfxEnabled)
    }

    fun addChildProfile(name: String, age: Int) {
        val clean = name.trim().take(24)
        if (clean.isEmpty()) return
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
        updateState(persist = true) { it.copy(audioSettings = transform(it.audioSettings)) }
    }

    fun confirmGuardianConsent() {
        if (!_ready.value || deleting || deletionBlocked || _state.value.parentConsentGiven) return
        updateState(persist = true) { it.copy(parentConsentGiven = true) }
        if (_state.value.hasEnteredWorld) _currentScreen.value = AppScreen.VILLAGE
    }

    fun testChime() {
        SoundEffects.playMissionChime(true)
    }

    fun deleteAllLocalData() {
        if (!_ready.value || deleting) return
        deleting = true
        check(storageCommands.trySend(StorageCommand.Delete).isSuccess)
    }

    private fun updateActiveProfile(transform: (ChildProfile) -> ChildProfile) {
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
}
