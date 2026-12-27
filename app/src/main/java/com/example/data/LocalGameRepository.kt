package com.example.data

import android.content.Context
import android.util.AtomicFile
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/**
 * Fully offline-first atomic JSON repository stored strictly in app-private filesDir.
 * Zero network requests, zero advertising IDs, zero cloud leakage, supports full local deletion.
 */
class LocalGameRepository(private val context: Context) {

    private val stateFile: File
        get() = File(context.filesDir, "khalifa_world_state_v3.json")

    private val deletionMarkerFile: File
        get() = File(context.filesDir, "khalifa_world_delete_pending_v1")

    private fun atomicRemnants(file: File): List<File> =
        listOf(file, File(file.path + ".bak"), File(file.path + ".new"))

    private fun anyAtomicRemnants(file: File): Boolean = atomicRemnants(file).any { it.exists() }

    private fun eraseAtomicFile(file: File) {
        AtomicFile(file).delete()
        atomicRemnants(file).forEach { if (it.exists()) it.delete() }
        check(!anyAtomicRemnants(file)) { "Atomic file cleanup incomplete" }
    }

    private fun commitDeletionMarker() {
        val atomic = AtomicFile(deletionMarkerFile)
        val out = atomic.startWrite()
        val expected = "guardian-erase-pending-v1".toByteArray(Charsets.UTF_8)
        try {
            out.write(expected)
            atomic.finishWrite(out)
        } catch (error: Exception) {
            atomic.failWrite(out)
            throw error
        }
        // Android AtomicFile may log a failure internally; read back committed bytes.
        check(deletionMarkerFile.exists() && atomic.readFully().contentEquals(expected)) {
            "Deletion marker could not be verified"
        }
    }

    private val deletionJournal = DeletionJournal(
        markerExists = { anyAtomicRemnants(deletionMarkerFile) },
        commitMarker = ::commitDeletionMarker,
        eraseState = { eraseAtomicFile(stateFile) },
        stateExists = { anyAtomicRemnants(stateFile) },
        clearMarker = { eraseAtomicFile(deletionMarkerFile) }
    )

    suspend fun hasStoredRecords(): Boolean = withContext(Dispatchers.IO) { anyAtomicRemnants(stateFile) }

    suspend fun loadState(): KhalifaAppState = withContext(Dispatchers.IO) {
        // Recover a previously guardian-authorized erase before reading any child record.
        // A failed retry propagates, so the UI remains locked and no records are exposed.
        if (deletionJournal.resumeIfPending()) return@withContext KhalifaAppState()
        if (!anyAtomicRemnants(stateFile)) return@withContext KhalifaAppState()
        val atomic = AtomicFile(stateFile)
        val json = atomic.readFully().toString(Charsets.UTF_8)
        // Failed/corrupt reads must not become a new record that overwrites the original.
        decodeState(JSONObject(json))
    }

    suspend fun saveState(state: KhalifaAppState) = withContext(Dispatchers.IO) {
        check(!deletionJournal.isPending()) { "Deletion pending; new writes blocked" }
        check(state.parentConsentGiven) { "Guardian consent required before persistence" }
        val atomic = AtomicFile(stateFile)
        val out = atomic.startWrite()
        try {
            val bytes = encodeState(state).toString(2).toByteArray(Charsets.UTF_8)
            out.write(bytes)
            atomic.finishWrite(out)
        } catch (error: Exception) {
            atomic.failWrite(out)
            throw error
        }
    }

    suspend fun deleteAllData(): KhalifaAppState = withContext(Dispatchers.IO) {
        deletionJournal.erase()
        KhalifaAppState()
    }

    fun encodeStateJson(state: KhalifaAppState): String = encodeState(state).toString(2)

    fun decodeStateJson(json: String): KhalifaAppState = decodeState(JSONObject(json))

