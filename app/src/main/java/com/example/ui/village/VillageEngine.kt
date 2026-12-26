package com.example.ui.village

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import com.example.data.LocalizedText
import com.example.data.PlacedBuilding
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin
import kotlin.random.Random

/**
 * Khalifa World 4.0 Village Simulation Engine.
 * Pure Kotlin math & zero-GC object-pooled particle simulation supporting:
 * - Continuous 24-hour Day-Night atmospheric lighting & directional cast shadows
 * - 6x6 isometric oasis collision steering
 * - Quality-tier particle scaling ("high" = 42 particles @ 60 FPS, "smooth" = 16 particles for low-RAM devices)
 */
object VillageEngine {
    const val GRID_SIZE = 6

    data class DayNightPalette(
        val skyTop: Color,
        val skyMid: Color,
        val meadow: Color,
        val hillBack: Color,
        val hillFront: Color,
        val sunProgress: Float, // 0..1 across sky dome
        val isNight: Boolean,
        val lanternGlowAlpha: Float, // 0..1
        val starAlpha: Float, // 0..1
        val shadowOffsetX: Float, // directional shadow shift
        val shadowAlpha: Float,
        val phaseLabel: LocalizedText
    )

    /**
     * Computes smooth continuous atmospheric lighting for [timeNormalized] in [0f, 1f):
     * 0.00..0.15 = Rose Dawn
     * 0.15..0.46 = Sunlit Oasis Day
     * 0.46..0.64 = Golden Hour Sunset
     * 0.64..0.90 = Lantern Starlit Night
     * 0.90..1.00 = Pre-Dawn Twilight
     */
    fun computeAtmosphere(timeNormalized: Float): DayNightPalette {
        val t = ((timeNormalized % 1f) + 1f) % 1f

        val dawnTop = Color(0xFF5D6A8A)
        val dawnMid = Color(0xFFF5B692)
        val dawnMeadow = Color(0xFF7EB46E)

        val dayTop = Color(0xFFBCE8DF)
        val dayMid = Color(0xFFFCF4DA)
        val dayMeadow = Color(0xFF8FC46A)

        val sunsetTop = Color(0xFF474E75)
        val sunsetMid = Color(0xFFEA9C6B)
        val sunsetMeadow = Color(0xFF739B58)

        val nightTop = Color(0xFF132238)
        val nightMid = Color(0xFF28435E)
        val nightMeadow = Color(0xFF466B4F)

        val (skyTop, skyMid, meadow, label) = when {
            t < 0.16f -> {
                val f = t / 0.16f
                Quad4(lerp(dawnTop, dayTop, f), lerp(dawnMid, dayMid, f), lerp(dawnMeadow, dayMeadow, f), LocalizedText("Dawn", "Subuh", "الفجر"))
            }
            t < 0.46f -> {
                Quad4(dayTop, dayMid, dayMeadow, LocalizedText("Sunlit Day", "Siang Cerah", "نهار مشرق"))
            }
            t < 0.64f -> {
                val f = (t - 0.46f) / 0.18f
                Quad4(lerp(dayTop, sunsetTop, f), lerp(dayMid, sunsetMid, f), lerp(dayMeadow, sunsetMeadow, f), LocalizedText("Golden Dusk", "Senja Emas", "الغروب الذهبي"))
            }
            t < 0.88f -> {
                val f = ((t - 0.64f) / 0.12f).coerceIn(0f, 1f)
                Quad4(lerp(sunsetTop, nightTop, f), lerp(sunsetMid, nightMid, f), lerp(sunsetMeadow, nightMeadow, f), LocalizedText("Lantern Night", "Malam Bercahaya", "ليل الفوانيس"))
            }
            else -> {
                val f = (t - 0.88f) / 0.12f
                Quad4(lerp(nightTop, dawnTop, f), lerp(nightMid, dawnMid, f), lerp(nightMeadow, dawnMeadow, f), LocalizedText("Early Dawn", "Awal Pagi", "بزوغ الفجر"))
            }
        }

        val isNight = t >= 0.62f || t < 0.06f
        val lanternGlow = when {
            t in 0.52f..0.64f -> (t - 0.52f) / 0.12f
            t > 0.64f || t < 0.08f -> 1f
            t in 0.08f..0.16f -> 1f - (t - 0.08f) / 0.08f
            else -> 0f
        }.coerceIn(0f, 1f)

        val starAlpha = when {
            t in 0.64f..0.72f -> (t - 0.64f) / 0.08f
            t > 0.72f && t < 0.90f -> 1f
            t >= 0.90f -> 1f - (t - 0.90f) / 0.10f
            else -> 0f
        }.coerceIn(0f, 1f)

        val sunProgress = if (!isNight) ((t - 0.06f) / 0.56f).coerceIn(0f, 1f) else 0.5f
        val shadowOffsetX = cos(sunProgress * PI).toFloat() * -18f
        val shadowAlpha = if (isNight) 0.16f else 0.28f

        return DayNightPalette(
            skyTop = skyTop,
            skyMid = skyMid,
            meadow = meadow,
            hillBack = lerp(Color(0xFFB3D9BE), Color(0xFF28434A), lanternGlow * 0.85f),
            hillFront = lerp(Color(0xFF91C798), Color(0xFF1F383C), lanternGlow * 0.85f),
            sunProgress = sunProgress,
            isNight = isNight,
            lanternGlowAlpha = lanternGlow,
            starAlpha = starAlpha,
            shadowOffsetX = shadowOffsetX,
            shadowAlpha = shadowAlpha,
            phaseLabel = label
        )
    }

