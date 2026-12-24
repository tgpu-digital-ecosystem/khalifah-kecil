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
    onLanguageChange: (AppLanguage) -> Unit,
    onEnterWorld: (name: String, age: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var name by remember { mutableStateOf(initialName) }
    var age by remember { mutableIntStateOf(initialAge.coerceIn(6, 10)) }
    val previewPainter = if (LocalInspectionMode.current) painterResource(R.drawable.img_village_hero) else null
    val logoPreviewPainter = if (LocalInspectionMode.current) painterResource(R.drawable.img_tgpu_khalifah_logo) else null

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFE7F5EE), CreamCanvas, Color(0xFFF6EFE0))
                )
            )
    ) {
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
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            AsyncImage(
                                model = R.drawable.img_tgpu_khalifah_logo,
                                contentDescription = stringResource(R.string.cd_app_logo),
                                placeholder = logoPreviewPainter,
                                error = logoPreviewPainter,
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(CreamSurface)
                                    .border(1.dp, CreamBorder, RoundedCornerShape(12.dp))
                                    .padding(3.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = "TGPU",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = EmeraldPrimary
                                )
                                Text(
                                    text = "Khalifa World 3.0",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = InkDark
                                )
                            }
                        }
                        LanguageSwitcherRow(current = language, onSelect = onLanguageChange)
                    }

                    Spacer(Modifier.height(16.dp))

                    // Hero Illustration Card
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(28.dp),
                        shadowElevation = 6.dp,
                        border = BorderStroke(1.5.dp, CreamBorder),
                        color = CreamSurface
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(16f / 9.5f)
                            ) {
                                AsyncImage(
                                    model = R.drawable.img_village_hero,
                                    contentDescription = stringResource(R.string.cd_village_hero),
                                    placeholder = previewPainter,
                                    error = previewPainter,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .padding(12.dp)
                                        .clip(RoundedCornerShape(999.dp))
                                        .background(EmeraldDeep.copy(alpha = 0.88f))
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = LocalizedText("Ages 6–10 · Creative World", "Umur 6–10 · Dunia Kreatif", "٦–١٠ سنوات · عالم إبداعي").get(language),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = GoldSoft
                                    )
                                }
                            }

                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = UiStrings.tagline(language),
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = EmeraldDeep,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    text = UiStrings.subTagline(language),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = GoldWarm,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(Modifier.height(10.dp))
                                Text(
                                    text = LocalizedText(
                                        "Build your cozy village, grow gardens, run an honest shop, and discover Arabic & science offline.",
                                        "Bina kampung selesa, tanam kebun, urus kedai jujur dan teroka Arab serta sains luar talian.",
                                        "ابنِ قريتك الدافئة، وازرع الحدائق، وأدر متجرًا صادقًا، واستكشف العربية والعلوم دون إنترنت."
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
                                text = LocalizedText("Explorer Nickname", "Nama Panggilan Penjelajah", "اسم المستكشف").get(language),
                                style = MaterialTheme.typography.titleSmall,
                                color = InkDark
                            )
                            Spacer(Modifier.height(8.dp))
                            OutlinedTextField(
                                value = name,
                                onValueChange = { if (it.length <= 24) name = it },
                                singleLine = true,
                                placeholder = {
                                    Text(LocalizedText("e.g. Aiman, Hana, Yusuf", "cth: Aiman, Hana, Yusuf", "مثال: عمر، هناء، يوسف").get(language))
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
