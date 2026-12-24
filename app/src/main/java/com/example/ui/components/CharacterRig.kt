package com.example.ui.components

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.withTransform
import com.example.data.CharacterConfig
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * Genuine gameplay animation states for Khalifa World's stylized articulated human character.
 * Used identically for the player avatar, character creator live preview, and scripted village NPCs.
 */
enum class CharacterAnimState {
    IDLE,
    WALK,
    WAVE,
    WATER,
    CARE,
    CELEBRATE
}

private val shoePalettes = listOf(
    Color(0xFF4A3528) to Color(0xFFF3EBDC),
    Color(0xFF1F5D4E) to Color(0xFFF3EBDC),
    Color(0xFF8C5332) to Color(0xFFF6EFE2),
    Color(0xFF33495E) to Color(0xFFF0EDE6),
    Color(0xFF6B4C7A) to Color(0xFFF4EFF7),
    Color(0xFF28556B) to Color(0xFFF0F4F6)
)

private val trouserPalettes = listOf(
    Color(0xFF39504A),
    Color(0xFF3C5361),
    Color(0xFF5E4E3B),
    Color(0xFF46535E),
    Color(0xFF4E4459),
    Color(0xFF354F5E)
)

/**
 * Reusable layered articulated character renderer drawn directly onto any Compose Canvas DrawScope.
 * Designed around ~1 : 3.6 head-to-body stylized human proportions for ages 6–10:
 * soft 3D gradient shading, expressive eyes with blinking, articulated limbs, detailed modest/cultural outfits,
 * and zero dependence on external bitmaps or photos.
 *
 * Coordinate frame: [centerX] is the horizontal center, [feetY] is the ground contact baseline,
 * and [heightPx] is the full standing height from shoes to top of head/hat.
 */