    private fun encodeState(state: KhalifaAppState): JSONObject {
        val root = JSONObject()
        root.put("schemaVersion", 4)
        root.put("language", state.language.code)
        root.put("hasEnteredWorld", state.hasEnteredWorld)
        root.put("activeProfileId", state.activeProfileId)
        root.put("parentConsentGiven", state.parentConsentGiven)
        root.put("localParentNoticeVersion", 1)

        val audio = JSONObject()
        audio.put("sfxEnabled", state.audioSettings.sfxEnabled)
        audio.put("ambientEnabled", state.audioSettings.ambientEnabled)
        audio.put("narrationEnabled", state.audioSettings.narrationEnabled)
        audio.put("reducedMotion", state.audioSettings.reducedMotion)
        audio.put("dailyLimitMinutes", state.audioSettings.dailyLimitMinutes)
        audio.put("breakRemindersEnabled", state.audioSettings.breakRemindersEnabled)
        audio.put("qualityMode", state.audioSettings.qualityMode)
        root.put("audioSettings", audio)

        val profilesArr = JSONArray()
        state.profiles.forEach { p ->
            val po = JSONObject()
            po.put("id", p.id)
            po.put("name", p.name)
            po.put("age", p.age)
            po.put("worldThemeTint", p.worldThemeTint)
            po.put("dayTimeNormalized", p.dayTimeNormalized.toDouble())
            po.put("autoDayCycle", p.autoDayCycle)

            val c = JSONObject()
            c.put("skinIndex", p.character.skinIndex)
            c.put("hairIndex", p.character.hairIndex)
            c.put("expressionIndex", p.character.expressionIndex)
            c.put("outfitColorIndex", p.character.outfitColorIndex)
            c.put("outfitStyleIndex", p.character.outfitStyleIndex)
            c.put("headwearIndex", p.character.headwearIndex)
            c.put("backpackIndex", p.character.backpackIndex)
            c.put("accessoryIndex", p.character.accessoryIndex)
            po.put("character", c)

            val r = JSONObject()
            r.put("coins", p.resources.coins)
            r.put("wood", p.resources.wood)
            r.put("seeds", p.resources.seeds)
            r.put("clay", p.resources.clay)
            r.put("xp", p.resources.xp)
            val badgesArr = JSONArray()
            p.resources.badges.forEach { badgesArr.put(it) }
            r.put("badges", badgesArr)
            val achArr = JSONArray()
            p.resources.achievements.forEach { achArr.put(it) }
            r.put("achievements", achArr)
            po.put("resources", r)

            val bArr = JSONArray()
            p.buildings.forEach { b ->
                val bo = JSONObject()
                bo.put("id", b.id)
                bo.put("type", b.type.id)
                bo.put("gridX", b.gridX)
                bo.put("gridY", b.gridY)
                bo.put("tintIndex", b.tintIndex)
                bo.put("level", b.level)
                bArr.put(bo)
            }
            po.put("buildings", bArr)

            val plotsArr = JSONArray()
            p.plots.forEach { pl ->
                val plo = JSONObject()
                plo.put("index", pl.index)
                plo.put("cropType", pl.cropType?.id ?: "")
                plo.put("stage", pl.stage)
                plo.put("needsWater", pl.needsWater)
                plotsArr.put(plo)
            }
            po.put("plots", plotsArr)

            val animalsArr = JSONArray()
            p.caredAnimals.forEach { animalsArr.put(it) }
            po.put("caredAnimals", animalsArr)

            val qArr = JSONArray()
            p.completedQuests.forEach { qArr.put(it) }
            po.put("completedQuests", qArr)

            val npcChoicesObj = JSONObject()
            p.npcChoices.forEach { (k, v) -> npcChoicesObj.put(k, v) }
            po.put("npcChoices", npcChoicesObj)

            val mObj = JSONObject()
            p.missionRecords.forEach { (id, rec) ->
                val ro = JSONObject()
                ro.put("missionId", rec.missionId)
                ro.put("reflection", rec.reflection)
                ro.put("stage", rec.stage)
                ro.put("adultObserved", rec.adultObserved)
                ro.put("adultNote", rec.adultNote)
                ro.put("completedAtEpochMs", rec.completedAtEpochMs)
                mObj.put(id, ro)
            }
            po.put("missionRecords", mObj)

            val qnObj = JSONObject()
            p.quickNotes.forEach { (k, v) -> qnObj.put(k, v) }
            po.put("quickNotes", qnObj)

            val invArr = JSONArray()
            p.inventions.forEach { inv ->
                val io = JSONObject()
                io.put("id", inv.id)
                io.put("problem", inv.problem)
                io.put("ideas", inv.ideas)
                io.put("improvement", inv.improvement)
                io.put("createdAtEpochMs", inv.createdAtEpochMs)
                invArr.put(io)
            }
            po.put("inventions", invArr)

            val st = JSONObject()
            st.put("gardenCleans", p.stats.gardenCleans)
            st.put("gardenPetsCared", p.stats.gardenPetsCared)
            st.put("souqFairTrades", p.stats.souqFairTrades)
            st.put("souqHonestReturns", p.stats.souqHonestReturns)
            st.put("arabicWordsFound", p.stats.arabicWordsFound)
            po.put("stats", st)

            profilesArr.put(po)
        }
        root.put("profiles", profilesArr)
        return root
    }

