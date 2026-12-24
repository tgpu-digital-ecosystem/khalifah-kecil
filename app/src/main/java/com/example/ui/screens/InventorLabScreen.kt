package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.InventionEntry
import com.example.data.LocalizedText
import com.example.data.UiStrings
import com.example.ui.theme.CoralJoy
import com.example.ui.theme.CreamBorder
import com.example.ui.theme.CreamCanvas
import com.example.ui.theme.CreamCardAlt
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.GoldWarm
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.SkyDeep

private data class SketchStroke(
    val color: Color,
    val points: List<Offset>
)

@Composable
fun InventorLabScreen(
    language: AppLanguage,
    inventions: List<InventionEntry>,
    onBack: () -> Unit,
    onSaveInvention: (problem: String, ideas: String, improvement: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var problem by remember { mutableStateOf("") }
    var idea1 by remember { mutableStateOf("") }
    var idea2 by remember { mutableStateOf("") }
    var idea3 by remember { mutableStateOf("") }
    var improvement by remember { mutableStateOf("") }
    var savedBanner by remember { mutableStateOf(false) }

    val brushColors = listOf(EmeraldDeep, CoralJoy, SkyDeep, GoldWarm, InkDark)
    var selectedColor by remember { mutableStateOf(EmeraldDeep) }
    val strokes = remember { mutableStateListOf<SketchStroke>() }
    var activePoints by remember { mutableStateOf<List<Offset>>(emptyList()) }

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
                .widthIn(max = 680.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("inventor_back_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = UiStrings.back(language), tint = EmeraldDeep)
                }
                Column {
                    Text(UiStrings.inventorLab(language), style = MaterialTheme.typography.titleLarge, color = EmeraldDeep)
                    Text(
                        text = LocalizedText(
                            "Spot a problem, sketch 3 creative ideas, and improve your design!",
                            "Cari masalah, lakar 3 idea kreatif dan perbaiki rekaan kamu!",
                            "اكتشف مشكلة، وارسم 3 أفكار إبداعية، وطوّر تصميمك!"
                        ).get(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = InkMuted
                    )
                }
            }

            // Sketchpad card
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = CreamSurface,
                border = BorderStroke(1.5.dp, CreamBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = LocalizedText("Prototype Sketchpad", "Papan Lakar Prototaip", "لوحة رسم النموذج").get(language),
                            style = MaterialTheme.typography.titleSmall,
                            color = InkDark,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = {
                                strokes.clear()
                                activePoints = emptyList()
                            },
                            modifier = Modifier.testTag("inventor_clear_sketch_btn")
                        ) {
                            Icon(Icons.Rounded.DeleteOutline, contentDescription = LocalizedText("Clear sketch", "Padam lakaran", "مسح الرسم").get(language), tint = InkMuted)
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        brushColors.forEachIndexed { idx, color ->
                            val active = color == selectedColor
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .clickable { selectedColor = color }
                                    .testTag("inventor_color_$idx"),
                                contentAlignment = Alignment.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .clip(CircleShape)
                                        .background(color)
                                        .border(if (active) 3.dp else 1.dp, if (active) GoldWarm else CreamBorder, CircleShape)
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(190.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color(0xFFFFFDF8))
                            .border(1.dp, CreamBorder, RoundedCornerShape(18.dp))
                            .pointerInput(selectedColor) {
                                detectDragGestures(
                                    onDragStart = { offset -> activePoints = listOf(offset) },
                                    onDrag = { change, _ ->
                                        change.consume()
                                        activePoints = activePoints + change.position
                                    },
                                    onDragEnd = {
                                        if (activePoints.isNotEmpty()) {
                                            strokes.add(SketchStroke(selectedColor, activePoints))
                                        }
                                        activePoints = emptyList()
                                    },
                                    onDragCancel = { activePoints = emptyList() }
                                )
                            }
                            .testTag("inventor_sketchpad")
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            // Subtle notebook dot grid
                            val step = 32f
                            var y = step
                            while (y < size.height) {
                                var x = step
                                while (x < size.width) {
                                    drawCircle(Color(0x220F4C3A), 1.6f, Offset(x, y))
                                    x += step
                                }
                                y += step
                            }

                            val drawStrokePath: (SketchStroke) -> Unit = { stroke ->
                                if (stroke.points.size == 1) {
                                    drawCircle(stroke.color, 5f, stroke.points.first())
                                } else if (stroke.points.size > 1) {
                                    val path = Path().apply {
                                        moveTo(stroke.points.first().x, stroke.points.first().y)
                                        for (i in 1 until stroke.points.size) {
                                            lineTo(stroke.points[i].x, stroke.points[i].y)
                                        }
                                    }
                                    drawPath(
                                        path = path,
                                        color = stroke.color,
                                        style = Stroke(width = 7f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                                    )
                                }
                            }
                            strokes.forEach(drawStrokePath)
                            if (activePoints.isNotEmpty()) {
                                drawStrokePath(SketchStroke(selectedColor, activePoints))
                            }
                        }
                    }
                }
            }

            // Idea Form Card
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = CreamSurface,
                border = BorderStroke(1.dp, CreamBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    LabTextField(
                        value = problem,
                        onValueChange = { problem = it; savedBanner = false },
                        label = LocalizedText("1. What problem did you notice?", "1. Apakah masalah yang kamu lihat?", "1. ما المشكلة التي لاحظتها؟").get(language),
                        tag = "inventor_problem_input"
                    )
                    LabTextField(
                        value = idea1,
                        onValueChange = { idea1 = it },
                        label = LocalizedText("2a. Idea #1", "2a. Idea #1", "2أ. الفكرة الأولى").get(language),
                        tag = "inventor_idea1_input"
                    )
                    LabTextField(
                        value = idea2,
                        onValueChange = { idea2 = it },
                        label = LocalizedText("2b. Idea #2", "2b. Idea #2", "2ب. الفكرة الثانية").get(language),
                        tag = "inventor_idea2_input"
                    )
                    LabTextField(
                        value = idea3,
                        onValueChange = { idea3 = it },
                        label = LocalizedText("2c. Idea #3", "2c. Idea #3", "2ج. الفكرة الثالثة").get(language),
                        tag = "inventor_idea3_input"
                    )
                    LabTextField(
                        value = improvement,
                        onValueChange = { improvement = it },
                        label = LocalizedText("3. How would you make it even better?", "3. Bagaimana untuk menambah baik?", "3. كيف ستحسّن اختراعك؟").get(language),
                        tag = "inventor_improvement_input"
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = {
                                val combinedIdeas = listOf(idea1, idea2, idea3).filter { it.isNotBlank() }.joinToString(" • ")
                                if (problem.isNotBlank()) {
                                    onSaveInvention(problem, combinedIdeas, improvement)
                                    problem = ""
                                    idea1 = ""
                                    idea2 = ""
                                    idea3 = ""
                                    improvement = ""
                                    strokes.clear()
                                    savedBanner = true
                                }
                            },
                            enabled = problem.isNotBlank(),
                            shape = RoundedCornerShape(999.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("inventor_save_btn")
                        ) {
                            Icon(Icons.Rounded.Lightbulb, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text(LocalizedText("Save Invention (+12 🪙)", "Simpan Ciptaan (+12 🪙)", "احفظ الاختراع (+12 🪙)").get(language))
                        }
                    }

                    if (savedBanner) {
                        Surface(shape = RoundedCornerShape(14.dp), color = EmeraldSoft, modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = LocalizedText(
                                    "Saved to your Inventor Journal! Badge unlocked: inventor_spark",
                                    "Disimpan ke Jurnal Pencipta! Lencana dibuka: inventor_spark",
                                    "تم الحفظ في مفكرة المخترع! شارة جديدة: inventor_spark"
                                ).get(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = EmeraldDeep,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }

            if (inventions.isNotEmpty()) {
                Text(
                    text = LocalizedText("My Saved Inventions", "Rekaan Saya", "اختراعاتي المحفوظة").get(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = EmeraldDeep
                )
                inventions.forEach { inv ->
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = CreamCardAlt,
                        border = BorderStroke(1.dp, CreamBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("💡 ${inv.problem}", style = MaterialTheme.typography.titleSmall, color = InkDark, fontWeight = FontWeight.Bold)
                            if (inv.ideas.isNotBlank()) {
                                Text(inv.ideas, style = MaterialTheme.typography.bodySmall, color = InkMuted)
                            }
                            if (inv.improvement.isNotBlank()) {
                                Text(
                                    "${LocalizedText("Next upgrade", "Penambahbaikan", "التطوير القادم").get(language)}: ${inv.improvement}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = EmeraldDeep
                                )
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
private fun LabTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    tag: String
) {
    OutlinedTextField(
        value = value,
        onValueChange = { if (it.length <= 200) onValueChange(it) },
        label = { Text(label) },
        singleLine = false,
        maxLines = 2,
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = EmeraldPrimary,
            unfocusedBorderColor = CreamBorder
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag(tag)
    )
}
