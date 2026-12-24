package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.CharacterConfig
import com.example.data.LocalizedText
import com.example.data.UiStrings
import com.example.ui.components.CharacterAnimState
import com.example.ui.components.CharacterAvatarCanvas
import com.example.ui.components.GeometricHeaderPattern
import com.example.ui.components.backpackColors
import com.example.ui.components.hairColors
import com.example.ui.components.outfitColors
import com.example.ui.components.skinTones
import com.example.ui.theme.CreamBorder
import com.example.ui.theme.CreamCanvas
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.GoldWarm
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted

@Composable
fun CharacterCreatorScreen(
    language: AppLanguage,
    currentName: String,
    initialConfig: CharacterConfig,
    reducedMotion: Boolean,
    onSave: (CharacterConfig, String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var name by remember { mutableStateOf(currentName) }
    var config by remember { mutableStateOf(initialConfig) }
    var previewAnim by remember { mutableStateOf(CharacterAnimState.IDLE) }
    var facingRight by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamCanvas)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("character_back_button")) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = UiStrings.back(language), tint = InkDark)
                }
                Text(UiStrings.charTitle(language), style = MaterialTheme.typography.headlineSmall, color = InkDark)
            }
            com.example.ui.components.KhalifaBrandBadge(
                language = language,
                compact = true,
                showSubtitle = false
            )
        }

        // Character preview pedestal
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CreamSurface,
            border = BorderStroke(1.5.dp, CreamBorder),
            shadowElevation = 4.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .background(Brush.verticalGradient(listOf(Color(0xFFE3F4EC), Color(0xFFFAF5E8))))
            ) {
                GeometricHeaderPattern(tint = GoldWarm.copy(alpha = 0.14f))
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CharacterAvatarCanvas(
                        config = config,
                        size = 152.dp,
                        animate = !reducedMotion,
                        animState = previewAnim,
                        facingRight = facingRight
                    )
                    Text(
                        text = name.ifBlank { "Aiman" },
                        style = MaterialTheme.typography.titleMedium,
                        color = EmeraldDeep
                    )
                }
            }
        }

        // Live animation preview bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(
                CharacterAnimState.IDLE to LocalizedText("Idle", "Sedia", "وقوف"),
                CharacterAnimState.WALK to LocalizedText("Walk", "Jalan", "مشي"),
                CharacterAnimState.WAVE to LocalizedText("Wave", "Lambai", "تحية"),
                CharacterAnimState.WATER to LocalizedText("Water", "Siram", "سقي"),
                CharacterAnimState.CELEBRATE to LocalizedText("Cheer", "Ceria", "فرح")
            ).forEach { (state, label) ->
                val selected = previewAnim == state
                Surface(
                    modifier = Modifier
                        .height(48.dp)
                        .clickable { previewAnim = state }
                        .testTag("char_anim_${state.name.lowercase()}"),
                    shape = RoundedCornerShape(999.dp),
                    color = if (selected) EmeraldPrimary else CreamSurface,
                    border = BorderStroke(1.dp, if (selected) EmeraldDeep else CreamBorder)
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp)) {
                        Text(
                            text = label.get(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = if (selected) Color.White else InkDark,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Surface(
                modifier = Modifier
                    .height(48.dp)
                    .clickable { facingRight = !facingRight }
                    .testTag("char_flip_facing"),
                shape = RoundedCornerShape(999.dp),
                color = CreamSurface,
                border = BorderStroke(1.dp, CreamBorder)
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp)) {
                    Text("↔️", style = MaterialTheme.typography.labelLarge)
                }
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = CreamSurface,
            border = BorderStroke(1.dp, CreamBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { if (it.length <= 24) name = it },
                    label = { Text(LocalizedText("Explorer Name", "Nama Penjelajah", "اسم المستكشف").get(language)) },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = EmeraldPrimary, unfocusedBorderColor = CreamBorder),
                    modifier = Modifier.fillMaxWidth()
                )

                ColorSwatchRow(
                    title = UiStrings.skinLabel(language),
                    colors = skinTones,
                    selectedIndex = config.skinIndex,
                    onSelect = { config = config.copy(skinIndex = it) }
                )

                OptionChipsRow(
                    title = UiStrings.headwearLabel(language),
                    options = listOf(
                        LocalizedText("None", "Tiada", "بدون").get(language),
                        LocalizedText("Hijab", "Tudung", "حجاب").get(language),
                        LocalizedText("Kufi / Songkok", "Kopiah / Songkok", "كوفية").get(language),
                        LocalizedText("Sun Hat", "Topi", "قبعة").get(language)
                    ),
                    selectedIndex = config.headwearIndex,
                    onSelect = { config = config.copy(headwearIndex = it) }
                )

                if (config.headwearIndex != 1) {
                    ColorSwatchRow(
                        title = UiStrings.hairLabel(language),
                        colors = hairColors,
                        selectedIndex = config.hairIndex,
                        onSelect = { config = config.copy(hairIndex = it) }
                    )
                }

                OptionChipsRow(
                    title = UiStrings.outfitLabel(language),
                    options = listOf(
                        LocalizedText("Tunic", "Tunik", "ثوب").get(language),
                        LocalizedText("Modest Robe", "Jubah", "رداء").get(language),
                        LocalizedText("Explorer Vest", "Jaket", "سترة").get(language),
                        LocalizedText("Traditional", "Tradisional", "تقليدي").get(language)
                    ),
                    selectedIndex = config.outfitStyleIndex,
                    onSelect = { config = config.copy(outfitStyleIndex = it) }
                )

                ColorSwatchRow(
                    title = UiStrings.outfitColorLabel(language),
                    colors = outfitColors,
                    selectedIndex = config.outfitColorIndex,
                    onSelect = { config = config.copy(outfitColorIndex = it) }
                )

                OptionChipsRow(
                    title = UiStrings.expressionLabel(language),
                    options = listOf("😊", "😮", "😄", "🙂"),
                    selectedIndex = config.expressionIndex,
                    onSelect = { config = config.copy(expressionIndex = it) }
                )

                ColorSwatchRow(
                    title = UiStrings.backpackLabel(language),
                    colors = backpackColors,
                    selectedIndex = config.backpackIndex,
                    onSelect = { config = config.copy(backpackIndex = it) }
                )

                OptionChipsRow(
                    title = UiStrings.accessoryLabel(language),
                    options = listOf(
                        LocalizedText("None", "Tiada", "بدون").get(language),
                        LocalizedText("Scarf", "Skarf", "وشاح").get(language),
                        LocalizedText("Flower", "Bunga", "زهرة").get(language),
                        LocalizedText("Glasses", "Cermin", "نظارة").get(language)
                    ),
                    selectedIndex = config.accessoryIndex,
                    onSelect = { config = config.copy(accessoryIndex = it) }
                )
            }
        }

        Button(
            onClick = { onSave(config, name) },
            shape = RoundedCornerShape(999.dp),
            colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
            modifier = Modifier.fillMaxWidth().height(54.dp).testTag("save_character_button")
        ) {
            Icon(Icons.Rounded.Check, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(UiStrings.charSave(language), style = MaterialTheme.typography.titleMedium)
        }

        Text(
            text = LocalizedText(
                "No photos, selfies, or biometric data are ever requested or collected.",
                "Tiada foto, swafoto atau data biometrik diperlukan.",
                "لا تُطلب أو تُجمع أي صور شخصية أو بيانات حيوية."
            ).get(language),
            style = MaterialTheme.typography.bodySmall,
            color = InkMuted
        )
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun ColorSwatchRow(
    title: String,
    colors: List<Color>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, style = MaterialTheme.typography.titleSmall, color = InkDark)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            colors.forEachIndexed { idx, color ->
                val selected = idx == selectedIndex.mod(colors.size)
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(color)
                        .border(if (selected) 3.dp else 1.dp, if (selected) EmeraldDeep else CreamBorder, CircleShape)
                        .clickable { onSelect(idx) },
                    contentAlignment = Alignment.Center
                ) {
                    if (selected) Icon(Icons.Rounded.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
private fun OptionChipsRow(
    title: String,
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, style = MaterialTheme.typography.titleSmall, color = InkDark)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            options.forEachIndexed { idx, label ->
                val selected = idx == selectedIndex.mod(options.size)
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .clickable { onSelect(idx) },
                    shape = RoundedCornerShape(14.dp),
                    color = if (selected) EmeraldSoft else CreamCanvas,
                    border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) EmeraldPrimary else CreamBorder)
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 4.dp)) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            color = if (selected) EmeraldDeep else InkDark,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}