    private fun decodeState(root: JSONObject): KhalifaAppState {
        val lang = AppLanguage.fromCode(root.optString("language", "en"))
        val hasEntered = root.optBoolean("hasEnteredWorld", false)
        val activeId = root.optString("activeProfileId", "p-default")
        val consent = root.optBoolean("parentConsentGiven", false) &&
            (root.optInt("localParentNoticeVersion", 0) == 1 || root.optInt("guardianCredentialConsentVersion", 0) == 1)

        val ao = root.optJSONObject("audioSettings")
        val audio = if (ao != null) {
            AudioSettings(
                sfxEnabled = ao.optBoolean("sfxEnabled", true),
                ambientEnabled = ao.optBoolean("ambientEnabled", false),
                narrationEnabled = ao.optBoolean("narrationEnabled", true),
                reducedMotion = ao.optBoolean("reducedMotion", false),
                dailyLimitMinutes = ao.optInt("dailyLimitMinutes", 30).coerceIn(10, 90),
                breakRemindersEnabled = ao.optBoolean("breakRemindersEnabled", true),
                qualityMode = ao.optString("qualityMode", "high").let { if (it == "smooth") "smooth" else "high" }
            )
        } else AudioSettings()

        val profiles = mutableListOf<ChildProfile>()
        val pArr = root.optJSONArray("profiles")
        if (pArr != null) {
            for (i in 0 until pArr.length()) {
                val po = pArr.optJSONObject(i) ?: continue
                profiles.add(decodeProfile(po))
            }
        }
        val finalProfiles = if (profiles.isEmpty()) listOf(ChildProfile(id = "p-default", name = "Aiman", age = 8)) else profiles
        return KhalifaAppState(
            language = lang,
            hasEnteredWorld = hasEntered,
            activeProfileId = activeId,
            parentConsentGiven = consent,
            audioSettings = audio,
            profiles = finalProfiles
        )
    }

