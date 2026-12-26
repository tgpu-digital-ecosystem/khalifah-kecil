package com.example.data

enum class AppLanguage(
    val code: String,
    val nativeLabel: String,
    val shortLabel: String,
    val isRtl: Boolean
) {
    EN("en", "English", "EN", false),
    MS("ms", "Bahasa Melayu", "BM", false),
    AR("ar", "العربية", "عربي", true);

    companion object {
        val plannedFutureLocales = listOf("id", "tr", "ur", "fr", "de", "bn")
        fun fromCode(code: String): AppLanguage =
            entries.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: EN
    }
}

enum class AppScreen {
    WELCOME,
    VILLAGE,
    CHARACTER,
    MAP,
    MINI_GAMES,
    GAME_GARDEN,
    GAME_SOUQ,
    GAME_ARABIC,
    PASSPORT,
    INVENTOR,
    PARENT
}

enum class WorldRegion(
    val id: String,
    val emoji: String,
    val isPlayableInP0: Boolean,
    val accentHex: Long
) {
    MY_VILLAGE("village", "🏡", true, 0xFF156E55),
    GARDEN_OF_AMANAH("garden", "🌿", true, 0xFF5D9640),
    SOUQ_OF_HONESTY("souq", "🧺", true, 0xFFD79B2A),
    CITY_OF_KNOWLEDGE("knowledge", "🔭", true, 0xFF2E6B8A),
    JOURNEY_OF_FAITH("faith", "🕌", true, 0xFF219690),
    WORLD_OF_CULTURES("cultures", "🌍", false, 0xFFB8673D),
    RAMADAN_VILLAGE("ramadan", "🌙", false, 0xFF6F539A)
}

enum class BuildingType(
    val id: String,
    val emoji: String,
    val coinCost: Int,
    val woodCost: Int,
    val unlocksCount: Int = 0
) {
    HOME("home", "🏠", 0, 0),
    GARDEN_BED("garden_bed", "🌱", 10, 4),
    FLOWER_PATCH("flower_patch", "🌷", 8, 2),
    FRUIT_TREE("fruit_tree", "🌳", 15, 6),
    LIBRARY_NOOK("library", "📚", 30, 12),
    BAKERY_STALL("bakery", "🥖", 35, 14),
    FOUNTAIN("fountain", "⛲", 25, 10),
    LANTERN_ARCH("lantern_arch", "🏮", 18, 6),
    WORKSHOP("workshop", "🛠️", 40, 16),
    ANIMAL_SHELTER("shelter", "🐈", 22, 8),
    WATER_WELL("well", "💧", 20, 8),
    PAVILION("pavilion", "⛺", 28, 10)
}

enum class CropType(
    val id: String,
    val emoji: String,
    val harvestCoins: Int,
    val harvestWood: Int,
    val seedCost: Int
) {
    TOMATO("tomato", "🍅", 12, 2, 1),
    MINT("mint", "🌿", 8, 1, 1),
    SUNFLOWER("sunflower", "🌻", 10, 1, 1),
    DATE_SPROUT("dates", "🌴", 18, 4, 2)
}

data class LocalizedText(
    val en: String,
    val ms: String,
    val ar: String
) {
    fun get(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> en
        AppLanguage.MS -> ms
        AppLanguage.AR -> ar
    }
}

enum class ReviewStatus(val id: String) {
    REVIEWED_EDUCATIONAL("reviewed_educational"),
    SCHOLAR_REVIEW_REQUIRED("scholar_review_required"),
    DRAFT_INTERNAL("draft_internal")
}

data class CharacterConfig(
    val skinIndex: Int = 1,
    val hairIndex: Int = 0,
    val expressionIndex: Int = 0,
    val outfitColorIndex: Int = 0,
    val outfitStyleIndex: Int = 0, // 0 tunic, 1 modest robe, 2 explorer vest, 3 traditional kurta/baju
    val headwearIndex: Int = 0, // 0 none, 1 hijab, 2 kufi/songkok, 3 explorer hat
    val backpackIndex: Int = 1,
    val accessoryIndex: Int = 0
)

data class PlacedBuilding(
    val id: String,
    val type: BuildingType,
    val gridX: Int,
    val gridY: Int,
    val tintIndex: Int = 0,
    val level: Int = 1 // 1..3 architectural upgrade tier
) {
    val upgradeCoinCost: Int get() = (type.coinCost.coerceAtLeast(18) * level)
    val upgradeWoodCost: Int get() = (type.woodCost.coerceAtLeast(6) * level)
    val upgradeClayCost: Int get() = 4 * level
}

data class CropPlot(
    val index: Int,
    val cropType: CropType? = null,
    val stage: Int = 0, // 0 empty, 1 planted, 2 watered/growing, 3 ready to harvest
    val needsWater: Boolean = false
)

data class VillageAnimal(
    val id: String,
    val emoji: String,
    val name: LocalizedText,
    val isCaredFor: Boolean = false
)

data class AchievementDef(
    val id: String,
    val title: LocalizedText,
    val description: LocalizedText,
    val rewardCoins: Int,
    val rewardXp: Int,
    val accentHex: Long
)

data class StoryQuestDef(
    val id: String,
    val chapter: Int,
    val title: LocalizedText,
    val summary: LocalizedText,
    val hint: LocalizedText,
    val rewardCoins: Int,
    val rewardWood: Int,
    val rewardClay: Int,
    val rewardXp: Int
)

