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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.R
import com.example.data.AppLanguage
import com.example.data.AppScreen
import com.example.data.LocalizedText
import com.example.data.MiniGameStats
import com.example.data.UiStrings
import com.example.ui.theme.CreamBorder
import com.example.ui.theme.CreamCanvas
import com.example.ui.theme.CreamCardAlt
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.GoldSoft
import com.example.ui.theme.GoldWarm
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.SageLeaf
import com.example.ui.theme.SageSoft
import com.example.ui.theme.SkyDeep
import com.example.ui.theme.SkyPastel
import com.example.ui.theme.TurquoiseAccent

@Composable
fun MiniGamesScreen(
    language: AppLanguage,
    stats: MiniGameStats,
    onOpenGame: (AppScreen) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamCanvas)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 720.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Column {
                Text(
                    text = LocalizedText("Play & Learn Mini-Games", "Permainan Mini Belajar", "ألعاب مصغّرة تعليمية").get(language),
                    style = MaterialTheme.typography.headlineMedium,
                    color = EmeraldDeep
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = LocalizedText(
                        "Gentle, ad-free games that build kindness, math honesty, and Arabic curiosity.",
                        "Permainan lembut tanpa iklan untuk melatih amanah, matematik jujur dan bahasa Arab.",
                        "ألعاب هادئة بدون إعلانات تنمّي الأمانة والرياضيات الصادقة وحب اللغة العربية."
                    ).get(language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkMuted
                )
            }

            // Progress summary ribbon
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = CreamSurface,
                border = BorderStroke(1.dp, CreamBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    GameStatPill(
                        emoji = "🌿",
                        value = "${stats.gardenCleans}",
                        label = LocalizedText("Gardens", "Taman", "حدائق").get(language),
                        bg = SageSoft
                    )
                    GameStatPill(
                        emoji = "⚖️",
                        value = "${stats.souqFairTrades}",
                        label = LocalizedText("Fair Trades", "Jualan Adil", "صفقات عادلة").get(language),
                        bg = GoldSoft
                    )
                    GameStatPill(
                        emoji = "📖",
                        value = "${stats.arabicWordsFound}",
                        label = LocalizedText("Arabic Words", "Kata Arab", "كلمات عربية").get(language),
                        bg = SkyPastel
                    )
                }
            }

            MiniGameCard(
                title = UiStrings.gardenGameTitle(language),
                description = UiStrings.gardenGameDesc(language),
                tag = LocalizedText("Amanah · Nature Care", "Amanah · Jaga Alam", "الأمانة · رعاية الطبيعة").get(language),
                rewardText = "+12–24 🪙  +4 🪵  +2 🌱",
                bannerRes = R.drawable.img_village_hero,
                bannerDesc = stringResource(R.string.cd_village_hero),
                accentColor = SageLeaf,
                badgeBg = SageSoft,
                playLabel = UiStrings.playNow(language),
                testTag = "open_game_garden",
                onClick = { onOpenGame(AppScreen.GAME_GARDEN) }
            )

            MiniGameCard(
                title = UiStrings.souqGameTitle(language),
                description = UiStrings.souqGameDesc(language),
                tag = LocalizedText("Sidq · Whole-Number Math", "Sidq · Matematik Adil", "الصدق · حساب الباقي").get(language),
                rewardText = "+10–18 🪙  +2 🪵",
                bannerRes = R.drawable.img_souq_banner,
                bannerDesc = stringResource(R.string.cd_souq_banner),
                accentColor = GoldWarm,
                badgeBg = GoldSoft,
                playLabel = UiStrings.playNow(language),
                testTag = "open_game_souq",
                onClick = { onOpenGame(AppScreen.GAME_SOUQ) }
            )

            MiniGameCard(
                title = UiStrings.arabicGameTitle(language),
                description = UiStrings.arabicGameDesc(language),
                tag = LocalizedText("Language · Exploration", "Bahasa · Penerokaan", "اللغة · استكشاف").get(language),
                rewardText = "+9 🪙  +1 🌱  🏅",
                bannerRes = R.drawable.img_knowledge_banner,
                bannerDesc = stringResource(R.string.cd_knowledge_banner),
                accentColor = SkyDeep,
                badgeBg = SkyPastel,
                playLabel = UiStrings.playNow(language),
                testTag = "open_game_arabic",
                onClick = { onOpenGame(AppScreen.GAME_ARABIC) }
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = EmeraldSoft,
                border = BorderStroke(1.dp, EmeraldPrimary.copy(alpha = 0.2f))
            ) {
                Text(
                    text = UiStrings.fictionalNotice(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = EmeraldDeep,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                )
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun GameStatPill(
    emoji: String,
    value: String,
    label: String,
    bg: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(bg)
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(text = "$emoji $value", style = MaterialTheme.typography.titleMedium, color = InkDark)
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = InkMuted)
    }
}

@Composable
private fun MiniGameCard(
    title: String,
    description: String,
    tag: String,
    rewardText: String,
    bannerRes: Int,
    bannerDesc: String,
    accentColor: Color,
    badgeBg: Color,
    playLabel: String,
    testTag: String,
    onClick: () -> Unit
) {
    val previewPainter = if (LocalInspectionMode.current) painterResource(bannerRes) else null

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(24.dp),
        color = CreamSurface,
        border = BorderStroke(1.dp, CreamBorder),
        shadowElevation = 3.dp
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 7.5f)
            ) {
                AsyncImage(
                    model = bannerRes,
                    contentDescription = bannerDesc,
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(badgeBg)
                        .border(1.dp, accentColor.copy(alpha = 0.45f), RoundedCornerShape(999.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = tag,
                        style = MaterialTheme.typography.labelSmall,
                        color = InkDark,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = InkDark
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkMuted
                )
                Spacer(Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(CreamCardAlt)
                            .border(1.dp, CreamBorder, RoundedCornerShape(999.dp))
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = rewardText,
                            style = MaterialTheme.typography.labelSmall,
                            color = EmeraldDeep
                        )
                    }
                    Button(
                        onClick = onClick,
                        shape = RoundedCornerShape(999.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = accentColor,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("${testTag}_btn")
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(text = playLabel, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}
