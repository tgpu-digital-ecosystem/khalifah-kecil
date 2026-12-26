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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppLanguage
import com.example.data.ArabicWordCard
import com.example.data.GameCatalog
import com.example.data.LocalizedText
import com.example.data.UiStrings
import com.example.ui.theme.CoralSoft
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
import com.example.ui.theme.NotoKufiArabicFamily
import com.example.ui.theme.SkyDeep
import com.example.ui.theme.SkyPastel

@Composable
fun ArabicTreasureHuntScreen(
    language: AppLanguage,
    onBack: () -> Unit,
    onWordFound: (wordId: String) -> Unit,
    modifier: Modifier = Modifier
) {
    val words = GameCatalog.arabicWords
    val discoveredIds = remember { mutableStateListOf<String>() }
    var activeIndex by remember { mutableIntStateOf(0) }
    val activeWord = words[activeIndex]
    var feedback by remember(activeIndex) { mutableStateOf<String?>(null) }
    var solvedCurrent by remember(activeIndex) { mutableStateOf(discoveredIds.contains(activeWord.id)) }

    val choices = remember(activeIndex) {
        val distractors = words.filter { it.id != activeWord.id }.take(3).ifEmpty { emptyList() }
        val pool = mutableListOf(activeWord)
        // Deterministic rotation for fair variety without flickering recompositions
        val d1 = words[(activeIndex + 2) % words.size]
        val d2 = words[(activeIndex + 5) % words.size]
        val d3 = words[(activeIndex + 7) % words.size]
        listOf(d1, d2, d3, distractors.first()).forEach { cand ->
            if (pool.size < 4 && pool.none { it.id == cand.id }) pool.add(cand)
        }
        pool.sortedBy { (it.id.hashCode() + activeIndex * 31) }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamCanvas)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 620.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("arabic_back_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = UiStrings.back(language), tint = EmeraldDeep)
                    }
                    Column {
                        Text(
                            text = UiStrings.arabicGameTitle(language),
                            style = MaterialTheme.typography.titleLarge,
                            color = EmeraldDeep
                        )
                        Text(
                            text = LocalizedText(
                                "${discoveredIds.size}/${words.size} chests unlocked",
                                "${discoveredIds.size}/${words.size} peti dibuka",
                                "تم فتح ${discoveredIds.size}/${words.size} صناديق"
                            ).get(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = InkMuted
                        )
                    }
                }
            }

            // Village Treasure Chest selector strip
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = CreamSurface,
                border = BorderStroke(1.dp, CreamBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = LocalizedText("Choose a Village Treasure Spot", "Pilih Lokasi Khazanah Kampung", "اختر مكان الكنز في القرية").get(language),
                        style = MaterialTheme.typography.labelLarge,
                        color = InkMuted
                    )
                    // 2 rows of 5 chests
                    for (rowStart in listOf(0, 5)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            for (i in rowStart until (rowStart + 5).coerceAtMost(words.size)) {
                                val w = words[i]
                                val found = discoveredIds.contains(w.id)
                                val selected = i == activeIndex
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(
                                            when {
                                                selected -> SkyPastel
                                                found -> EmeraldSoft
                                                else -> CreamCardAlt
                                            }
                                        )
                                        .border(
                                            if (selected) 2.dp else 1.dp,
                                            if (selected) SkyDeep else if (found) EmeraldPrimary else CreamBorder,
                                            RoundedCornerShape(14.dp)
                                        )
                                        .clickable { activeIndex = i }
                                        .testTag("arabic_chest_$i"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = if (found) w.emoji else "🧰", fontSize = 20.sp)
                                }
                            }
                        }
                    }
                }
            }

            // Active Arabic Word Card
            Surface(
                shape = RoundedCornerShape(26.dp),
                color = CreamSurface,
                border = BorderStroke(1.5.dp, SkyDeep.copy(alpha = 0.4f)),
                shadowElevation = 3.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Illustrated Brass Treasure Chest glowing when unlocked
                    androidx.compose.foundation.Canvas(modifier = Modifier.size(width = 76.dp, height = 52.dp)) {
                        val w = size.width
                        val h = size.height
                        if (solvedCurrent) {
                            drawCircle(Color(0x55F3C65F), w * 0.48f, androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.42f))
                        }
                        // Chest base
                        drawRoundRect(Color(0xFF8C5528), androidx.compose.ui.geometry.Offset(w * 0.14f, h * 0.44f), androidx.compose.ui.geometry.Size(w * 0.72f, h * 0.48f), androidx.compose.ui.geometry.CornerRadius(8f))
                        // Lid (tilts open when solved)
                        val lidTop = if (solvedCurrent) h * 0.14f else h * 0.28f
                        drawRoundRect(Color(0xFFA86832), androidx.compose.ui.geometry.Offset(w * 0.12f, lidTop), androidx.compose.ui.geometry.Size(w * 0.76f, h * 0.24f), androidx.compose.ui.geometry.CornerRadius(10f))
                        // Golden brass bands & lock clasp
                        drawRect(Color(0xFFF3C65F), androidx.compose.ui.geometry.Offset(w * 0.26f, lidTop), androidx.compose.ui.geometry.Size(6f, h * 0.92f - lidTop))
                        drawRect(Color(0xFFF3C65F), androidx.compose.ui.geometry.Offset(w * 0.68f, lidTop), androidx.compose.ui.geometry.Size(6f, h * 0.92f - lidTop))
                        drawCircle(Color(0xFFFFE38A), 6f, androidx.compose.ui.geometry.Offset(w * 0.50f, h * 0.48f))
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(GoldSoft)
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = activeWord.spotName.get(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = EmeraldDeep
                        )
                    }

                    Text(
                        text = activeWord.arabic,
                        fontFamily = NotoKufiArabicFamily,
                        fontSize = 44.sp,
                        lineHeight = 68.sp,
                        letterSpacing = 0.sp,
                        fontWeight = FontWeight.Bold,
                        color = EmeraldDeep,
                        textAlign = TextAlign.Center
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(SkyPastel)
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = LocalizedText(
                                    "Key letter: ${activeWord.letterHighlight}",
                                    "Huruf utama: ${activeWord.letterHighlight}",
                                    "الحرف المفتاحي: ${activeWord.letterHighlight}"
                                ).get(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = SkyDeep
                            )
                        }
                        Text(
                            text = "“${activeWord.transliteration}”",
                            style = MaterialTheme.typography.titleMedium,
                            color = GoldWarm
                        )
                    }

                    Text(
                        text = activeWord.clue.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkMuted,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // 2x2 Illustrated Meaning Match Grid
            Text(
                text = LocalizedText("Which treasure matches this Arabic word?", "Khazanah manakah yang sepadan?", "أي كنز يطابق هذه الكلمة العربية؟").get(language),
                style = MaterialTheme.typography.titleSmall,
                color = InkDark
            )

            for (row in listOf(0, 2)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    for (col in row until (row + 2).coerceAtMost(choices.size)) {
                        val option = choices[col]
                        ChoiceCard(
                            card = option,
                            language = language,
                            isMatched = solvedCurrent && option.id == activeWord.id,
                            modifier = Modifier
                                .weight(1f)
                                .height(104.dp)
                                .testTag("arabic_choice_${option.id}"),
                            onClick = {
                                if (solvedCurrent) return@ChoiceCard
                                if (option.id == activeWord.id) {
                                    solvedCurrent = true
                                    if (!discoveredIds.contains(activeWord.id)) {
                                        discoveredIds.add(activeWord.id)
                                        onWordFound(activeWord.id)
                                    }
                                    feedback = LocalizedText(
                                        "Treasure unlocked! ${activeWord.arabic} means ${activeWord.meaning.en}. (+9 Coins, +1 Seed)",
                                        "Khazanah dibuka! ${activeWord.arabic} bermaksud ${activeWord.meaning.ms}. (+9 Syiling, +1 Benih)",
                                        "تم فتح الكنز! ${activeWord.arabic} تعني ${activeWord.meaning.ar}. (+9 عملات، +1 بذرة)"
                                    ).get(language)
                                } else {
                                    feedback = LocalizedText(
                                        "Gentle hint: read the clue again and check “${activeWord.transliteration}”.",
                                        "Petunjuk lembut: baca semula bayangan dan sebut “${activeWord.transliteration}”.",
                                        "تلميح لطيف: اقرأ التلميح مجددًا ولاحظ «${activeWord.transliteration}»."
                                    ).get(language)
                                }
                            }
                        )
                    }
                }
            }

            feedback?.let { msg ->
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = if (solvedCurrent) EmeraldSoft else CoralSoft,
                    border = BorderStroke(1.dp, if (solvedCurrent) EmeraldPrimary else GoldWarm),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(msg, style = MaterialTheme.typography.bodyMedium, color = InkDark, textAlign = TextAlign.Center)
                        if (solvedCurrent) {
                            Button(
                                onClick = { activeIndex = (activeIndex + 1) % words.size },
                                shape = RoundedCornerShape(999.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("arabic_next_word_btn")
                            ) {
                                Text(LocalizedText("Next Treasure Chest", "Peti Khazanah Seterusnya", "الصندوق التالي").get(language))
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ChoiceCard(
    card: ArabicWordCard,
    language: AppLanguage,
    isMatched: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        color = if (isMatched) EmeraldSoft else CreamSurface,
        border = BorderStroke(if (isMatched) 2.dp else 1.dp, if (isMatched) EmeraldPrimary else CreamBorder),
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = card.emoji, fontSize = 30.sp)
            Spacer(Modifier.height(4.dp))
            Text(
                text = card.meaning.get(language),
                style = MaterialTheme.typography.titleSmall,
                color = InkDark,
                textAlign = TextAlign.Center,
                maxLines = 2
            )
        }
    }
}