fun DrawScope.drawStylizedCharacter(
    config: CharacterConfig,
    centerX: Float,
    feetY: Float,
    heightPx: Float,
    animState: CharacterAnimState = CharacterAnimState.IDLE,
    phase: Float = 0f, // monotonically increasing seconds-like phase (0f when reducedMotion = true)
    facingRight: Boolean = true,
    showGroundShadow: Boolean = true,
    drawRoleBadgeColor: Color? = null
) {
    val skin = skinTones[config.skinIndex.mod(skinTones.size)]
    val skinShadow = darken(skin, 0.16f)
    val skinHighlight = lighten(skin, 0.12f)
    val hair = hairColors[config.hairIndex.mod(hairColors.size)]
    val hairHighlight = lighten(hair, 0.22f)
    val outfit = outfitColors[config.outfitColorIndex.mod(outfitColors.size)]
    val outfitShadow = darken(outfit, 0.20f)
    val outfitHighlight = lighten(outfit, 0.16f)
    val pack = backpackColors[config.backpackIndex.mod(backpackColors.size)]
    val packShadow = darken(pack, 0.22f)
    val shoePair = shoePalettes[config.outfitColorIndex.mod(shoePalettes.size)]
    val trouserColor = trouserPalettes[config.outfitColorIndex.mod(trouserPalettes.size)]
    val trouserShadow = darken(trouserColor, 0.22f)

    // Animation kinematics
    val t = phase
    val breath = if (animState == CharacterAnimState.IDLE) sin(t * 2.4f) * 0.012f else 0f
    val walkCycle = sin(t * 9.5f)
    val walkStride = if (animState == CharacterAnimState.WALK) walkCycle else 0f
    val walkBob = if (animState == CharacterAnimState.WALK) abs(cos(t * 9.5f)) * -0.032f else 0f
    val celebrateHop = if (animState == CharacterAnimState.CELEBRATE) -abs(sin(t * 7.2f)) * 0.085f else 0f
    val careLean = if (animState == CharacterAnimState.CARE) 8f else 0f
    val torsoLean = when (animState) {
        CharacterAnimState.WALK -> 5f
        CharacterAnimState.WATER -> 7f
        CharacterAnimState.CARE -> careLean
        else -> 0f
    }
    val bodyLift = (breath + walkBob + celebrateHop) * heightPx

    // Periodic gentle blink (about every ~3.8s)
    val blinkWindow = t % 3.8f
    val isBlinking = animState != CharacterAnimState.CELEBRATE &&
        config.expressionIndex != 2 &&
        blinkWindow > 3.55f && blinkWindow < 3.74f

    // Ground contact shadow
    if (showGroundShadow) {
        val shadowScale = (1f + bodyLift / heightPx * 2.2f).coerceIn(0.68f, 1.05f)
        val sw = heightPx * 0.44f * shadowScale
        val sh = heightPx * 0.11f * shadowScale
        drawOval(
            brush = Brush.radialGradient(
                colors = listOf(Color(0x400F382B), Color(0x000F382B)),
                center = Offset(centerX, feetY),
                radius = sw * 0.55f
            ),
            topLeft = Offset(centerX - sw / 2f, feetY - sh * 0.45f),
            size = Size(sw, sh)
        )
    }

    val mirror = if (facingRight) 1f else -1f

    withTransform({
        scale(scaleX = mirror, scaleY = 1f, pivot = Offset(centerX, feetY))
    }) {
        val h = heightPx
        val hipY = feetY - h * 0.31f + bodyLift
        val shoulderY = feetY - h * 0.56f + bodyLift
        val headCenterY = feetY - h * 0.74f + bodyLift
        val headR = h * 0.155f
        val torsoW = h * 0.255f
        val isModestRobe = config.outfitStyleIndex == 1
        val isKurta = config.outfitStyleIndex == 3

        // Arm / leg swing angles (degrees)
        val legSwing = walkStride * 24f
        val leftArmAngle = when (animState) {
            CharacterAnimState.WALK -> -walkStride * 26f
            CharacterAnimState.CELEBRATE -> -148f + sin(t * 10f) * 10f
            CharacterAnimState.WATER -> -18f
            CharacterAnimState.CARE -> 24f
            else -> 6f + sin(t * 2.2f) * 3f
        }
        val rightArmAngle = when (animState) {
            CharacterAnimState.WALK -> walkStride * 26f
            CharacterAnimState.WAVE -> -132f + sin(t * 11f) * 20f
            CharacterAnimState.CELEBRATE -> -148f - sin(t * 10f) * 10f
            CharacterAnimState.WATER -> -52f + sin(t * 5f) * 6f
            CharacterAnimState.CARE -> -38f + sin(t * 4f) * 8f
            else -> -6f - sin(t * 2.2f) * 3f
        }

        // Backpack (drawn behind torso & head)
        if (config.backpackIndex > 0) {
            val bpW = h * 0.26f
            val bpH = h * 0.24f
            val bpLeft = centerX - bpW * 0.72f
            val bpTop = shoulderY + h * 0.01f
            drawRoundRect(
                brush = Brush.verticalGradient(listOf(lighten(pack, 0.08f), pack, packShadow), bpTop, bpTop + bpH),
                topLeft = Offset(bpLeft, bpTop),
                size = Size(bpW * 0.92f, bpH),
                cornerRadius = CornerRadius(h * 0.06f)
            )
            // Flap & gold buckle
            drawRoundRect(
                color = packShadow,
                topLeft = Offset(bpLeft + h * 0.012f, bpTop),
                size = Size(bpW * 0.85f, bpH * 0.34f),
                cornerRadius = CornerRadius(h * 0.05f)
            )
            drawRoundRect(
                color = Color(0xFFF3C65F),
                topLeft = Offset(bpLeft + bpW * 0.22f, bpTop + bpH * 0.24f),
                size = Size(h * 0.045f, h * 0.04f),
                cornerRadius = CornerRadius(h * 0.01f)
            )
        }

        // Legs & articulated shoes (subtle back-leg darkening + natural foot lift on swing)
        val legW = h * 0.095f
        val legLen = h * 0.26f
        val backLegX = centerX - torsoW * 0.23f
        val frontLegX = centerX + torsoW * 0.20f
        val backLift = if (animState == CharacterAnimState.WALK) (-walkStride).coerceAtLeast(0f) * h * 0.024f else 0f
        val frontLift = if (animState == CharacterAnimState.WALK) walkStride.coerceAtLeast(0f) * h * 0.024f else 0f

        drawArticulatedLeg(
            pivot = Offset(backLegX, hipY - backLift * 0.35f),
            length = legLen - backLift,
            width = legW,
            angleDeg = -legSwing,
            pantsColor = trouserShadow,
            shoeColor = darken(shoePair.first, 0.12f),
            soleColor = shoePair.second,
            hideUpper = isModestRobe
        )
        drawArticulatedLeg(
            pivot = Offset(frontLegX, hipY - frontLift * 0.35f),
            length = legLen - frontLift,
            width = legW,
            angleDeg = legSwing,
            pantsColor = trouserColor,
            shoeColor = shoePair.first,
            soleColor = shoePair.second,
            hideUpper = isModestRobe
        )

        // Upper body group with subtle natural lean
        withTransform({
            rotate(degrees = torsoLean, pivot = Offset(centerX, hipY))
        }) {
            // Back arm
            val shoulderLeft = Offset(centerX - torsoW * 0.48f, shoulderY + h * 0.03f)
            drawArticulatedArm(
                pivot = shoulderLeft,
                length = h * 0.23f,
                width = h * 0.072f,
                angleDeg = leftArmAngle,
                sleeveColor = outfitShadow,
                cuffColor = Color(0xFFF5EBD6),
                skinColor = skinShadow,
                isLongSleeve = isModestRobe || isKurta
            )

            // Hijab back drape (when worn)
            if (config.headwearIndex == 1) {
                val hijabPath = Path().apply {
                    moveTo(centerX - headR * 1.10f, headCenterY - headR * 0.1f)
                    cubicTo(
                        centerX - headR * 1.38f, headCenterY + headR * 1.0f,
                        centerX - headR * 1.25f, shoulderY + h * 0.14f,
                        centerX, shoulderY + h * 0.16f
                    )
                    cubicTo(
                        centerX + headR * 1.12f, shoulderY + h * 0.14f,
                        centerX + headR * 1.22f, headCenterY + headR * 0.85f,
                        centerX + headR * 1.05f, headCenterY - headR * 0.1f
                    )
                    close()
                }
                drawPath(
                    hijabPath,
                    brush = Brush.verticalGradient(listOf(outfitHighlight, outfit, outfitShadow), headCenterY - headR, shoulderY + h * 0.18f)
                )
            }

            // Torso / Robe / Tunic / Vest / Kurta with soft 3D gradient
            val torsoBrush = Brush.horizontalGradient(
                colors = listOf(outfitShadow, outfit, outfitHighlight),
                startX = centerX - torsoW * 0.65f,
                endX = centerX + torsoW * 0.65f
            )
            when {
                isModestRobe -> {
                    val robePath = Path().apply {
                        moveTo(centerX - torsoW * 0.46f, shoulderY)
                        lineTo(centerX + torsoW * 0.46f, shoulderY)
                        lineTo(centerX + torsoW * 0.72f, feetY - h * 0.08f + bodyLift)
                        quadraticTo(centerX, feetY - h * 0.04f + bodyLift, centerX - torsoW * 0.72f, feetY - h * 0.08f + bodyLift)
                        close()
                    }
                    drawPath(robePath, brush = torsoBrush)
                    // Subtle vertical fold line
                    drawLine(
                        color = outfitShadow.copy(alpha = 0.45f),
                        start = Offset(centerX + torsoW * 0.08f, shoulderY + h * 0.10f),
                        end = Offset(centerX + torsoW * 0.16f, feetY - h * 0.09f + bodyLift),
                        strokeWidth = h * 0.012f
                    )
                    // Gold embroidered hem
                    drawLine(
                        color = Color(0xFFF3C65F),
                        start = Offset(centerX - torsoW * 0.62f, feetY - h * 0.10f + bodyLift),
                        end = Offset(centerX + torsoW * 0.62f, feetY - h * 0.10f + bodyLift),
                        strokeWidth = h * 0.018f,
                        cap = StrokeCap.Round
                    )
                    // Delicate robe embroidery dots along hem
                    for (dot in -2..2) {
                        drawCircle(
                            Color(0xFFFFF2C8),
                            h * 0.008f,
                            Offset(centerX + dot * torsoW * 0.21f, feetY - h * 0.128f + bodyLift)
                        )
                    }
                }
                else -> {
                    val tunicHeight = if (isKurta) h * 0.34f else h * 0.285f
                    val tunicPath = Path().apply {
                        moveTo(centerX - torsoW * 0.47f, shoulderY)
                        lineTo(centerX + torsoW * 0.47f, shoulderY)
                        lineTo(centerX + torsoW * 0.56f, shoulderY + tunicHeight)
                        quadraticTo(centerX, shoulderY + tunicHeight + h * 0.025f, centerX - torsoW * 0.56f, shoulderY + tunicHeight)
                        close()
                    }
                    drawPath(tunicPath, brush = torsoBrush)
                    // Subtle tailored hem trim
                    drawLine(
                        color = outfitHighlight.copy(alpha = 0.65f),
                        start = Offset(centerX - torsoW * 0.48f, shoulderY + tunicHeight - h * 0.014f),
                        end = Offset(centerX + torsoW * 0.48f, shoulderY + tunicHeight - h * 0.014f),
                        strokeWidth = h * 0.010f,
                        cap = StrokeCap.Round
                    )

                    // Waist belt / sash detail
                    drawRoundRect(
                        color = darken(outfit, 0.28f),
                        topLeft = Offset(centerX - torsoW * 0.49f, shoulderY + h * 0.205f),
                        size = Size(torsoW * 0.98f, h * 0.032f),
                        cornerRadius = CornerRadius(h * 0.015f)
                    )
                    drawRoundRect(
                        color = Color(0xFFF3C65F),
                        topLeft = Offset(centerX + torsoW * 0.04f, shoulderY + h * 0.203f),
                        size = Size(h * 0.038f, h * 0.036f),
                        cornerRadius = CornerRadius(h * 0.008f)
                    )
                }
            }

            // Outfit-specific layered details
            if (config.outfitStyleIndex == 2) { // Explorer utility vest
                drawRoundRect(
                    color = Color(0xFFF2E6CE),
                    topLeft = Offset(centerX - torsoW * 0.45f, shoulderY + h * 0.01f),
                    size = Size(torsoW * 0.30f, h * 0.19f),
                    cornerRadius = CornerRadius(h * 0.025f)
                )
                drawRoundRect(
                    color = Color(0xFFF2E6CE),
                    topLeft = Offset(centerX + torsoW * 0.15f, shoulderY + h * 0.01f),
                    size = Size(torsoW * 0.30f, h * 0.19f),
                    cornerRadius = CornerRadius(h * 0.025f)
                )
                // Little chest pocket
                drawRoundRect(
                    color = Color(0xFFDFCFAF),
                    topLeft = Offset(centerX + torsoW * 0.19f, shoulderY + h * 0.11f),
                    size = Size(torsoW * 0.21f, h * 0.055f),
                    cornerRadius = CornerRadius(h * 0.012f)
                )
            } else if (isKurta) { // Traditional gold collar placket & buttons
                drawLine(
                    color = Color(0xFFF3C65F),
                    start = Offset(centerX + torsoW * 0.04f, shoulderY + h * 0.01f),
                    end = Offset(centerX + torsoW * 0.04f, shoulderY + h * 0.145f),
                    strokeWidth = h * 0.020f,
                    cap = StrokeCap.Round
                )
                drawCircle(Color(0xFFFDF5DF), h * 0.009f, Offset(centerX + torsoW * 0.04f, shoulderY + h * 0.05f))
                drawCircle(Color(0xFFFDF5DF), h * 0.009f, Offset(centerX + torsoW * 0.04f, shoulderY + h * 0.095f))
            }

            // Backpack shoulder straps
            if (config.backpackIndex > 0) {
                drawLine(
                    color = packShadow,
                    start = Offset(centerX - torsoW * 0.28f, shoulderY + h * 0.005f),
                    end = Offset(centerX - torsoW * 0.34f, shoulderY + h * 0.17f),
                    strokeWidth = h * 0.026f,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = packShadow,
                    start = Offset(centerX + torsoW * 0.26f, shoulderY + h * 0.005f),
                    end = Offset(centerX + torsoW * 0.24f, shoulderY + h * 0.17f),
                    strokeWidth = h * 0.026f,
                    cap = StrokeCap.Round
                )
            }

            // Neck & soft chin shadow
            drawRoundRect(
                color = skinShadow,
                topLeft = Offset(centerX - h * 0.042f, shoulderY - h * 0.055f),
                size = Size(h * 0.084f, h * 0.082f),
                cornerRadius = CornerRadius(h * 0.03f)
            )
            // Collar ring
            drawArc(
                color = Color(0xFFF6EEDF),
                startAngle = 15f,
                sweepAngle = 150f,
                useCenter = false,
                topLeft = Offset(centerX - h * 0.07f, shoulderY - h * 0.025f),
                size = Size(h * 0.14f, h * 0.065f),
                style = Stroke(width = h * 0.018f, cap = StrokeCap.Round)
            )

            // Scarf accessory with gentle fringed ends
            if (config.accessoryIndex == 1) {
                val scarfSway = if (animState == CharacterAnimState.WALK) walkStride * h * 0.015f else sin(t * 2.1f) * h * 0.008f
                drawRoundRect(
                    brush = Brush.horizontalGradient(listOf(Color(0xFFD79B2A), Color(0xFFF3C65F), Color(0xFFD79B2A))),
                    topLeft = Offset(centerX - torsoW * 0.44f, shoulderY - h * 0.025f),
                    size = Size(torsoW * 0.88f, h * 0.055f),
                    cornerRadius = CornerRadius(h * 0.03f)
                )
                drawRoundRect(
                    color = Color(0xFFE5B342),
                    topLeft = Offset(centerX + torsoW * 0.10f + scarfSway * 0.3f, shoulderY + h * 0.01f),
                    size = Size(h * 0.055f, h * 0.13f),
                    cornerRadius = CornerRadius(h * 0.02f)
                )
                for (f in 0..2) {
                    val fx = centerX + torsoW * 0.10f + scarfSway * 0.3f + h * (0.012f + f * 0.016f)
                    drawLine(
                        color = Color(0xFFFDF2CA),
                        start = Offset(fx, shoulderY + h * 0.136f),
                        end = Offset(fx + scarfSway * 0.5f, shoulderY + h * 0.158f),
                        strokeWidth = h * 0.007f,
                        cap = StrokeCap.Round
                    )
                }
            }

            // Role badge dot (optional subtle indicator for scripted NPCs)
            if (drawRoleBadgeColor != null) {
                drawCircle(Color.White, h * 0.030f, Offset(centerX - torsoW * 0.24f, shoulderY + h * 0.09f))
                drawCircle(drawRoleBadgeColor, h * 0.020f, Offset(centerX - torsoW * 0.24f, shoulderY + h * 0.09f))
            }

            // HEAD GROUP
            val headPivot = Offset(centerX, headCenterY + headR * 0.8f)
            val headNod = when (animState) {
                CharacterAnimState.WALK -> walkStride * 2.4f
                CharacterAnimState.WAVE -> -3f
                CharacterAnimState.CELEBRATE -> sin(t * 8f) * 3f
                else -> sin(t * 2.4f) * 1.2f
            }

            withTransform({
                rotate(degrees = headNod, pivot = headPivot)
            }) {
                // Back hair volume (for styles 1, 2, 3 when not wearing hijab)
                if (config.headwearIndex != 1 && config.hairIndex >= 1) {
                    drawOval(
                        color = darken(hair, 0.18f),
                        topLeft = Offset(centerX - headR * 1.12f, headCenterY - headR * 0.72f),
                        size = Size(headR * 2.24f, headR * 1.72f)
                    )
                }

                // Sculpted ears (hidden by hijab)
                if (config.headwearIndex != 1) {
                    drawCircle(skinShadow, headR * 0.22f, Offset(centerX - headR * 0.94f, headCenterY + headR * 0.08f))
                    drawCircle(skin, headR * 0.19f, Offset(centerX - headR * 0.92f, headCenterY + headR * 0.08f))
                    drawCircle(skinShadow, headR * 0.16f, Offset(centerX + headR * 0.92f, headCenterY + headR * 0.08f))
                }

                // Head shape with soft jawline + 3D radial shading
                drawOval(
                    brush = Brush.radialGradient(
                        colors = listOf(skinHighlight, skin, skinShadow),
                        center = Offset(centerX + headR * 0.18f, headCenterY - headR * 0.26f),
                        radius = headR * 1.48f
                    ),
                    topLeft = Offset(centerX - headR * 0.95f, headCenterY - headR * 1.04f),
                    size = Size(headR * 1.90f, headR * 2.04f)
                )

                // Hair / Hijab front crown
                if (config.headwearIndex == 1) {
                    // Hijab framing arch + undercap
                    drawArc(
                        color = darken(outfit, 0.30f),
                        startAngle = 190f,
                        sweepAngle = 160f,
                        useCenter = false,
                        topLeft = Offset(centerX - headR * 0.98f, headCenterY - headR * 1.08f),
                        size = Size(headR * 1.96f, headR * 1.38f),
                        style = Stroke(width = headR * 0.18f)
                    )
                    val crownPath = Path().apply {
                        moveTo(centerX - headR * 1.06f, headCenterY + headR * 0.22f)
                        cubicTo(
                            centerX - headR * 1.24f, headCenterY - headR * 1.38f,
                            centerX + headR * 1.18f, headCenterY - headR * 1.38f,
                            centerX + headR * 1.04f, headCenterY + headR * 0.10f
                        )
                        cubicTo(
                            centerX + headR * 0.78f, headCenterY - headR * 0.74f,
                            centerX - headR * 0.68f, headCenterY - headR * 0.74f,
                            centerX - headR * 1.06f, headCenterY + headR * 0.22f
                        )
                        close()
                    }
                    drawPath(crownPath, brush = Brush.linearGradient(listOf(outfitHighlight, outfit, outfitShadow)))
                    // Subtle sheen highlight on hijab crown
                    drawArc(
                        color = Color.White.copy(alpha = 0.25f),
                        startAngle = 215f,
                        sweepAngle = 60f,
                        useCenter = false,
                        topLeft = Offset(centerX - headR * 0.85f, headCenterY - headR * 1.05f),
                        size = Size(headR * 1.70f, headR * 1.10f),
                        style = Stroke(width = headR * 0.08f, cap = StrokeCap.Round)
                    )
                    // Delicate gold hijab pin on side drape
                    drawCircle(Color(0xFFF3C65F), headR * 0.085f, Offset(centerX - headR * 0.82f, headCenterY + headR * 0.56f))
                    drawCircle(Color(0xFFFFF8E2), headR * 0.035f, Offset(centerX - headR * 0.84f, headCenterY + headR * 0.53f))
                } else {
                    // Natural styled hair crown with fringe
                    val hairPath = Path().apply {
                        moveTo(centerX - headR * 1.00f, headCenterY + headR * 0.05f)
                        cubicTo(
                            centerX - headR * 1.18f, headCenterY - headR * 1.32f,
                            centerX + headR * 1.16f, headCenterY - headR * 1.35f,
                            centerX + headR * 1.00f, headCenterY - headR * 0.04f
                        )
                        quadraticTo(centerX + headR * 0.56f, headCenterY - headR * 0.62f, centerX + headR * 0.12f, headCenterY - headR * 0.52f)
                        quadraticTo(centerX - headR * 0.36f, headCenterY - headR * 0.74f, centerX - headR * 1.00f, headCenterY + headR * 0.05f)
                        close()
                    }
                    drawPath(hairPath, brush = Brush.verticalGradient(listOf(hairHighlight, hair)))
                    if (config.hairIndex == 2) { // Soft textured curls
                        drawCircle(hair, headR * 0.28f, Offset(centerX - headR * 0.90f, headCenterY - headR * 0.18f))
                        drawCircle(hair, headR * 0.24f, Offset(centerX - headR * 0.64f, headCenterY - headR * 0.86f))
                        drawCircle(hair, headR * 0.24f, Offset(centerX + headR * 0.42f, headCenterY - headR * 0.88f))
                    } else if (config.hairIndex == 3) { // Neat ponytail puff
                        drawCircle(hair, headR * 0.36f, Offset(centerX - headR * 0.92f, headCenterY - headR * 0.42f))
                        drawCircle(Color(0xFFF3C65F), headR * 0.11f, Offset(centerX - headR * 0.74f, headCenterY - headR * 0.42f))
                    } else {
                        // Subtle silky hair sheen arc
                        drawArc(
                            color = hairHighlight.copy(alpha = 0.55f),
                            startAngle = 215f,
                            sweepAngle = 72f,
                            useCenter = false,
                            topLeft = Offset(centerX - headR * 0.74f, headCenterY - headR * 0.98f),
                            size = Size(headR * 1.48f, headR * 0.90f),
                            style = Stroke(width = headR * 0.09f, cap = StrokeCap.Round)
                        )
                    }
                }

                // Cultural headwear overlays (Kufi / Sun Hat)
                when (config.headwearIndex) {
                    2 -> { // Stitched Kufi / Songkok
                        drawRoundRect(
                            brush = Brush.horizontalGradient(listOf(Color(0xFF0A392B), Color(0xFF135C47), Color(0xFF0A392B))),
                            topLeft = Offset(centerX - headR * 0.92f, headCenterY - headR * 1.18f),
                            size = Size(headR * 1.84f, headR * 0.58f),
                            cornerRadius = CornerRadius(headR * 0.18f)
                        )
                        drawLine(
                            color = Color(0xFFF3C65F),
                            start = Offset(centerX - headR * 0.88f, headCenterY - headR * 0.68f),
                            end = Offset(centerX + headR * 0.88f, headCenterY - headR * 0.68f),
                            strokeWidth = headR * 0.07f,
                            cap = StrokeCap.Round
                        )
                    }
                    3 -> { // Woven explorer sun hat
                        drawOval(
                            brush = Brush.horizontalGradient(listOf(Color(0xFFC78E28), Color(0xFFE7B650), Color(0xFFC78E28))),
                            topLeft = Offset(centerX - headR * 1.38f, headCenterY - headR * 0.82f),
                            size = Size(headR * 2.76f, headR * 0.42f)
                        )
                        drawRoundRect(
                            brush = Brush.verticalGradient(listOf(Color(0xFFF0C96D), Color(0xFFD79B2A))),
                            topLeft = Offset(centerX - headR * 0.80f, headCenterY - headR * 1.30f),
                            size = Size(headR * 1.60f, headR * 0.62f),
                            cornerRadius = CornerRadius(headR * 0.22f)
                        )
                        drawRoundRect(
                            color = Color(0xFF156E55),
                            topLeft = Offset(centerX - headR * 0.80f, headCenterY - headR * 0.84f),
                            size = Size(headR * 1.60f, headR * 0.14f),
                            cornerRadius = CornerRadius(headR * 0.06f)
                        )
                    }
                }

                // Flower pin accessory
                if (config.accessoryIndex == 2) {
                    val fx = centerX - headR * 0.64f
                    val fy = headCenterY - headR * 0.64f
                    for (angle in 0 until 360 step 72) {
                        val rad = angle * PI.toFloat() / 180f
                        drawCircle(Color(0xFFFFF2C8), headR * 0.10f, Offset(fx + cos(rad) * headR * 0.11f, fy + sin(rad) * headR * 0.11f))
                    }
                    drawCircle(Color(0xFFD85B45), headR * 0.09f, Offset(fx, fy))
                }

                // Soft cheek warmth (extra rosy during joyful laugh / celebrate)
                val blushAlpha = if (config.expressionIndex == 2 || animState == CharacterAnimState.CELEBRATE) 0.44f else 0.22f
                drawOval(
                    color = Color(0xFFD85B45).copy(alpha = blushAlpha),
                    topLeft = Offset(centerX - headR * 0.56f, headCenterY + headR * 0.18f),
                    size = Size(headR * 0.34f, headR * 0.20f)
                )
                drawOval(
                    color = Color(0xFFD85B45).copy(alpha = blushAlpha),
                    topLeft = Offset(centerX + headR * 0.36f, headCenterY + headR * 0.18f),
                    size = Size(headR * 0.30f, headR * 0.20f)
                )

                // Slight 3/4 turn offset for expressive human depth
                val eyeShiftX = headR * 0.12f
                val eyeY = headCenterY + headR * 0.02f
                val eyeSpacing = headR * 0.34f
                val browColor = darken(hair, 0.08f)
                val browLift = when (config.expressionIndex) {
                    1 -> -headR * 0.08f // curious raised brows
                    2 -> -headR * 0.04f // joyful laugh
                    3 -> headR * 0.02f  // calm gentle
                    else -> 0f
                }

                // Soft curved eyebrows
                drawArc(
                    color = browColor,
                    startAngle = 200f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = Offset(centerX + eyeShiftX - eyeSpacing - headR * 0.16f, eyeY - headR * 0.32f + browLift),
                    size = Size(headR * 0.32f, headR * 0.16f),
                    style = Stroke(width = headR * 0.06f, cap = StrokeCap.Round)
                )
                drawArc(
                    color = browColor,
                    startAngle = 200f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = Offset(centerX + eyeShiftX + eyeSpacing - headR * 0.14f, eyeY - headR * 0.32f + browLift),
                    size = Size(headR * 0.28f, headR * 0.16f),
                    style = Stroke(width = headR * 0.06f, cap = StrokeCap.Round)
                )

                // Expressive layered eyes (iris gradient + specular highlights + blinking)
                if (config.expressionIndex == 2 || isBlinking) {
                    drawArc(
                        Color(0xFF1F2421), 180f, 180f, false,
                        Offset(centerX + eyeShiftX - eyeSpacing - headR * 0.13f, eyeY - headR * 0.06f),
                        Size(headR * 0.26f, headR * 0.22f),
                        style = Stroke(headR * 0.065f, cap = StrokeCap.Round)
                    )
                    drawArc(
                        Color(0xFF1F2421), 180f, 180f, false,
                        Offset(centerX + eyeShiftX + eyeSpacing - headR * 0.12f, eyeY - headR * 0.06f),
                        Size(headR * 0.24f, headR * 0.22f),
                        style = Stroke(headR * 0.065f, cap = StrokeCap.Round)
                    )
                } else {
                    val eyeScale = if (config.expressionIndex == 1) 1.12f else 1.0f
                    drawLayeredEye(Offset(centerX + eyeShiftX - eyeSpacing, eyeY), headR * 0.155f * eyeScale)
                    drawLayeredEye(Offset(centerX + eyeShiftX + eyeSpacing, eyeY), headR * 0.142f * eyeScale)
                }

                // Subtle human nose hint
                drawArc(
                    color = skinShadow.copy(alpha = 0.72f),
                    startAngle = 15f,
                    sweepAngle = 150f,
                    useCenter = false,
                    topLeft = Offset(centerX + eyeShiftX - headR * 0.05f, eyeY + headR * 0.18f),
                    size = Size(headR * 0.12f, headR * 0.08f),
                    style = Stroke(width = headR * 0.042f, cap = StrokeCap.Round)
                )

                // Friendly mouth with expressive storybook detail
                val mouthColor = Color(0xFF6B352D)
                val smilePath = Path().apply {
                    when (config.expressionIndex) {
                        1 -> addOval(Rect(centerX + eyeShiftX - headR * 0.10f, headCenterY + headR * 0.36f, centerX + eyeShiftX + headR * 0.10f, headCenterY + headR * 0.56f))
                        3 -> {
                            moveTo(centerX + eyeShiftX - headR * 0.20f, headCenterY + headR * 0.42f)
                            quadraticTo(centerX + eyeShiftX, headCenterY + headR * 0.54f, centerX + eyeShiftX + headR * 0.20f, headCenterY + headR * 0.42f)
                        }
                        else -> {
                            moveTo(centerX + eyeShiftX - headR * 0.26f, headCenterY + headR * 0.38f)
                            quadraticTo(centerX + eyeShiftX, headCenterY + headR * 0.68f, centerX + eyeShiftX + headR * 0.26f, headCenterY + headR * 0.38f)
                        }
                    }
                }
                if (config.expressionIndex == 0 || config.expressionIndex == 2 || animState == CharacterAnimState.CELEBRATE) {
                    drawPath(smilePath, color = Color(0xFFC96B5E))
                    // Subtle joyful smile highlight arc
                    drawLine(
                        color = Color.White.copy(alpha = 0.86f),
                        start = Offset(centerX + eyeShiftX - headR * 0.14f, headCenterY + headR * 0.42f),
                        end = Offset(centerX + eyeShiftX + headR * 0.14f, headCenterY + headR * 0.42f),
                        strokeWidth = headR * 0.036f,
                        cap = StrokeCap.Round
                    )
                } else if (config.expressionIndex == 1) {
                    drawPath(smilePath, color = Color(0xFF9F4B42))
                }
                drawPath(smilePath, color = mouthColor, style = Stroke(headR * 0.055f, cap = StrokeCap.Round, join = StrokeJoin.Round))

                // Round glasses accessory with subtle lens sheen
                if (config.accessoryIndex == 3) {
                    val leftEyeC = Offset(centerX + eyeShiftX - eyeSpacing, eyeY)
                    val rightEyeC = Offset(centerX + eyeShiftX + eyeSpacing, eyeY)
                    drawCircle(Color(0x28FFFFFF), headR * 0.24f, leftEyeC)
                    drawCircle(Color(0x28FFFFFF), headR * 0.22f, rightEyeC)
                    drawCircle(Color(0xFF0F4C3A), headR * 0.24f, leftEyeC, style = Stroke(headR * 0.048f))
                    drawCircle(Color(0xFF0F4C3A), headR * 0.22f, rightEyeC, style = Stroke(headR * 0.048f))
                    drawLine(
                        Color(0xFF0F4C3A),
                        Offset(leftEyeC.x + headR * 0.24f, eyeY),
                        Offset(rightEyeC.x - headR * 0.22f, eyeY),
                        strokeWidth = headR * 0.045f
                    )
                }
            }

            // Front arm (in front of torso) + optional watering can prop
            val shoulderRight = Offset(centerX + torsoW * 0.42f, shoulderY + h * 0.03f)
            drawArticulatedArm(
                pivot = shoulderRight,
                length = h * 0.23f,
                width = h * 0.072f,
                angleDeg = rightArmAngle,
                sleeveColor = outfit,
                cuffColor = Color(0xFFFFF6E5),
                skinColor = skin,
                isLongSleeve = isModestRobe || isKurta,
                holdingWateringCan = animState == CharacterAnimState.WATER,
                phase = t
            )
        }

        // Emote FX particles: cute heart path for CARE & crisp 4-point sparkles for CELEBRATE
        if (animState == CharacterAnimState.CARE) {
            val lift = (t * 0.85f) % 1f
            val heartAlpha = (1f - lift).coerceIn(0f, 1f)
            drawMiniHeart(
                center = Offset(centerX + h * 0.20f, headCenterY - headR * 0.72f - lift * h * 0.18f),
                sizePx = h * 0.072f,
                color = Color(0xFFD85B45).copy(alpha = heartAlpha)
            )
            drawSparkleStar(
                center = Offset(centerX + h * 0.30f, headCenterY - headR * 0.36f - lift * h * 0.20f),
                radius = h * 0.032f,
                color = Color(0xFFF3C65F).copy(alpha = heartAlpha)
            )
        } else if (animState == CharacterAnimState.CELEBRATE) {
            val burst = (t * 1.35f) % 1f
            val a = (1f - burst * 0.85f).coerceIn(0f, 1f)
            drawSparkleStar(
                center = Offset(centerX - h * 0.30f - burst * h * 0.08f, headCenterY - headR * 0.85f - burst * h * 0.14f),
                radius = h * 0.048f,
                color = Color(0xFFF3C65F).copy(alpha = a)
            )
            drawSparkleStar(
                center = Offset(centerX + h * 0.32f + burst * h * 0.08f, headCenterY - headR * 0.78f - burst * h * 0.16f),
                radius = h * 0.042f,
                color = Color(0xFF219690).copy(alpha = a)
            )
            drawSparkleStar(
                center = Offset(centerX + h * 0.04f, headCenterY - headR * 1.48f - burst * h * 0.10f),
                radius = h * 0.038f,
                color = Color(0xFFD85B45).copy(alpha = a)
            )
        }
    }
}