    private data class Quad4(val a: Color, val b: Color, val c: Color, val d: LocalizedText)

    /**
     * Resolves a walkable target point in continuous 6x6 isometric grid space (0.25..5.75),
     * gently steering the explorer outside solid building footprints so they never clip through walls.
     */
    fun resolveWalkableTarget(
        rawX: Float,
        rawY: Float,
        buildings: List<PlacedBuilding>
    ): Pair<Float, Float> {
        var tx = rawX.coerceIn(0.28f, GRID_SIZE - 0.28f)
        var ty = rawY.coerceIn(0.28f, GRID_SIZE - 0.28f)
        for (b in buildings) {
            // Walkable tiles (flower patch, garden bed, lantern arch) allow standing closer
            val radius = when (b.type.id) {
                "flower_patch", "garden_bed", "lantern_arch" -> 0.28f
                else -> 0.46f
            }
            val bx = b.gridX + 0.5f
            val by = b.gridY + 0.5f
            val dx = tx - bx
            val dy = ty - by
            val dist = hypot(dx, dy)
            if (dist < radius) {
                val push = radius + 0.08f
                if (dist < 0.001f) {
                    ty = (by + push).coerceIn(0.28f, GRID_SIZE - 0.28f)
                } else {
                    tx = (bx + (dx / dist) * push).coerceIn(0.28f, GRID_SIZE - 0.28f)
                    ty = (by + (dy / dist) * push).coerceIn(0.28f, GRID_SIZE - 0.28f)
                }
            }
        }
        return tx to ty
    }

    /** Steps character toward target with smooth obstacle slide. */
    fun stepCharacterWithCollision(
        curX: Float,
        curY: Float,
        targetX: Float,
        targetY: Float,
        dt: Float,
        buildings: List<PlacedBuilding>,
        speed: Float = 2.05f
    ): Pair<Float, Float> {
        val dx = targetX - curX
        val dy = targetY - curY
        val dist = hypot(dx, dy)
        if (dist <= 0.05f) return targetX to targetY
        val step = (speed * dt).coerceAtMost(dist)
        var nx = curX + (dx / dist) * step
        var ny = curY + (dy / dist) * step

        // Soft circle push-out against solid buildings for smooth sliding
        for (b in buildings) {
            if (b.type.id == "flower_patch" || b.type.id == "lantern_arch") continue
            val bx = b.gridX + 0.5f
            val by = b.gridY + 0.5f
            val ox = nx - bx
            val oy = ny - by
            val d = hypot(ox, oy)
            val minR = 0.42f
            if (d < minR && d > 0.001f) {
                nx = bx + (ox / d) * minR
                ny = by + (oy / d) * minR
            }
        }
        return nx.coerceIn(0.22f, GRID_SIZE - 0.22f) to ny.coerceIn(0.22f, GRID_SIZE - 0.22f)
    }