    private fun decodeProfile(po: JSONObject): ChildProfile {
        val co = po.optJSONObject("character")
        val character = if (co != null) {
            CharacterConfig(
                skinIndex = co.optInt("skinIndex", 1),
                hairIndex = co.optInt("hairIndex", 0),
                expressionIndex = co.optInt("expressionIndex", 0),
                outfitColorIndex = co.optInt("outfitColorIndex", 0),
                outfitStyleIndex = co.optInt("outfitStyleIndex", 0),
                headwearIndex = co.optInt("headwearIndex", 0),
                backpackIndex = co.optInt("backpackIndex", 1),
                accessoryIndex = co.optInt("accessoryIndex", 0)
            )
        } else CharacterConfig()

        val ro = po.optJSONObject("resources")
        val badges = mutableSetOf<String>()
        ro?.optJSONArray("badges")?.let { arr ->
            for (i in 0 until arr.length()) badges.add(arr.optString(i))
        }
        val achievements = mutableSetOf<String>()
        ro?.optJSONArray("achievements")?.let { arr ->
            for (i in 0 until arr.length()) achievements.add(arr.optString(i))
        }
        val resources = Resources(
            coins = ro?.optInt("coins", 65) ?: 65,
            wood = ro?.optInt("wood", 24) ?: 24,
            seeds = ro?.optInt("seeds", 8) ?: 8,
            clay = ro?.optInt("clay", 14) ?: 14,
            xp = ro?.optInt("xp", 0) ?: 0,
            badges = badges,
            achievements = achievements
        )

        val buildings = mutableListOf<PlacedBuilding>()
        po.optJSONArray("buildings")?.let { arr ->
            for (i in 0 until arr.length()) {
                val bo = arr.optJSONObject(i) ?: continue
                val type = BuildingType.entries.firstOrNull { it.id == bo.optString("type") } ?: continue
                buildings.add(
                    PlacedBuilding(
                        id = bo.optString("id", "b-$i"),
                        type = type,
                        gridX = bo.optInt("gridX", 0).coerceIn(0, 5),
                        gridY = bo.optInt("gridY", 0).coerceIn(0, 5),
                        tintIndex = bo.optInt("tintIndex", 0),
                        level = bo.optInt("level", 1).coerceIn(1, 3)
                    )
                )
            }
        }

        val plots = mutableListOf<CropPlot>()
        po.optJSONArray("plots")?.let { arr ->
            for (i in 0 until arr.length()) {
                val plo = arr.optJSONObject(i) ?: continue
                val cropId = plo.optString("cropType", "")
                plots.add(
                    CropPlot(
                        index = plo.optInt("index", i),
                        cropType = CropType.entries.firstOrNull { it.id == cropId },
                        stage = plo.optInt("stage", 0),
                        needsWater = plo.optBoolean("needsWater", false)
                    )
                )
            }
        }

        val caredAnimals = mutableSetOf<String>()
        po.optJSONArray("caredAnimals")?.let { arr ->
            for (i in 0 until arr.length()) caredAnimals.add(arr.optString(i))
        }

        val completedQuests = mutableSetOf<String>()
        po.optJSONArray("completedQuests")?.let { arr ->
            for (i in 0 until arr.length()) completedQuests.add(arr.optString(i))
        }

        val npcChoices = mutableMapOf<String, String>()
        po.optJSONObject("npcChoices")?.let { no ->
            no.keys().forEach { key -> npcChoices[key] = no.optString(key, "") }
        }

        val mRecords = mutableMapOf<String, MissionRecord>()
        po.optJSONObject("missionRecords")?.let { mo ->
            mo.keys().forEach { key ->
                val item = mo.optJSONObject(key) ?: return@forEach
                mRecords[key] = MissionRecord(
                    missionId = item.optString("missionId", key),
                    reflection = item.optString("reflection", ""),
                    stage = item.optString("stage", "introduced"),
                    adultObserved = item.optBoolean("adultObserved", false),
                    adultNote = item.optString("adultNote", ""),
                    completedAtEpochMs = item.optLong("completedAtEpochMs", 0L)
                )
            }
        }

        val quickNotes = mutableMapOf<String, String>()
        po.optJSONObject("quickNotes")?.let { qo ->
            qo.keys().forEach { key -> quickNotes[key] = qo.optString(key, "") }
        }

        val inventions = mutableListOf<InventionEntry>()
        po.optJSONArray("inventions")?.let { arr ->
            for (i in 0 until arr.length()) {
                val io = arr.optJSONObject(i) ?: continue
                inventions.add(
                    InventionEntry(
                        id = io.optString("id", "inv-$i"),
                        problem = io.optString("problem", ""),
                        ideas = io.optString("ideas", ""),
                        improvement = io.optString("improvement", ""),
                        createdAtEpochMs = io.optLong("createdAtEpochMs", 0L)
                    )
                )
            }
        }

        val so = po.optJSONObject("stats")
        val stats = MiniGameStats(
            gardenCleans = so?.optInt("gardenCleans", 0) ?: 0,
            gardenPetsCared = so?.optInt("gardenPetsCared", 0) ?: 0,
            souqFairTrades = so?.optInt("souqFairTrades", 0) ?: 0,
            souqHonestReturns = so?.optInt("souqHonestReturns", 0) ?: 0,
            arabicWordsFound = so?.optInt("arabicWordsFound", 0) ?: 0
        )

        return ChildProfile(
            id = po.optString("id", "p-default"),
            name = po.optString("name", "Aiman"),
            age = po.optInt("age", 8).coerceIn(4, 12),
            character = character,
            resources = resources,
            buildings = if (buildings.isEmpty()) defaultVillageBuildings() else buildings,
            plots = if (plots.isEmpty()) defaultPlots() else plots,
            caredAnimals = caredAnimals,
            missionRecords = mRecords,
            quickNotes = quickNotes,
            inventions = inventions,
            stats = stats,
            worldThemeTint = po.optInt("worldThemeTint", 0),
            dayTimeNormalized = po.optDouble("dayTimeNormalized", 0.28).toFloat().coerceIn(0f, 1f),
            autoDayCycle = po.optBoolean("autoDayCycle", true),
            completedQuests = completedQuests,
            npcChoices = npcChoices
        )
    }
}
