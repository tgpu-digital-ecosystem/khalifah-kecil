package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.TextButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppLanguage
import com.example.data.ChildProfile
import com.example.data.GameCatalog
import com.example.data.LocalizedText
import com.example.data.UiStrings
import com.example.ui.components.CharacterAvatarCanvas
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
import com.example.ui.theme.SkyPastel

@Composable
fun PassportScreen(
    language: AppLanguage,
    profile: ChildProfile,
    reducedMotion: Boolean,
    summaryText: String,
    onOpenInventorLab: () -> Unit,
    onSaveQuickNote: (key: String, note: String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var personalNote by remember(profile.id) {
        mutableStateOf(profile.quickNotes["passport_goal"] ?: "")
    }
    var noteSaved by remember { mutableStateOf(false) }
    var showShareGate by remember { mutableStateOf(false) }
    var gateInput by remember { mutableStateOf("") }
    var gateError by remember { mutableStateOf(false) }
    val gateA = remember(showShareGate) { (4..9).random() }
    val gateB = remember(showShareGate) { (3..7).random() }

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
            // Hero Passport Identity Card
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = EmeraldDeep,
                shadowElevation = 5.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        Box(
                            modifier = Modifier
                                .size(68.dp)
                                .clip(CircleShape)
                                .background(CreamSurface),
                            contentAlignment = Alignment.Center
                        ) {
                            CharacterAvatarCanvas(
                                config = profile.character,
                                size = 62.dp,
                                animate = !reducedMotion
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = UiStrings.passportTitle(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = GoldSoft
                            )
                            Text(
                                text = "${profile.name} · ${profile.age}",
                                style = MaterialTheme.typography.headlineSmall,
                                color = CreamSurface
                            )
                            Text(
                                text = UiStrings.passportSubtitle(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = CreamSurface.copy(alpha = 0.85f)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PassportMetric("${profile.missionRecords.size}/${GameCatalog.missions.size}", LocalizedText("Missions", "Misi", "المهام").get(language), Modifier.weight(1f))
                        PassportMetric("${profile.resources.badges.size}", UiStrings.badgesLabel(language), Modifier.weight(1f))
                        PassportMetric("${profile.inventions.size}", LocalizedText("Ideas", "Idea", "أفكار").get(language), Modifier.weight(1f))
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = {
                                gateInput = ""
                                gateError = false
                                showShareGate = true
                            },
                            shape = RoundedCornerShape(999.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = GoldWarm, contentColor = InkDark),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("passport_share_btn")
                        ) {
                            Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(LocalizedText("Share Summary", "Kongsi Ringkasan", "مشاركة الملخص").get(language), fontWeight = FontWeight.Bold)
                        }
                        OutlinedButton(
                            onClick = onOpenInventorLab,
                            shape = RoundedCornerShape(999.dp),
                            border = BorderStroke(1.dp, GoldSoft),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("passport_open_inventor_btn")
                        ) {
                            Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = GoldSoft, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(UiStrings.inventorLab(language), color = CreamSurface)
                        }
                    }
                }
            }

            // Personal Goal Note
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = CreamSurface,
                border = BorderStroke(1.dp, CreamBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = LocalizedText("My Next Kindness or Curiosity Goal", "Matlamat Kebaikan Seterusnya", "هدفي القادم للخير أو الفضول").get(language),
                        style = MaterialTheme.typography.titleSmall,
                        color = InkDark
                    )
                    OutlinedTextField(
                        value = personalNote,
                        onValueChange = {
                            if (it.length <= 180) {
                                personalNote = it
                                noteSaved = false
                            }
                        },
                        placeholder = { Text(LocalizedText("e.g. Water the mint plant every morning", "cth: Siram pokok pudina setiap pagi", "مثال: سقي النعناع كل صباح").get(language)) },
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = EmeraldPrimary,
                            unfocusedBorderColor = CreamBorder
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("passport_goal_input")
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Button(
                            onClick = {
                                onSaveQuickNote("passport_goal", personalNote)
                                noteSaved = true
                            },
                            shape = RoundedCornerShape(999.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("passport_save_note_btn")
                        ) {
                            Text(LocalizedText("Save Note", "Simpan Nota", "حفظ الملاحظة").get(language))
                        }
                        if (noteSaved) {
                            Text(
                                text = LocalizedText("Saved locally ✓", "Disimpan ✓", "تم الحفظ ✓").get(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = EmeraldPrimary
                            )
                        }
                    }
                }
            }

            // Earned Badges
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = CreamSurface,
                border = BorderStroke(1.dp, CreamBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = LocalizedText("Collected Badges", "Lencana Dikumpul", "الشارات المكتسبة").get(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = InkDark
                    )
                    if (profile.resources.badges.isEmpty()) {
                        Text(
                            text = LocalizedText(
                                "Complete any mission or Arabic chest to earn your first badge!",
                                "Lengkapkan mana-mana misi atau peti Arab untuk lencana pertama kamu!",
                                "أكمل أي مهمة أو صندوق عربي لتحصل على أول شارة!"
                            ).get(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted
                        )
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            profile.resources.badges.chunked(2).forEach { pair ->
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    pair.forEach { badgeId ->
                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .clip(RoundedCornerShape(14.dp))
                                                .background(GoldSoft)
                                                .padding(horizontal = 12.dp, vertical = 8.dp)
                                        ) {
                                            Text(
                                                text = "🏅 ${badgeId.replace('_', ' ')}",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = InkDark
                                            )
                                        }
                                    }
                                    if (pair.size == 1) Spacer(Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }

            // Completed Missions Log
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = CreamSurface,
                border = BorderStroke(1.dp, CreamBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = LocalizedText("Mission Reflections", "Refleksi Misi", "تأملات المهام").get(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = InkDark
                    )
                    if (profile.missionRecords.isEmpty()) {
                        Text(
                            text = LocalizedText(
                                "Your completed world missions and parent observations will appear here privately.",
                                "Misi selesai dan pemerhatian ibu bapa akan dipaparkan secara peribadi di sini.",
                                "ستظهر مهامك المكتملة وملاحظات ولي الأمر هنا بشكل خاص."
                            ).get(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted
                        )
                    } else {
                        profile.missionRecords.values.forEach { rec ->
                            val mission = GameCatalog.missions.firstOrNull { it.id == rec.missionId }
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = CreamCardAlt,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text(mission?.emoji ?: "✨", fontSize = 18.sp)
                                        Text(
                                            text = mission?.title?.get(language) ?: rec.missionId,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = InkDark,
                                            modifier = Modifier.weight(1f)
                                        )
                                        if (rec.adultObserved) {
                                            Icon(Icons.Rounded.Verified, contentDescription = "Observed", tint = EmeraldPrimary, modifier = Modifier.size(18.dp))
                                        }
                                    }
                                    Text(
                                        text = rec.reflection,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = InkMuted
                                    )
                                    if (rec.adultNote.isNotBlank()) {
                                        Text(
                                            text = "${LocalizedText("Parent note", "Nota penjaga", "ملاحظة الأهل").get(language)}: ${rec.adultNote}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = EmeraldDeep
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Mini-game counts summary
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = SkyPastel.copy(alpha = 0.65f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Text("🌿 ${profile.stats.gardenCleans}", style = MaterialTheme.typography.titleSmall, color = InkDark)
                    Text("🐈 ${profile.stats.gardenPetsCared}", style = MaterialTheme.typography.titleSmall, color = InkDark)
                    Text("⚖️ ${profile.stats.souqHonestReturns}", style = MaterialTheme.typography.titleSmall, color = InkDark)
                    Text("📖 ${profile.stats.arabicWordsFound}", style = MaterialTheme.typography.titleSmall, color = InkDark)
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }

    if (showShareGate) {
        val correct = gateA * gateB
        AlertDialog(
            onDismissRequest = { showShareGate = false },
            containerColor = CreamSurface,
            icon = { Icon(Icons.Rounded.Lock, contentDescription = null, tint = GoldWarm) },
            title = { Text(UiStrings.parentGateTitle(language), color = EmeraldDeep) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        LocalizedText(
                            "A parent or guardian must confirm before sharing this summary outside the app: $gateA × $gateB = ?",
                            "Ibu bapa atau penjaga mesti mengesahkan sebelum berkongsi ringkasan ini: $gateA × $gateB = ?",
                            "يجب أن يؤكد ولي الأمر قبل مشاركة هذا الملخص خارج التطبيق: $gateA × $gateB = ؟"
                        ).get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkDark
                    )
                    OutlinedTextField(
                        value = gateInput,
                        onValueChange = {
                            if (it.length <= 4 && it.all { ch -> ch.isDigit() }) {
                                gateInput = it
                                gateError = false
                            }
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        placeholder = { Text("?") },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("passport_share_gate_input")
                    )
                    if (gateError) {
                        Text(
                            text = UiStrings.wrongAnswer(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = com.example.ui.theme.CoralJoy
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (gateInput.trim().toIntOrNull() == correct) {
                            showShareGate = false
                            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, UiStrings.passportTitle(language))
                                putExtra(Intent.EXTRA_TEXT, summaryText)
                            }
                            runCatching {
                                context.startActivity(Intent.createChooser(sendIntent, UiStrings.passportTitle(language)))
                            }
                        } else {
                            gateError = true
                            gateInput = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                    modifier = Modifier.testTag("passport_share_gate_confirm")
                ) {
                    Text(LocalizedText("Authorize & Share", "Sahkan & Kongsi", "تأكيد ومشاركة").get(language), color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showShareGate = false }) {
                    Text(LocalizedText("Cancel", "Batal", "إلغاء").get(language))
                }
            }
        )
    }
}

@Composable
private fun PassportMetric(value: String, label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White.copy(alpha = 0.14f))
            .padding(vertical = 8.dp, horizontal = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value, style = MaterialTheme.typography.titleMedium, color = GoldSoft, fontWeight = FontWeight.Bold)
        Text(label, style = MaterialTheme.typography.labelSmall, color = CreamSurface.copy(alpha = 0.88f))
    }
}