private fun DrawScope.drawMiniHeart(center: Offset, sizePx: Float, color: Color) {
    val s = sizePx
    val p = Path().apply {
        moveTo(center.x, center.y + s * 0.42f)
        cubicTo(
            center.x - s * 0.65f, center.y - s * 0.05f,
            center.x - s * 0.50f, center.y - s * 0.55f,
            center.x, center.y - s * 0.18f
        )
        cubicTo(
            center.x + s * 0.50f, center.y - s * 0.55f,
            center.x + s * 0.65f, center.y - s * 0.05f,
            center.x, center.y + s * 0.42f
        )
        close()
    }
    drawPath(p, color)
}

private fun DrawScope.drawSparkleStar(center: Offset, radius: Float, color: Color) {
    val r = radius
    val inner = r * 0.30f
    val p = Path().apply {
        moveTo(center.x, center.y - r)
        lineTo(center.x + inner, center.y - inner)
        lineTo(center.x + r, center.y)
        lineTo(center.x + inner, center.y + inner)
        lineTo(center.x, center.y + r)
        lineTo(center.x - inner, center.y + inner)
        lineTo(center.x - r, center.y)
        lineTo(center.x - inner, center.y - inner)
        close()
    }
    drawPath(p, color)
}

private fun DrawScope.drawLayeredEye(center: Offset, radius: Float) {
    // Sclera
    drawOval(
        color = Color.White,
        topLeft = Offset(center.x - radius * 1.05f, center.y - radius * 1.15f),
        size = Size(radius * 2.10f, radius * 2.30f)
    )
    // Upper lash line for warm focus
    drawArc(
        color = Color(0xFF1A2220),
        startAngle = 195f,
        sweepAngle = 150f,
        useCenter = false,
        topLeft = Offset(center.x - radius * 1.12f, center.y - radius * 1.20f),
        size = Size(radius * 2.24f, radius * 1.80f),
        style = Stroke(width = radius * 0.34f, cap = StrokeCap.Round)
    )
    // Iris with subtle gradient
    drawCircle(
        brush = Brush.verticalGradient(
            colors = listOf(Color(0xFF263B32), Color(0xFF53402A), Color(0xFF7B5634)),
            startY = center.y - radius * 0.8f,
            endY = center.y + radius * 0.9f
        ),
        radius = radius * 0.82f,
        center = Offset(center.x + radius * 0.06f, center.y + radius * 0.04f)
    )
    // Pupil
    drawCircle(
        color = Color(0xFF131917),
        radius = radius * 0.44f,
        center = Offset(center.x + radius * 0.06f, center.y + radius * 0.06f)
    )
    // Twin crisp specular catchlights
    drawCircle(Color.White, radius * 0.27f, Offset(center.x - radius * 0.22f, center.y - radius * 0.32f))
    drawCircle(Color.White.copy(alpha = 0.85f), radius * 0.13f, Offset(center.x + radius * 0.28f, center.y + radius * 0.30f))
}

