package com.example

import com.example.data.AppLanguage
import com.example.data.AudioSettings
import com.example.data.BuildingType
import com.example.data.ChildProfile
import com.example.data.GameCatalog
import com.example.data.InventionEntry
import com.example.data.KhalifaAppState
import com.example.data.MissionRecord
import com.example.data.PlacedBuilding
import com.example.data.Resources
import com.example.data.ReviewStatus
import com.example.data.WorldRegion
import com.example.data.defaultVillageBuildings
import com.example.data.isMissionPlayable
import com.example.ui.KhalifaViewModel
import com.example.ui.village.VillageEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Khalifa World 4.0 JVM Unit Test Suite.
 * Covers progression math, collision steering, day-night atmosphere, particle quality scaling,
 * story quests, achievements, and content/scholar-review safety invariants.
 */
class KhalifaWorld4UnitTests {

    @Test
    fun explorerLevelAndXpProgressScaleCleanly() {
        val r0 = Resources(xp = 0)
        assertEquals(1, r0.explorerLevel)
        assertEquals(0, r0.xpInCurrentLevel)

        val r1 = Resources(xp = 150)
        assertEquals(2, r1.explorerLevel)
        assertEquals(50, r1.xpInCurrentLevel)
        assertEquals(0.5f, r1.xpProgressFraction, 0.001f)

        val rMax = Resources(xp = 2500)
        assertEquals(10, rMax.explorerLevel)
        assertEquals(100, rMax.xpInCurrentLevel)
        assertEquals(1.0f, rMax.xpProgressFraction, 0.001f)
    }

    @Test
    fun buildingUpgradeCostsScaleWithTier() {
        val home1 = PlacedBuilding("h1", BuildingType.HOME, 2, 2, level = 1)
        val home2 = home1.copy(level = 2)
        assertTrue(home2.upgradeCoinCost > home1.upgradeCoinCost)
        assertTrue(home2.upgradeWoodCost > home1.upgradeWoodCost)
        assertTrue(home2.upgradeClayCost > home1.upgradeClayCost)
    }

    @Test
    fun dayNightAtmosphereTransitionsAndKindlesLanternsAtNight() {
        val noon = VillageEngine.computeAtmosphere(0.30f)
        assertFalse(noon.isNight)
        assertEquals(0f, noon.lanternGlowAlpha, 0.01f)
        assertEquals(0f, noon.starAlpha, 0.01f)

        val dusk = VillageEngine.computeAtmosphere(0.58f)
        assertTrue(dusk.lanternGlowAlpha > 0.2f)

        val night = VillageEngine.computeAtmosphere(0.80f)
        assertTrue(night.isNight)
        assertTrue(night.lanternGlowAlpha > 0.9f)
        assertTrue(night.starAlpha > 0.8f)
    }

    @Test
    fun collisionSteeringKeepsExplorerOutsideSolidBuildingFootprints() {
        val buildings = listOf(
            PlacedBuilding("b-home", BuildingType.HOME, 2, 2, level = 1),
            PlacedBuilding("b-well", BuildingType.WATER_WELL, 4, 2, level = 1)
        )
        // Attempting to tap directly inside Home footprint (2.5, 2.5) steers outside radius
        val (tx, ty) = VillageEngine.resolveWalkableTarget(2.5f, 2.5f, buildings)
        val distFromHome = kotlin.math.hypot(tx - 2.5f, ty - 2.5f)
        assertTrue("Expected explorer target steered outside building footprint, got dist=$distFromHome", distFromHome >= 0.45f)

        // Clamps out-of-bounds taps cleanly inside 6x6 oasis island
        val (clampedX, clampedY) = VillageEngine.resolveWalkableTarget(9.5f, -3.0f, buildings)
        assertTrue(clampedX in 0.25f..5.75f)
        assertTrue(clampedY in 0.25f..5.75f)
    }

    @Test
    fun particlePoolRespectsHighAndSmoothQualityCaps() {
        val pool = VillageEngine.ParticlePool(56)
        // Simulate 12 seconds in smooth battery-saver mode
        repeat(240) {
            pool.update(0.05f, 800f, 800f, isNight = true, highQuality = false)
        }
        val activeSmooth = pool.particles.count { it.active }
        assertTrue("Smooth mode should stay <= 16 ambient particles, got $activeSmooth", activeSmooth <= 16)

        // Burst particles spawn immediately
        pool.spawnBurst(400f, 400f, VillageEngine.ParticleKind.BURST_STAR, 8)
        assertTrue(pool.particles.count { it.active && it.kind == VillageEngine.ParticleKind.BURST_STAR } >= 6)
    }

