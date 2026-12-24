package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppLanguage
import com.example.data.CharacterConfig
import com.example.data.Resources
import com.example.ui.theme.CreamBorder
import com.example.ui.theme.CreamCardAlt
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.GoldSoft
import com.example.ui.theme.GoldWarm
import com.example.ui.theme.InkDark
import com.example.ui.theme.TurquoiseAccent
import com.example.ui.theme.TurquoiseSoft

val skinTones = listOf(
    Color(0xFFF6D7C3),
    Color(0xFFE9BA96),
    Color(0xFFD19A6E),
    Color(0xFFB57B50),
    Color(0xFF8C5A37),
    Color(0xFF633E24)
)

val hairColors = listOf(
    Color(0xFF261E19),
    Color(0xFF4F3424),
    Color(0xFF7D5234),
    Color(0xFF1F2730),
    Color(0xFF9C6B3B)
)

val outfitColors = listOf(
    Color(0xFF156E55), // Emerald
    Color(0xFF219690), // Turquoise
    Color(0xFFD79B2A), // Soft Gold
    Color(0xFFD85B45), // Coral
    Color(0xFF6F539A), // Lavender
    Color(0xFF2E6B8A)  // Sky Blue
)

val backpackColors = listOf(
    Color(0xFFD79B2A),
    Color(0xFFD85B45),
    Color(0xFF2E6B8A),
    Color(0xFF6BA648)
)