data class NpcChoiceOption(
    val id: String,
    val label: LocalizedText,
    val reply: LocalizedText,
    val bonusCoins: Int = 0,
    val bonusSeeds: Int = 0,
    val bonusClay: Int = 0,
    val bonusXp: Int = 10
)

data class MissionDef(
    val id: String,
    val region: WorldRegion,
    val emoji: String,
    val valueKey: String,
    val title: LocalizedText,
    val prompt: LocalizedText,
    val offlineAction: LocalizedText,
    val safetyNote: LocalizedText,
    val rewardCoins: Int,
    val rewardWood: Int,
    val rewardSeeds: Int,
    val ageBand: String,
    val reviewStatus: ReviewStatus,
    val sourceRef: String,
    val durationMin: Int,
    val badgeId: String
)

/** Draft faith content must not be opened or completed before a separate scholar-approved release. */
fun isMissionPlayable(mission: MissionDef): Boolean =
    mission.region != WorldRegion.JOURNEY_OF_FAITH && mission.reviewStatus == ReviewStatus.REVIEWED_EDUCATIONAL

data class MissionRecord(
    val missionId: String,
    val reflection: String,
    val stage: String, // introduced | practised_with_help | demonstrated_independently
    val adultObserved: Boolean = false,
    val adultNote: String = "",
    val completedAtEpochMs: Long = System.currentTimeMillis()
)

data class InventionEntry(
    val id: String,
    val problem: String,
    val ideas: String,
    val improvement: String,
    val createdAtEpochMs: Long = System.currentTimeMillis()
)

data class Resources(
    val coins: Int = 65,
    val wood: Int = 24,
    val seeds: Int = 8,
    val clay: Int = 14,
    val xp: Int = 0,
    val badges: Set<String> = emptySet(),
    val achievements: Set<String> = emptySet()
) {
    /** Non-competitive explorer progression level (1..10). */
    val explorerLevel: Int
        get() = ((xp / 100) + 1).coerceIn(1, 10)

    val xpInCurrentLevel: Int
        get() = if (explorerLevel >= 10) 100 else (xp % 100)

    val xpProgressFraction: Float
        get() = (xpInCurrentLevel / 100f).coerceIn(0f, 1f)
}

data class AudioSettings(
    val sfxEnabled: Boolean = true,
    val ambientEnabled: Boolean = false, // Respects differing family preferences (nature-only when enabled)
    val narrationEnabled: Boolean = true,
    val reducedMotion: Boolean = false,
    val dailyLimitMinutes: Int = 30,
    val breakRemindersEnabled: Boolean = true,
    val qualityMode: String = "high" // "high" (60 FPS full FX) | "smooth" (battery saver for older devices)
)

data class MiniGameStats(
    val gardenCleans: Int = 0,
    val gardenPetsCared: Int = 0,
    val souqFairTrades: Int = 0,
    val souqHonestReturns: Int = 0,
    val arabicWordsFound: Int = 0
)

data class ChildProfile(
    val id: String,
    val name: String,
    val age: Int = 8,
    val character: CharacterConfig = CharacterConfig(),
    val resources: Resources = Resources(),
    val buildings: List<PlacedBuilding> = defaultVillageBuildings(),
    val plots: List<CropPlot> = defaultPlots(),
    val caredAnimals: Set<String> = emptySet(),
    val missionRecords: Map<String, MissionRecord> = emptyMap(),
    val quickNotes: Map<String, String> = emptyMap(),
    val inventions: List<InventionEntry> = emptyList(),
    val stats: MiniGameStats = MiniGameStats(),
    val worldThemeTint: Int = 0,
    val dayTimeNormalized: Float = 0.28f, // 0.0 dawn -> 0.28 morning -> 0.55 sunset -> 0.82 starlit night
    val autoDayCycle: Boolean = true,
    val completedQuests: Set<String> = emptySet(),
    val npcChoices: Map<String, String> = emptyMap()
)

data class KhalifaAppState(
    val language: AppLanguage = AppLanguage.EN,
    val hasEnteredWorld: Boolean = false,
    val activeProfileId: String = "p-default",
    val parentConsentGiven: Boolean = false,
    val audioSettings: AudioSettings = AudioSettings(),
    val profiles: List<ChildProfile> = listOf(
        ChildProfile(id = "p-default", name = "Aiman", age = 8)
    ),
    val sessionMinutesPlayed: Int = 0,
    val breakReminderShown: Boolean = false
) {
    val activeProfile: ChildProfile
        get() = profiles.firstOrNull { it.id == activeProfileId } ?: profiles.first()
}

fun defaultVillageBuildings(): List<PlacedBuilding> = listOf(
    PlacedBuilding("b-home", BuildingType.HOME, 2, 2, tintIndex = 0, level = 1),
    PlacedBuilding("b-garden", BuildingType.GARDEN_BED, 3, 3, tintIndex = 0, level = 1),
    PlacedBuilding("b-tree", BuildingType.FRUIT_TREE, 1, 3, tintIndex = 1, level = 1),
    PlacedBuilding("b-well", BuildingType.WATER_WELL, 4, 2, tintIndex = 0, level = 1),
    PlacedBuilding("b-lantern", BuildingType.LANTERN_ARCH, 2, 4, tintIndex = 0, level = 1)
)

fun defaultPlots(): List<CropPlot> = listOf(
    CropPlot(0, CropType.TOMATO, stage = 2, needsWater = true),
    CropPlot(1, CropType.MINT, stage = 3, needsWater = false),
    CropPlot(2, null, stage = 0, needsWater = false),
    CropPlot(3, null, stage = 0, needsWater = false)
)