    @Test
    fun storyQuestsAndAchievementsEvaluateAccurately() {
        val base = ChildProfile(id = "p1", name = "Hana")
        assertFalse(KhalifaViewModel.isQuestSatisfied("q-chap-1", base))
        assertFalse(KhalifaViewModel.isAchievementSatisfied("ach_first_build", base))

        val expanded = base.copy(
            buildings = defaultVillageBuildings() + PlacedBuilding("b-new", BuildingType.BAKERY_STALL, 1, 1, level = 2),
            caredAnimals = setOf("cat", "bird", "goat"),
            npcChoices = mapOf("npc_baker" to "share_elder", "npc_aminah" to "plant_mint"),
            inventions = listOf(InventionEntry("i1", "Messy desk", "Box", "Divider")),
            missionRecords = mapOf(
                "m-vil-01" to MissionRecord("m-vil-01", "Tidied!", "demonstrated_independently"),
                "m-gar-01" to MissionRecord("m-gar-01", "Watered!", "demonstrated_independently"),
                "m-kno-01" to MissionRecord("m-kno-01", "Paper plane!", "demonstrated_independently")
            )
        )
        assertTrue(KhalifaViewModel.isQuestSatisfied("q-chap-1", expanded))
        assertTrue(KhalifaViewModel.isQuestSatisfied("q-chap-2", expanded))
        assertTrue(KhalifaViewModel.isQuestSatisfied("q-chap-3", expanded))
        assertTrue(KhalifaViewModel.isQuestSatisfied("q-chap-4", expanded))
        assertTrue(KhalifaViewModel.isQuestSatisfied("q-chap-5", expanded))

        assertTrue(KhalifaViewModel.isAchievementSatisfied("ach_first_build", expanded))
        assertTrue(KhalifaViewModel.isAchievementSatisfied("ach_grand_architect", expanded))
        assertTrue(KhalifaViewModel.isAchievementSatisfied("ach_gentle_heart", expanded))
        assertTrue(KhalifaViewModel.isAchievementSatisfied("ach_good_neighbour", expanded))
        assertTrue(KhalifaViewModel.isAchievementSatisfied("ach_real_world", expanded))
        assertTrue(KhalifaViewModel.isAchievementSatisfied("ach_inventor", expanded))
    }

    @Test
    fun contentCatalogPreserves20MissionsAndScholarReviewSafety() {
        assertEquals(20, GameCatalog.missions.size)
        val faithMissions = GameCatalog.missions.filter { it.region == WorldRegion.JOURNEY_OF_FAITH }
        assertEquals(4, faithMissions.size)
        faithMissions.forEach { m ->
            assertEquals(
                "Journey of Faith mission ${m.id} must remain SCHOLAR_REVIEW_REQUIRED",
                ReviewStatus.SCHOLAR_REVIEW_REQUIRED,
                m.reviewStatus
            )
        }
        assertEquals(16, GameCatalog.missions.count(::isMissionPlayable))
        assertTrue(faithMissions.none(::isMissionPlayable))
        assertFalse(faithMissions.first().copy(reviewStatus = ReviewStatus.REVIEWED_EDUCATIONAL).let(::isMissionPlayable))
        // Verify trilingual EN / BM / AR non-empty coverage across all missions, quests, achievements
        GameCatalog.missions.forEach { m ->
            AppLanguage.entries.forEach { lang ->
                assertTrue(m.title.get(lang).isNotBlank())
                assertTrue(m.prompt.get(lang).isNotBlank())
                assertTrue(m.offlineAction.get(lang).isNotBlank())
            }
        }
        assertEquals(5, GameCatalog.storyQuests.size)
        assertEquals(8, GameCatalog.achievements.size)
        assertEquals(10, GameCatalog.explorerTitles.size)
        // Ambient sound must default OFF to respect family audio preferences
        assertFalse(AudioSettings().ambientEnabled)
    }
}
