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
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.R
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
                    .minimumInteractiveComponentSize()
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
        color = CreamSurface.copy(alpha = 0.96f),
        border = BorderStroke(1.5.dp, GoldWarm.copy(alpha = 0.45f)),
        shadowElevation = 5.dp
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
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(EmeraldSoft)
                        .border(2.dp, GoldWarm, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    CharacterAvatarCanvas(
                        config = character,
                        size = 42.dp,
                        animate = !reducedMotion
                    )
                }
                Spacer(Modifier.width(8.dp))
                androidx.compose.foundation.layout.Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            text = childName,
                            style = MaterialTheme.typography.titleSmall,
                            color = EmeraldDeep,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(999.dp))
                                .background(EmeraldDeep)
                                .padding(horizontal = 6.dp, vertical = 1.dp)
                        ) {
                            Text(
                                text = "Lv.${resources.explorerLevel}",
                                style = MaterialTheme.typography.labelSmall,
                                color = GoldSoft,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(Modifier.height(3.dp))
                    // Slim golden XP progress bar
                    Box(
                        modifier = Modifier
                            .width(72.dp)
                            .height(5.dp)
                            .clip(RoundedCornerShape(999.dp))
                            .background(CreamCardAlt)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(resources.xpProgressFraction.coerceAtLeast(0.08f))
                                .height(5.dp)
                                .clip(RoundedCornerShape(999.dp))
                                .background(GoldWarm)
                        )
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp), verticalAlignment = Alignment.CenterVertically) {
                VectorResourceChip(value = "${resources.coins}", bg = GoldSoft) {
                    DinarCoinIcon(size = 15.dp)
                }
                VectorResourceChip(value = "${resources.wood}", bg = CreamCardAlt) {
                    CedarWoodIcon(size = 15.dp)
                }
                VectorResourceChip(value = "${resources.clay}", bg = Color(0xFFFCEFE4)) {
                    ClayBrickIcon(size = 15.dp)
                }
                VectorResourceChip(value = "${resources.seeds}", bg = TurquoiseSoft) {
                    EmeraldSeedIcon(size = 15.dp)
                }
            }
        }
    }
}

@Composable
private fun VectorResourceChip(
    value: String,
    bg: Color,
    icon: @Composable () -> Unit
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(bg)
            .border(1.dp, CreamBorder, RoundedCornerShape(999.dp))
            .padding(horizontal = 8.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        icon()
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
 * Original stylized human character rendered via the reusable layered [drawStylizedCharacter] rig.
 * Supports skin tone, hair, modest/cultural clothing, hijab/kufi/sun hat, backpack, expression,
 * accessories, and live animation states while honoring reduced-motion preferences.
 */
@Composable
fun CharacterAvatarCanvas(
    config: CharacterConfig,
    size: Dp,
    animate: Boolean = true,
    animState: CharacterAnimState = CharacterAnimState.IDLE,
    facingRight: Boolean = true,
    modifier: Modifier = Modifier
) {
    val phase = if (animate) {
        val inf = rememberInfiniteTransition(label = "character_phase")
        val v by inf.animateFloat(
            initialValue = 0f,
            targetValue = 15.2f, // ~4 blink cycles smoothly looping
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 15200, easing = androidx.compose.animation.core.LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "phase"
        )
        v
    } else 0f

    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawStylizedCharacter(
                config = config,
                centerX = this.size.width / 2f,
                feetY = this.size.height * 0.92f,
                heightPx = this.size.height * 0.86f,
                animState = if (animate) animState else CharacterAnimState.IDLE,
                phase = phase,
                facingRight = facingRight,
                showGroundShadow = true
            )
        }
    }
}

@Composable
fun KhalifaBrandBadge(
    language: AppLanguage,
    compact: Boolean = false,
    showSubtitle: Boolean = true,
    modifier: Modifier = Modifier
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_tgpu_khalifah_logo)
    } else null
    val iconSize = if (compact) 36.dp else 48.dp
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        AsyncImage(
            model = R.drawable.img_tgpu_khalifah_logo,
            contentDescription = stringResource(R.string.cd_app_logo),
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .size(iconSize)
                .clip(RoundedCornerShape(if (compact) 10.dp else 14.dp))
                .background(CreamSurface)
                .border(1.dp, CreamBorder, RoundedCornerShape(if (compact) 10.dp else 14.dp))
                .padding(3.dp)
        )
        androidx.compose.foundation.layout.Column {
            Text(
                text = if (language == AppLanguage.AR) "عالم خليفة" else "Khalifa World",
                style = if (compact) MaterialTheme.typography.titleSmall else MaterialTheme.typography.titleMedium,
                color = EmeraldDeep,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (showSubtitle) {
                Text(
                    text = if (language == AppLanguage.AR) "نبني عالماً أفضل" else "TGPU • Build a Better World.",
                    style = MaterialTheme.typography.labelSmall,
                    color = GoldWarm,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