@Composable
fun LanguageSwitcherRow(
    current: AppLanguage,
    onSelect: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(999.dp))
            .background(CreamCardAlt)
            .border(1.dp, CreamBorder, RoundedCornerShape(999.dp))
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AppLanguage.entries.forEach { lang ->
            val selected = lang == current
            Box(
                modifier = Modifier
                    .height(40.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(if (selected) EmeraldDeep else Color.Transparent)
                    .clickable { onSelect(lang) }
                    .padding(horizontal = 14.dp)
                    .testTag("lang_${lang.code}"),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = lang.shortLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = if (selected) CreamSurface else InkDark,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun ResourceHudBar(
    childName: String,
    character: CharacterConfig,
    resources: Resources,
    reducedMotion: Boolean,
    onOpenCharacter: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = CreamSurface,
        border = BorderStroke(1.dp, CreamBorder),
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(onClick = onOpenCharacter)
                    .padding(end = 8.dp)
                    .testTag("hud_character_button"),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(EmeraldSoft)
                        .border(1.5.dp, EmeraldPrimary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    CharacterAvatarCanvas(
                        config = character,
                        size = 40.dp,
                        animate = !reducedMotion
                    )
                }
                Spacer(Modifier.width(8.dp))
                Text(
                    text = childName,
                    style = MaterialTheme.typography.titleSmall,
                    color = InkDark,
                    maxLines = 1
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                ResourceChip("🪙", "${resources.coins}", GoldSoft)
                ResourceChip("🪵", "${resources.wood}", CreamCardAlt)
                ResourceChip("🌱", "${resources.seeds}", TurquoiseSoft)
            }
        }
    }
}

@Composable
private fun ResourceChip(emoji: String, value: String, bg: Color) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(bg)
            .border(1.dp, CreamBorder, RoundedCornerShape(999.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(text = emoji, fontSize = 13.sp)
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium,
            color = InkDark,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun GeometricHeaderPattern(
    tint: Color = GoldWarm.copy(alpha = 0.18f),
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val step = 64f
        var y = 24f
        while (y < size.height + step) {
            var x = 24f
            while (x < size.width + step) {
                drawOctagram(center = Offset(x, y), radius = 18f, color = tint)
                x += step
            }
            y += step
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawOctagram(
    center: Offset,
    radius: Float,
    color: Color
) {
    val side = radius * 1.4f
    val topLeft = Offset(center.x - side / 2f, center.y - side / 2f)
    drawRect(color = color, topLeft = topLeft, size = Size(side, side), style = Stroke(width = 1.6f))
    rotate(degrees = 45f, pivot = center) {
        drawRect(color = color, topLeft = topLeft, size = Size(side, side), style = Stroke(width = 1.6f))
    }
}

/**
 * Original rounded storybook character rendered on Canvas.
 * Supports skin tone, hair, modest/cultural clothing, hijab/kufi/hat, backpack, expression & accessories.
 */
@Composable
fun CharacterAvatarCanvas(
    config: CharacterConfig,
    size: Dp,
    animate: Boolean = true,
    modifier: Modifier = Modifier
) {
    val bounceY = if (animate) {
        val inf = rememberInfiniteTransition(label = "avatar_bounce")
        val v by inf.animateFloat(
            initialValue = 0f,
            targetValue = -3.5f,
            animationSpec = infiniteRepeatable(
                animation = tween(1600, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "bounce"
        )
        v
    } else 0f

    val skin = skinTones[config.skinIndex.mod(skinTones.size)]
    val hair = hairColors[config.hairIndex.mod(hairColors.size)]
    val outfit = outfitColors[config.outfitColorIndex.mod(outfitColors.size)]
    val pack = backpackColors[config.backpackIndex.mod(backpackColors.size)]

    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            val cx = w / 2f
            val dy = bounceY * (h / 120f)

            // Soft ground shadow
            drawOval(
                color = Color(0x220F4C3A),
                topLeft = Offset(cx - w * 0.24f, h * 0.87f),
                size = Size(w * 0.48f, h * 0.08f)
            )

            // Backpack behind body
            if (config.backpackIndex > 0) {
                drawRoundRect(
                    color = pack,
                    topLeft = Offset(cx - w * 0.26f, h * 0.50f + dy),
                    size = Size(w * 0.52f, h * 0.30f),
                    cornerRadius = CornerRadius(w * 0.12f, w * 0.12f)
                )
            }

            // Shoes / feet
            drawOval(Color(0xFF4B372B), Offset(cx - w * 0.19f, h * 0.81f + dy), Size(w * 0.15f, h * 0.08f))
            drawOval(Color(0xFF4B372B), Offset(cx + w * 0.04f, h * 0.81f + dy), Size(w * 0.15f, h * 0.08f))

            // Body / Outfit styles
            val bodyWidth = if (config.outfitStyleIndex == 1) w * 0.48f else w * 0.40f
            val bodyHeight = if (config.outfitStyleIndex == 1) h * 0.37f else h * 0.32f
            drawRoundRect(
                color = outfit,
                topLeft = Offset(cx - bodyWidth / 2f, h * 0.49f + dy),
                size = Size(bodyWidth, bodyHeight),
                cornerRadius = CornerRadius(w * 0.14f, w * 0.14f)
            )

            // Outfit trim / vest / traditional collar
            when (config.outfitStyleIndex) {
                2 -> { // Explorer vest
                    drawRoundRect(
                        color = Color(0xFFF3E4C6),
                        topLeft = Offset(cx - w * 0.10f, h * 0.50f + dy),
                        size = Size(w * 0.20f, h * 0.28f),
                        cornerRadius = CornerRadius(w * 0.05f, w * 0.05f)
                    )
                }
                3 -> { // Traditional gold trim collar
                    drawLine(
                        color = Color(0xFFF3C65F),
                        start = Offset(cx, h * 0.50f + dy),
                        end = Offset(cx, h * 0.68f + dy),
                        strokeWidth = w * 0.03f,
                        cap = StrokeCap.Round
                    )
                }
                1 -> { // Modest robe subtle gold hem
                    drawLine(
                        color = Color(0xFFF3C65F),
                        start = Offset(cx - bodyWidth * 0.36f, h * 0.81f + dy),
                        end = Offset(cx + bodyWidth * 0.36f, h * 0.81f + dy),
                        strokeWidth = w * 0.025f,
                        cap = StrokeCap.Round
                    )
                }
            }

            // Arms
            drawRoundRect(outfit, Offset(cx - w * 0.27f, h * 0.52f + dy), Size(w * 0.11f, h * 0.21f), CornerRadius(w * 0.06f))
            drawRoundRect(outfit, Offset(cx + w * 0.16f, h * 0.52f + dy), Size(w * 0.11f, h * 0.21f), CornerRadius(w * 0.06f))
            // Hands
            drawCircle(skin, w * 0.045f, Offset(cx - w * 0.215f, h * 0.74f + dy))
            drawCircle(skin, w * 0.045f, Offset(cx + w * 0.215f, h * 0.74f + dy))

            // Scarf accessory
            if (config.accessoryIndex == 1) {
                drawRoundRect(
                    color = Color(0xFFF3C65F),
                    topLeft = Offset(cx - w * 0.17f, h * 0.47f + dy),
                    size = Size(w * 0.34f, h * 0.075f),
                    cornerRadius = CornerRadius(w * 0.04f)
                )
            }

            // Hijab drape behind head
            if (config.headwearIndex == 1) {
                val hijabColor = outfit.copy(alpha = 0.92f)
                drawOval(
                    color = hijabColor,
                    topLeft = Offset(cx - w * 0.28f, h * 0.14f + dy),
                    size = Size(w * 0.56f, h * 0.48f)
                )
            }

            // Head
            val headR = w * 0.21f
            val headCy = h * 0.33f + dy
            drawCircle(color = skin, radius = headR, center = Offset(cx, headCy))

            // Hair (when not wearing hijab)
            if (config.headwearIndex != 1) {
                val hairPath = Path().apply {
                    moveTo(cx - headR * 1.02f, headCy)
                    cubicTo(cx - headR * 1.05f, headCy - headR * 1.25f, cx + headR * 1.05f, headCy - headR * 1.25f, cx + headR * 1.02f, headCy)
                    quadraticTo(cx, headCy - headR * 0.55f, cx - headR * 1.02f, headCy)
                    close()
                }
                drawPath(hairPath, color = hair)
                if (config.hairIndex == 2) { // Side curls
                    drawCircle(hair, headR * 0.32f, Offset(cx - headR * 0.95f, headCy + headR * 0.15f))
                    drawCircle(hair, headR * 0.32f, Offset(cx + headR * 0.95f, headCy + headR * 0.15f))
                } else if (config.hairIndex == 3) { // Little puff/ponytail
                    drawCircle(hair, headR * 0.38f, Offset(cx + headR * 0.85f, headCy - headR * 0.65f))
                }
            }

            // Headwear overlays
            when (config.headwearIndex) {
                2 -> { // Kufi / Songkok cap
                    drawRoundRect(
                        color = Color(0xFF0F4C3A),
                        topLeft = Offset(cx - headR * 0.96f, headCy - headR * 1.18f),
                        size = Size(headR * 1.92f, headR * 0.66f),
                        cornerRadius = CornerRadius(w * 0.06f)
                    )
                    drawLine(
                        color = Color(0xFFF3C65F),
                        start = Offset(cx - headR * 0.88f, headCy - headR * 0.62f),
                        end = Offset(cx + headR * 0.88f, headCy - headR * 0.62f),
                        strokeWidth = w * 0.025f
                    )
                }
                3 -> { // Cozy explorer sun hat
                    drawOval(
                        color = Color(0xFFD79B2A),
                        topLeft = Offset(cx - headR * 1.32f, headCy - headR * 0.85f),
                        size = Size(headR * 2.64f, headR * 0.42f)
                    )
                    drawRoundRect(
                        color = Color(0xFFE6B54C),
                        topLeft = Offset(cx - headR * 0.78f, headCy - headR * 1.28f),
                        size = Size(headR * 1.56f, headR * 0.60f),
                        cornerRadius = CornerRadius(w * 0.10f)
                    )
                }
            }

            // Flower pin accessory
            if (config.accessoryIndex == 2) {
                drawCircle(Color(0xFFF3C65F), w * 0.045f, Offset(cx + headR * 0.78f, headCy - headR * 0.55f))
                drawCircle(Color(0xFFD85B45), w * 0.02f, Offset(cx + headR * 0.78f, headCy - headR * 0.55f))
            }

            // Rosy cheeks
            drawCircle(Color(0x33D85B45), w * 0.04f, Offset(cx - headR * 0.56f, headCy + headR * 0.22f))
            drawCircle(Color(0x33D85B45), w * 0.04f, Offset(cx + headR * 0.56f, headCy + headR * 0.22f))

            // Eyes & Expressions
            val eyeColor = Color(0xFF182420)
            val eyeY = headCy + headR * 0.02f
            if (config.expressionIndex == 2) { // Joyful closed arc eyes
                drawArc(eyeColor, 180f, 180f, false, Offset(cx - headR * 0.52f, eyeY - headR * 0.10f), Size(headR * 0.30f, headR * 0.24f), style = Stroke(w * 0.026f, cap = StrokeCap.Round))
                drawArc(eyeColor, 180f, 180f, false, Offset(cx + headR * 0.22f, eyeY - headR * 0.10f), Size(headR * 0.30f, headR * 0.24f), style = Stroke(w * 0.026f, cap = StrokeCap.Round))
            } else {
                drawCircle(eyeColor, w * 0.028f, Offset(cx - headR * 0.36f, eyeY))
                drawCircle(eyeColor, w * 0.028f, Offset(cx + headR * 0.36f, eyeY))
                drawCircle(Color.White, w * 0.01f, Offset(cx - headR * 0.38f, eyeY - w * 0.01f))
                drawCircle(Color.White, w * 0.01f, Offset(cx + headR * 0.34f, eyeY - w * 0.01f))
            }

            // Smile
            val smilePath = Path().apply {
                when (config.expressionIndex) {
                    1 -> { // Curious tiny 'o' smile
                        addOval(androidx.compose.ui.geometry.Rect(cx - headR * 0.12f, headCy + headR * 0.26f, cx + headR * 0.12f, headCy + headR * 0.44f))
                    }
                    3 -> { // Calm gentle smile
                        moveTo(cx - headR * 0.22f, headCy + headR * 0.34f)
                        quadraticTo(cx, headCy + headR * 0.44f, cx + headR * 0.22f, headCy + headR * 0.34f)
                    }
                    else -> { // Big happy smile
                        moveTo(cx - headR * 0.28f, headCy + headR * 0.28f)
                        quadraticTo(cx, headCy + headR * 0.56f, cx + headR * 0.28f, headCy + headR * 0.28f)
                    }
                }
            }
            drawPath(smilePath, color = eyeColor, style = Stroke(w * 0.026f, cap = StrokeCap.Round))

            // Glasses accessory
            if (config.accessoryIndex == 3) {
                drawCircle(EmeraldDeep, headR * 0.28f, Offset(cx - headR * 0.36f, eyeY), style = Stroke(w * 0.018f))
                drawCircle(EmeraldDeep, headR * 0.28f, Offset(cx + headR * 0.36f, eyeY), style = Stroke(w * 0.018f))
                drawLine(EmeraldDeep, Offset(cx - headR * 0.08f, eyeY), Offset(cx + headR * 0.08f, eyeY), strokeWidth = w * 0.018f)
            }
        }
    }
}