private fun DrawScope.drawArticulatedLeg(
    pivot: Offset,
    length: Float,
    width: Float,
    angleDeg: Float,
    pantsColor: Color,
    shoeColor: Color,
    soleColor: Color,
    hideUpper: Boolean
) {
    rotate(degrees = angleDeg, pivot = pivot) {
        if (!hideUpper) {
            drawRoundRect(
                color = pantsColor,
                topLeft = Offset(pivot.x - width / 2f, pivot.y),
                size = Size(width, length * 0.88f),
                cornerRadius = CornerRadius(width * 0.42f)
            )
        }
        // Two-tone rounded sneaker/shoe with toe cap highlight & sole
        val shoeTop = pivot.y + length * 0.80f
        val shoeH = length * 0.24f
        val shoeW = width * 1.48f
        drawRoundRect(
            color = shoeColor,
            topLeft = Offset(pivot.x - width * 0.56f, shoeTop),
            size = Size(shoeW, shoeH),
            cornerRadius = CornerRadius(shoeH * 0.48f)
        )
        drawRoundRect(
            color = soleColor,
            topLeft = Offset(pivot.x - width * 0.56f, shoeTop + shoeH * 0.68f),
            size = Size(shoeW, shoeH * 0.34f),
            cornerRadius = CornerRadius(shoeH * 0.20f)
        )
        // Small warm lace tick & toe cap gleam
        drawLine(
            color = soleColor.copy(alpha = 0.85f),
            start = Offset(pivot.x + width * 0.02f, shoeTop + shoeH * 0.26f),
            end = Offset(pivot.x + width * 0.28f, shoeTop + shoeH * 0.26f),
            strokeWidth = shoeH * 0.12f,
            cap = StrokeCap.Round
        )
    }
}