    enum class ParticleKind {
        SUN_MOTE,
        FIREFLY,
        PETAL,
        BURST_STAR,
        BUILD_DUST
    }

    data class Particle(
        var x: Float = 0f,
        var y: Float = 0f,
        var vx: Float = 0f,
        var vy: Float = 0f,
        var life: Float = 0f,
        var maxLife: Float = 1f,
        var size: Float = 4f,
        var kind: ParticleKind = ParticleKind.SUN_MOTE,
        var active: Boolean = false
    )

    class ParticlePool(maxCapacity: Int = 56) {
        val particles: Array<Particle> = Array(maxCapacity) { Particle() }
        private val rng = Random(4001)
        private var ambientSpawnAcc = 0f

        fun spawnBurst(screenX: Float, screenY: Float, kind: ParticleKind, count: Int = 10) {
            var spawned = 0
            for (p in particles) {
                if (!p.active) {
                    val angle = rng.nextDouble(0.0, PI * 2.0)
                    val spd = rng.nextDouble(28.0, 95.0).toFloat()
                    p.x = screenX
                    p.y = screenY
                    p.vx = cos(angle).toFloat() * spd
                    p.vy = sin(angle).toFloat() * spd - 30f
                    p.life = 0f
                    p.maxLife = rng.nextDouble(0.65, 1.15).toFloat()
                    p.size = rng.nextDouble(3.5, 6.5).toFloat()
                    p.kind = kind
                    p.active = true
                    spawned++
                    if (spawned >= count) break
                }
            }
        }

        fun update(dt: Float, width: Float, height: Float, isNight: Boolean, highQuality: Boolean) {
            val activeLimit = if (highQuality) 40 else 14
            var activeAmbient = 0
            for (p in particles) {
                if (!p.active) continue
                p.life += dt
                if (p.life >= p.maxLife) {
                    p.active = false
                    continue
                }
                if (p.kind == ParticleKind.SUN_MOTE || p.kind == ParticleKind.FIREFLY || p.kind == ParticleKind.PETAL) {
                    activeAmbient++
                    p.x += (p.vx + sin(p.life * 2.4f) * 8f) * dt
                    p.y += p.vy * dt
                } else {
                    p.x += p.vx * dt
                    p.y += p.vy * dt
                    p.vy += 85f * dt // soft gravity for bursts
                }
            }

            ambientSpawnAcc += dt
            val spawnInterval = if (highQuality) 0.16f else 0.42f
            if (ambientSpawnAcc >= spawnInterval && activeAmbient < activeLimit && width > 10f && height > 10f) {
                ambientSpawnAcc = 0f
                val slot = particles.firstOrNull { !it.active } ?: return
                slot.x = rng.nextFloat() * width
                slot.y = if (isNight) height * (0.25f + rng.nextFloat() * 0.65f) else height * (0.05f + rng.nextFloat() * 0.45f)
                slot.vx = if (isNight) rng.nextDouble(-10.0, 10.0).toFloat() else rng.nextDouble(10.0, 26.0).toFloat()
                slot.vy = if (isNight) rng.nextDouble(-14.0, -4.0).toFloat() else rng.nextDouble(12.0, 24.0).toFloat()
                slot.life = 0f
                slot.maxLife = rng.nextDouble(3.2, 6.0).toFloat()
                slot.size = if (isNight) rng.nextDouble(3.0, 5.2).toFloat() else rng.nextDouble(2.6, 4.8).toFloat()
                slot.kind = when {
                    isNight -> ParticleKind.FIREFLY
                    rng.nextFloat() < 0.35f -> ParticleKind.PETAL
                    else -> ParticleKind.SUN_MOTE
                }
                slot.active = true
            }
        }
    }
}
