package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.animation.core.animateFloat
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.R
import com.example.data.AppLanguage
import com.example.data.LocalizedText
import com.example.data.UiStrings
import com.example.ui.components.LanguageSwitcherRow
import com.example.ui.theme.CreamBorder
import com.example.ui.theme.CreamCanvas
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.GoldSoft
import com.example.ui.theme.GoldWarm
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted

@Composable
fun WelcomeScreen(
    language: AppLanguage,
    initialName: String,
    initialAge: Int,
    character: com.example.data.CharacterConfig = com.example.data.CharacterConfig(),
    reducedMotion: Boolean = false,
    onLanguageChange: (AppLanguage) -> Unit,
    onEnterWorld: (name: String, age: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var name by remember { mutableStateOf(initialName) }
    var age by remember { mutableIntStateOf(initialAge.coerceIn(6, 10)) }
    val previewPainter = if (LocalInspectionMode.current) painterResource(R.drawable.img_village_hero) else null

    val infiniteTransition = androidx.compose.animation.core.rememberInfiniteTransition(label = "welcome_portal")
    val shimmerPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 6.283185f,
        animationSpec = androidx.compose.animation.core.infiniteRepeatable(
            animation = androidx.compose.animation.core.tween(9000, easing = androidx.compose.animation.core.LinearEasing),
            repeatMode = androidx.compose.animation.core.RepeatMode.Restart
        ),
        label = "shimmer"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF0E3F31), Color(0xFF1A5E4B), CreamCanvas, Color(0xFFF6EFE0))
                )
            )
    ) {
        // Subtle animated atmospheric starlight & golden dust motes behind the portal
        if (!reducedMotion) {
            androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                for (i in 0..14) {
                    val px = ((w * (0.07f * i + 0.05f) + kotlin.math.sin(shimmerPhase + i) * 18f) % w)
                    val py = h * (0.06f + (i % 5) * 0.08f) + kotlin.math.cos(shimmerPhase * 0.8f + i) * 12f
                    val alpha = (0.28f + 0.35f * kotlin.math.sin(shimmerPhase * 1.4f + i * 0.9f)).coerceIn(0.08f, 0.7f)
                    drawCircle(
                        color = Color(0xFFF3C65F).copy(alpha = alpha),
                        radius = if (i % 3 == 0) 4.2f else 2.6f,
                        center = androidx.compose.ui.geometry.Offset(px, py)
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 620.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = CreamSurface.copy(alpha = 0.94f),
                        border = BorderStroke(1.dp, GoldWarm.copy(alpha = 0.45f)),
                        shadowElevation = 4.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            com.example.ui.components.KhalifaBrandBadge(
                                language = language,
                                compact = true,
                                showSubtitle = true,
                                modifier = Modifier.weight(1f, fill = false).padding(end = 8.dp)
                            )
                            LanguageSwitcherRow(current = language, onSelect = onLanguageChange)
                        }
                    }

                    Spacer(Modifier.height(14.dp))

                    // Cinematic Oasis Portal Card with live waving Explorer Avatar
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(28.dp),
                        shadowElevation = 8.dp,
                        border = BorderStroke(1.8.dp, GoldWarm.copy(alpha = 0.55f)),
                        color = CreamSurface
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(16f / 10f)
                            ) {
                                AsyncImage(
                                    model = R.drawable.img_village_hero,
                                    contentDescription = stringResource(R.string.cd_village_hero),
                                    placeholder = previewPainter,
                                    error = previewPainter,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                                // Warm twilight vignette scrim for crisp foreground legibility
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.verticalGradient(
                                                listOf(Color.Transparent, Color(0x220F4C3A), Color(0xCC0B3629))
                                            )
                                        )
                                )
                                // Version 4.0 Edition Pill
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopStart)
                                        .padding(12.dp)
                                        .clip(RoundedCornerShape(999.dp))
                                        .background(EmeraldDeep.copy(alpha = 0.90f))
                                        .border(1.dp, GoldWarm.copy(alpha = 0.7f), RoundedCornerShape(999.dp))
                                        .padding(horizontal = 12.dp, vertical = 5.dp)
                                ) {
                                    Text(
                                        text = LocalizedText("KHALIFA WORLD 4.0 · Ages 6–10", "KHALIFA WORLD 4.0 · Umur 6–10", "عالم خليفة 4.0 · ٦–١٠ سنوات").get(language),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = GoldSoft,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                // Live Animated Waving Explorer Standing in the Portal
                                Row(
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.Bottom,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        color = CreamSurface.copy(alpha = 0.94f),
                                        border = BorderStroke(2.dp, GoldWarm),
                                        shadowElevation = 6.dp,
                                        modifier = Modifier.size(68.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            com.example.ui.components.CharacterAvatarCanvas(
                                                config = character,
                                                size = 62.dp,
                                                animate = !reducedMotion,
                                                animState = com.example.ui.components.CharacterAnimState.WAVE
                                            )
                                        }
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = UiStrings.tagline(language),
                                            style = MaterialTheme.typography.titleLarge,
                                            color = CreamSurface,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = UiStrings.subTagline(language),
                                            style = MaterialTheme.typography.labelMedium,
                                            color = GoldSoft
                                        )
                                    }
                                }
                            }

                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 18.dp, vertical = 14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = LocalizedText(
                                        "Explore a living sunlit oasis, upgrade Islamic Golden Age landmarks, tend gardens, trade honestly, and unlock Arabic treasures — 100% offline & family-safe.",
                                        "Terokai oasis hidup, naik taraf mercu tanda, jaga kebun, berniaga jujur dan buka khazanah Arab — 100% luar talian & selamat untuk keluarga.",
                                        "استكشف واحة مشرقة، وطوّر المعالم، وازرع الحدائق، وتاجر بصدق، واكتشف كنوز العربية — دون إنترنت وبأمان كامل للأسرة."
                                    ).get(language),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = InkMuted,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(16.dp))

                    // Child profile quick setup card
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        color = CreamSurface,
                        border = BorderStroke(1.dp, CreamBorder),
                        shadowElevation = 2.dp
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = LocalizedText("Explorer nickname (optional)", "Nama panggilan penjelajah (pilihan)", "اسم مستعار للمستكشف (اختياري)").get(language),
                                style = MaterialTheme.typography.titleSmall,
                                color = InkDark
                            )
                            Spacer(Modifier.height(8.dp))
                            OutlinedTextField(
                                value = name,
                                onValueChange = { if (it.length <= 24) name = it },
                                singleLine = true,
                                placeholder = {
                                    Text(LocalizedText("e.g. Star, Falcon, Explorer", "cth: Bintang, Helang, Penjelajah", "مثال: نجم، صقر، مستكشف").get(language))
                                },
                                shape = RoundedCornerShape(16.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = EmeraldPrimary,
                                    unfocusedBorderColor = CreamBorder,
                                    focusedContainerColor = CreamCanvas,
                                    unfocusedContainerColor = CreamCanvas
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("welcome_name_input")
                            )

                            Spacer(Modifier.height(14.dp))
                            Text(
                                text = LocalizedText("Age", "Umur", "العمر").get(language),
                                style = MaterialTheme.typography.titleSmall,
                                color = InkDark
                            )
                            Spacer(Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                (6..10).forEach { candidate ->
                                    val selected = age == candidate
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                            .clip(RoundedCornerShape(14.dp))
                                            .background(if (selected) EmeraldPrimary else CreamCanvas)
                                            .border(
                                                1.5.dp,
                                                if (selected) EmeraldDeep else CreamBorder,
                                                RoundedCornerShape(14.dp)
                                            )
                                            .clickable { age = candidate }
                                            .testTag("welcome_age_$candidate"),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "$candidate",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = if (selected) CreamSurface else InkDark,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                            Spacer(Modifier.height(18.dp))
                            Button(
                                onClick = { onEnterWorld(name, age) },
                                shape = RoundedCornerShape(999.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = EmeraldPrimary,
                                    contentColor = CreamSurface
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp)
                                    .testTag("enter_world_button")
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = UiStrings.enterWorld(language),
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(12.dp))
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = EmeraldSoft,
                        border = BorderStroke(1.dp, EmeraldPrimary.copy(alpha = 0.25f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(EmeraldPrimary)
                            )
                            Text(
                                text = UiStrings.offlineReady(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = EmeraldDeep
                            )
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                }
            }
        }
    }
}