private fun DrawScope.drawArticulatedArm(
    pivot: Offset,
    length: Float,
    width: Float,
    angleDeg: Float,
    sleeveColor: Color,
    cuffColor: Color,
    skinColor: Color,
    isLongSleeve: Boolean,
    holdingWateringCan: Boolean = false,
    phase: Float = 0f
) {
    rotate(degrees = angleDeg, pivot = pivot) {
        val sleeveLen = if (isLongSleeve) length * 0.82f else length * 0.46f
        if (!isLongSleeve) {
            drawRoundRect(
                color = skinColor,
                topLeft = Offset(pivot.x - width * 0.44f, pivot.y + sleeveLen * 0.72f),
                size = Size(width * 0.88f, length * 0.58f),
                cornerRadius = CornerRadius(width * 0.42f)
            )
        }
        drawRoundRect(
            color = sleeveColor,
            topLeft = Offset(pivot.x - width / 2f, pivot.y),
            size = Size(width, sleeveLen),
            cornerRadius = CornerRadius(width * 0.45f)
        )
        drawRoundRect(
            color = cuffColor,
            topLeft = Offset(pivot.x - width * 0.48f, pivot.y + sleeveLen - width * 0.26f),
            size = Size(width * 0.96f, width * 0.26f),
            cornerRadius = CornerRadius(width * 0.14f)
        )
        val handCenter = Offset(pivot.x, pivot.y + length * 0.96f)
        drawCircle(color = skinColor, radius = width * 0.52f, center = handCenter)

        if (holdingWateringCan) {
            // Cozy emerald watering can tilted gently with animated droplets
            val canW = width * 2.1f
            val canH = width * 1.55f
            val canX = handCenter.x + width * 0.15f
            val canY = handCenter.y - canH * 0.15f
            drawRoundRect(Color(0xFF219690), Offset(canX, canY), Size(canW, canH), CornerRadius(canH * 0.25f))
            // Spout
            drawLine(
                color = Color(0xFF156E55),
                start = Offset(canX + canW * 0.9f, canY + canH * 0.6f),
                end = Offset(canX + canW * 1.55f, canY + canH * 0.22f),
                strokeWidth = width * 0.34f,
                cap = StrokeCap.Round
            )
            // Water droplets
            val dropShift = (phase * 2.6f) % 1f
            drawCircle(
                Color(0xFF5DC4D4).copy(alpha = 1f - dropShift * 0.8f),
                width * 0.22f,
                Offset(canX + canW * 1.72f + dropShift * width * 0.6f, canY + canH * 0.32f + dropShift * canH * 1.3f)
            )
            drawCircle(
                Color(0xFF5DC4D4).copy(alpha = 0.85f),
                width * 0.18f,
                Offset(canX + canW * 1.65f + ((dropShift + 0.5f) % 1f) * width * 0.5f, canY + canH * 0.35f + ((dropShift + 0.5f) % 1f) * canH * 1.25f)
            )
        }
    }
}

private fun darken(color: Color, factor: Float): Color = Color(
    red = (color.red * (1f - factor)).coerceIn(0f, 1f),
    green = (color.green * (1f - factor)).coerceIn(0f, 1f),
    blue = (color.blue * (1f - factor)).coerceIn(0f, 1f),
    alpha = color.alpha
)

private fun lighten(color: Color, factor: Float): Color = Color(
    red = (color.red + (1f - color.red) * factor).coerceIn(0f, 1f),
    green = (color.green + (1f - color.green) * factor).coerceIn(0f, 1f),
    blue = (color.blue + (1f - color.blue) * factor).coerceIn(0f, 1f),
    alpha = color.alpha
)
