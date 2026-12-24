package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppLanguage
import com.example.data.BuildingType
import com.example.data.ChildProfile
import com.example.data.CropType
import com.example.data.GameCatalog
import com.example.data.LocalizedText
import com.example.data.PlacedBuilding
import com.example.data.UiStrings
import com.example.ui.components.CharacterAvatarCanvas
import com.example.ui.components.ResourceHudBar
import com.example.ui.theme.CoralJoy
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
import com.example.ui.theme.SkyPastel
import com.example.ui.theme.TurquoiseAccent
import com.example.ui.theme.TurquoiseSoft

private val buildingTints = listOf(
    Color(0xFF156E55), // Emerald
    Color(0xFF219690), // Turquoise
    Color(0xFFD79B2A), // Warm Gold
    Color(0xFFD85B45), // Coral
    Color(0xFF6F539A)  // Soft Lavender
)

@Composable
fun VillageScreen(
    language: AppLanguage,
    profile: ChildProfile,
    reducedMotion: Boolean,
    onOpenCharacter: () -> Unit,
    onOpenInventor: () -> Unit,
    onPlaceBuilding: (gridX: Int, gridY: Int, type: BuildingType) -> Boolean,
    onRecolorBuilding: (buildingId: String) -> Unit,
    onRemoveBuilding: (buildingId: String) -> Unit,
    onCycleTheme: () -> Unit,
    onPlantPlot: (index: Int, crop: CropType) -> Unit,
    onWaterPlot: (index: Int) -> Unit,
    onHarvestPlot: (index: Int) -> Unit,
    onCareAnimal: (animalId: String) -> Unit,
    onOpenMiniGames: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedType by remember { mutableStateOf(BuildingType.FLOWER_PATCH) }
    var selectedTile by remember { mutableStateOf(Pair(2, 1)) }
    var selectedCrop by remember { mutableStateOf(CropType.TOMATO) }

    val existingOnTile = profile.buildings.firstOrNull { it.gridX == selectedTile.first && it.gridY == selectedTile.second }

    val skyTop = when (profile.worldThemeTint) {
        1 -> Color(0xFFFFE7C2) // Golden sunset
        2 -> Color(0xFFD2ECF7) // Morning breeze
        else -> Color(0xFFDCF3E8) // Sunlit meadow
    }
    val meadowColor = when (profile.worldThemeTint) {
        1 -> Color(0xFF9AC068)
        2 -> Color(0xFF83C58F)
        else -> Color(0xFF8EC56B)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamCanvas)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        ResourceHudBar(
            childName = profile.name,
            character = profile.character,
            resources = profile.resources,
            reducedMotion = reducedMotion,
            onOpenCharacter = onOpenCharacter
        )

        // Interactive 2.5D Isometric Village Canvas Card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CreamSurface,
            border = BorderStroke(1.5.dp, CreamBorder),
            shadowElevation = 4.dp
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(296.dp)
                        .background(
                            Brush.verticalGradient(
                                listOf(skyTop, Color(0xFFF6F2E5), Color(0xFFE0F0D5))
                            )
                        )
                        .pointerInput(profile.buildings, selectedType) {
                            detectTapGestures { offset ->
                                val w = size.width.toFloat()
                                val h = size.height.toFloat()
                                val originX = w / 2f
                                val originY = h * 0.25f
                                val tileW = (w * 0.20f).coerceAtMost(132f)
                                val tileH = tileW * 0.50f
                                val dx = offset.x - originX
                                val dy = offset.y - originY
                                val gx = ((dx / (tileW / 2f) + dy / (tileH / 2f)) / 2f).toInt()
                                val gy = ((dy / (tileH / 2f) - dx / (tileW / 2f)) / 2f).toInt()
                                if (gx in 0..3 && gy in 0..3) {
                                    selectedTile = Pair(gx, gy)
                                    val occupied = profile.buildings.any { it.gridX == gx && it.gridY == gy }
                                    if (!occupied) {
                                        onPlaceBuilding(gx, gy, selectedType)
                                    }
                                }
                            }
                        }
                        .testTag("isometric_village_canvas")
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val w = size.width
                        val h = size.height
                        val originX = w / 2f
                        val originY = h * 0.25f
                        val tileW = (w * 0.20f).coerceAtMost(132f)
                        val tileH = tileW * 0.50f

                        // Soft clouds
                        drawCircle(Color.White.copy(alpha = 0.72f), 28f, Offset(w * 0.16f, h * 0.16f))
                        drawCircle(Color.White.copy(alpha = 0.72f), 20f, Offset(w * 0.22f, h * 0.18f))
                        drawCircle(Color.White.copy(alpha = 0.65f), 24f, Offset(w * 0.82f, h * 0.14f))
                        // Soft Sun
                        drawCircle(Color(0xFFF6D072).copy(alpha = 0.85f), 26f, Offset(w * 0.86f, h * 0.18f))

                        // Base island plinth
                        val islandDepth = 26f
                        val top = Offset(originX, originY - 12f)
                        val right = Offset(originX + tileW * 2.12f, originY + tileH * 2.0f)
                        val bottom = Offset(originX, originY + tileH * 4.12f)
                        val left = Offset(originX - tileW * 2.12f, originY + tileH * 2.0f)

                        val sideLeft = Path().apply {
                            moveTo(left.x, left.y)
                            lineTo(bottom.x, bottom.y)
                            lineTo(bottom.x, bottom.y + islandDepth)
                            lineTo(left.x, left.y + islandDepth)
                            close()
                        }
                        drawPath(sideLeft, Color(0xFFB58C5E))

                        val sideRight = Path().apply {
                            moveTo(right.x, right.y)
                            lineTo(bottom.x, bottom.y)
                            lineTo(bottom.x, bottom.y + islandDepth)
                            lineTo(right.x, right.y + islandDepth)
                            close()
                        }
                        drawPath(sideRight, Color(0xFF936E46))

                        // Gentle winding stream accent
                        drawPath(
                            Path().apply {
                                moveTo(originX - tileW * 0.9f, originY + tileH * 0.45f)
                                quadraticTo(originX + tileW * 0.2f, originY + tileH * 1.6f, originX + tileW * 1.2f, originY + tileH * 3.1f)
                            },
                            color = Color(0xFF6BC7D6).copy(alpha = 0.45f),
                            style = Stroke(width = 16f)
                        )

                        // Draw 4x4 diamond tiles in painter's order (back to front)
                        for (gx in 0..3) {
                            for (gy in 0..3) {
                                val cx = originX + (gx - gy) * (tileW / 2f)
                                val cy = originY + (gx + gy) * (tileH / 2f)
                                val isSelected = selectedTile.first == gx && selectedTile.second == gy
                                val altGrass = (gx + gy) % 2 == 0
                                val fill = if (altGrass) meadowColor else meadowColor.copy(red = (meadowColor.red - 0.05f).coerceAtLeast(0f))
                                drawIsoDiamond(cx, cy, tileW, tileH, fill, isSelected)

                                // Draw placed building if present
                                val building = profile.buildings.firstOrNull { it.gridX == gx && it.gridY == gy }
                                if (building != null) {
                                    drawIsoBuilding(cx, cy + tileH / 2f, tileW, tileH, building)
                                }
                            }
                        }

                        // Small subtle shadow/border ring under island
                        drawLine(Color.Transparent, top, top)
                    }

                    // Character standing gracefully near the front courtyard
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(start = 16.dp, bottom = 12.dp)
                            .clickable(onClick = onOpenCharacter)
                    ) {
                        CharacterAvatarCanvas(
                            config = profile.character,
                            size = 64.dp,
                            animate = !reducedMotion
                        )
                    }

                    // Day/Mood lighting button
                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(10.dp)
                            .size(48.dp)
                            .clickable(onClick = onCycleTheme)
                            .testTag("village_theme_toggle"),
                        shape = CircleShape,
                        color = CreamSurface.copy(alpha = 0.9f),
                        border = BorderStroke(1.dp, CreamBorder)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.WbSunny, contentDescription = "Sky light", tint = GoldWarm, modifier = Modifier.size(22.dp))
                        }
                    }

                    // Title badge
                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(10.dp),
                        shape = RoundedCornerShape(999.dp),
                        color = EmeraldDeep.copy(alpha = 0.88f)
                    ) {
                        Text(
                            text = "🏡 ${GameCatalog.regionNames[com.example.data.WorldRegion.MY_VILLAGE]?.get(language)}",
                            style = MaterialTheme.typography.labelMedium,
                            color = GoldSoft,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }

                // Selected tile action bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CreamCardAlt)
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    if (existingOnTile != null) {
                        val bName = GameCatalog.buildingNames[existingOnTile.type]?.get(language) ?: ""
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${existingOnTile.type.emoji} $bName",
                                style = MaterialTheme.typography.titleSmall,
                                color = InkDark
                            )
                            Text(
                                text = "${UiStrings.selectedTile(language)} (${selectedTile.first + 1}, ${selectedTile.second + 1})",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkMuted
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Surface(
                                modifier = Modifier
                                    .height(48.dp)
                                    .clickable { onRecolorBuilding(existingOnTile.id) }
                                    .testTag("tile_recolor_button"),
                                shape = RoundedCornerShape(14.dp),
                                color = EmeraldSoft,
                                border = BorderStroke(1.dp, EmeraldPrimary.copy(alpha = 0.3f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(Icons.Rounded.Palette, contentDescription = null, tint = EmeraldDeep, modifier = Modifier.size(18.dp))
                                    Text(UiStrings.changeTint(language), style = MaterialTheme.typography.labelSmall, color = EmeraldDeep)
                                }
                            }
                            if (existingOnTile.type != BuildingType.HOME) {
                                Surface(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clickable { onRemoveBuilding(existingOnTile.id) }
                                        .testTag("tile_remove_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    color = Color(0xFFFCEBE7),
                                    border = BorderStroke(1.dp, CoralJoy.copy(alpha = 0.3f))
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(Icons.Rounded.DeleteOutline, contentDescription = UiStrings.removeTile(language), tint = CoralJoy, modifier = Modifier.size(20.dp))
                                    }
                                }
                            }
                        }
                    } else {
                        Text(
                            text = UiStrings.tapPlotHint(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(Modifier.width(8.dp))
                        Button(
                            onClick = { onPlaceBuilding(selectedTile.first, selectedTile.second, selectedType) },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                            modifier = Modifier.height(48.dp).testTag("place_building_button")
                        ) {
                            Text("${selectedType.emoji} ${UiStrings.placeHere(language)}", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }

        // Quick action shortcuts
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            QuickActionPill("🎨", UiStrings.customizeHero(language), EmeraldSoft, EmeraldDeep, Modifier.weight(1f), onOpenCharacter, "open_character_pill")
            QuickActionPill("🛠️", UiStrings.inventorLab(language), GoldSoft, InkDark, Modifier.weight(1f), onOpenInventor, "open_inventor_pill")
            QuickActionPill("🎮", UiStrings.navGames(language), TurquoiseSoft, EmeraldDeep, Modifier.weight(1f), onOpenMiniGames, "open_games_pill")
        }

        // Build & Decorate Palette
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = UiStrings.buildPaletteTitle(language),
                style = MaterialTheme.typography.titleMedium,
                color = InkDark
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(BuildingType.entries.filter { it != BuildingType.HOME }) { type ->
                    val active = selectedType == type
                    Surface(
                        modifier = Modifier
                            .width(126.dp)
                            .clickable { selectedType = type }
                            .testTag("build_item_${type.id}"),
                        shape = RoundedCornerShape(20.dp),
                        color = if (active) EmeraldSoft else CreamSurface,
                        border = BorderStroke(if (active) 2.dp else 1.dp, if (active) EmeraldPrimary else CreamBorder)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = type.emoji, fontSize = 28.sp)
                            Text(
                                text = GameCatalog.buildingNames[type]?.get(language) ?: type.id,
                                style = MaterialTheme.typography.labelSmall,
                                color = InkDark,
                                textAlign = TextAlign.Center,
                                maxLines = 1
                            )
                            Text(
                                text = "🪙${type.coinCost} · 🪵${type.woodCost}",
                                style = MaterialTheme.typography.labelSmall,
                                color = InkMuted
                            )
                        }
                    }
                }
            }
        }

        // Interactive Garden Farming Plots
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = CreamSurface,
            border = BorderStroke(1.dp, CreamBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🌾 ${UiStrings.farmTitle(language)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = InkDark
                    )
                    Text(
                        text = "🌱 ${profile.resources.seeds}",
                        style = MaterialTheme.typography.labelMedium,
                        color = EmeraldPrimary
                    )
                }

                // Crop selector chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CropType.entries.forEach { crop ->
                        val active = selectedCrop == crop
                        Surface(
                            modifier = Modifier
                                .height(48.dp)
                                .clickable { selectedCrop = crop },
                            shape = RoundedCornerShape(999.dp),
                            color = if (active) SageSoft else CreamCanvas,
                            border = BorderStroke(1.5.dp, if (active) SageLeaf else CreamBorder)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(crop.emoji, fontSize = 16.sp)
                                Text(
                                    text = GameCatalog.cropNames[crop]?.get(language) ?: crop.id,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = InkDark
                                )
                            }
                        }
                    }
                }

                // 4 interactive farm beds
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    profile.plots.forEach { plot ->
                        val plotBg = when {
                            plot.stage >= 3 -> GoldSoft
                            plot.cropType != null -> SageSoft
                            else -> Color(0xFFF0E6D2)
                        }
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .height(104.dp)
                                .clickable {
                                    when {
                                        plot.cropType == null -> onPlantPlot(plot.index, selectedCrop)
                                        plot.stage < 3 -> onWaterPlot(plot.index)
                                        else -> onHarvestPlot(plot.index)
                                    }
                                }
                                .testTag("farm_plot_${plot.index}"),
                            shape = RoundedCornerShape(18.dp),
                            color = plotBg,
                            border = BorderStroke(1.5.dp, if (plot.stage >= 3) GoldWarm else CreamBorder)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                val visual = when {
                                    plot.cropType == null -> "🟫"
                                    plot.stage == 1 -> "🌱"
                                    plot.stage == 2 -> "🌿"
                                    else -> plot.cropType.emoji
                                }
                                val action = when {
                                    plot.cropType == null -> UiStrings.plantSeed(language)
                                    plot.stage < 3 -> "💧 ${UiStrings.waterCrop(language)}"
                                    else -> "✨ ${UiStrings.harvestCrop(language)}"
                                }
                                Text(visual, fontSize = 26.sp)
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = action,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = InkDark,
                                    textAlign = TextAlign.Center,
                                    maxLines = 2
                                )
                            }
                        }
                    }
                }
            }
        }

        // Village Animal Friends Care Section
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = CreamSurface,
            border = BorderStroke(1.dp, CreamBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "🐾 ${UiStrings.animalsTitle(language)}",
                    style = MaterialTheme.typography.titleMedium,
                    color = InkDark
                )
                GameCatalog.villageAnimals.forEach { animal ->
                    val cared = profile.caredAnimals.contains(animal.id)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(if (cared) EmeraldSoft else CreamCanvas)
                            .border(1.dp, CreamBorder, RoundedCornerShape(18.dp))
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(CreamSurface),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(animal.emoji, fontSize = 24.sp)
                            }
                            Column {
                                Text(animal.name.get(language), style = MaterialTheme.typography.titleSmall, color = InkDark)
                                Text(
                                    text = if (cared) UiStrings.caredFor(language)
                                    else LocalizedText("Would love a bowl of fresh water", "Perlukan semangkuk air bersih", "يحتاج إلى وعاء ماء نقي").get(language),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkMuted
                                )
                            }
                        }
                        if (cared) {
                            Text("💚", fontSize = 20.sp, modifier = Modifier.padding(horizontal = 8.dp))
                        } else {
                            OutlinedButton(
                                onClick = { onCareAnimal(animal.id) },
                                shape = RoundedCornerShape(999.dp),
                                border = BorderStroke(1.dp, TurquoiseAccent),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                modifier = Modifier.height(48.dp).testTag("care_animal_${animal.id}")
                            ) {
                                Text("💧 ${UiStrings.giveWater(language)}", style = MaterialTheme.typography.labelSmall, color = TurquoiseAccent)
                            }
                        }
                    }
                }
            }
        }

        // Gentle non-monetary disclaimer
        Text(
            text = UiStrings.fictionalNotice(language),
            style = MaterialTheme.typography.bodySmall,
            color = InkMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp)
        )
    }
}

@Composable
private fun QuickActionPill(
    emoji: String,
    label: String,
    bg: Color,
    fg: Color,
    modifier: Modifier,
    onClick: () -> Unit,
    tag: String
) {
    Surface(
        modifier = modifier
            .height(52.dp)
            .clickable(onClick = onClick)
            .testTag(tag),
        shape = RoundedCornerShape(18.dp),
        color = bg,
        border = BorderStroke(1.dp, CreamBorder)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(emoji, fontSize = 16.sp)
            Spacer(Modifier.width(6.dp))
            Text(label, style = MaterialTheme.typography.labelSmall, color = fg, maxLines = 1)
        }
    }
}

private fun DrawScope.drawIsoDiamond(
    cx: Float,
    cy: Float,
    tileW: Float,
    tileH: Float,
    fill: Color,
    selected: Boolean
) {
    val path = Path().apply {
        moveTo(cx, cy)
        lineTo(cx + tileW / 2f, cy + tileH / 2f)
        lineTo(cx, cy + tileH)
        lineTo(cx - tileW / 2f, cy + tileH / 2f)
        close()
    }
    drawPath(path, fill)
    drawPath(
        path,
        color = if (selected) Color(0xFFF3C65F) else Color(0x44FFFFFF),
        style = Stroke(width = if (selected) 4f else 1.5f)
    )
}

private fun DrawScope.drawIsoBuilding(
    cx: Float,
    cy: Float,
    tileW: Float,
    tileH: Float,
    building: PlacedBuilding
) {
    val accent = buildingTints[building.tintIndex.mod(buildingTints.size)]
    val wallLeft = Color(0xFFFAF3E3)
    val wallRight = Color(0xFFE9DEC7)

    when (building.type) {
        BuildingType.HOME, BuildingType.LIBRARY_NOOK, BuildingType.WORKSHOP, BuildingType.PAVILION -> {
            val bw = tileW * 0.46f
            val bh = if (building.type == BuildingType.HOME) tileH * 0.95f else tileH * 0.80f
            // Left wall
            drawPath(
                Path().apply {
                    moveTo(cx - bw, cy)
                    lineTo(cx, cy + tileH * 0.25f)
                    lineTo(cx, cy + tileH * 0.25f - bh)
                    lineTo(cx - bw, cy - bh)
                    close()
                },
                wallLeft
            )
            // Right wall
            drawPath(
                Path().apply {
                    moveTo(cx + bw, cy)
                    lineTo(cx, cy + tileH * 0.25f)
                    lineTo(cx, cy + tileH * 0.25f - bh)
                    lineTo(cx + bw, cy - bh)
                    close()
                },
                wallRight
            )
            // Cozy arched door
            drawCircle(Color(0xFF6B4E34), bw * 0.22f, Offset(cx - bw * 0.46f, cy - bh * 0.14f))
            // Dome roof
            drawCircle(accent, bw * 0.72f, Offset(cx, cy - bh * 0.92f))
            drawCircle(Color(0xFFF3C65F), bw * 0.12f, Offset(cx, cy - bh * 1.66f))
        }
        BuildingType.BAKERY_STALL -> {
            val bw = tileW * 0.42f
            val bh = tileH * 0.65f
            drawRect(Color(0xFF9C6D44), Offset(cx - bw * 0.85f, cy - bh * 0.7f), androidx.compose.ui.geometry.Size(bw * 1.7f, bh * 0.7f))
            // Striped awning
            drawPath(
                Path().apply {
                    moveTo(cx - bw * 1.05f, cy - bh * 0.5f)
                    lineTo(cx, cy - bh * 1.25f)
                    lineTo(cx + bw * 1.05f, cy - bh * 0.5f)
                    close()
                },
                accent
            )
            drawCircle(Color(0xFFF3C65F), bw * 0.16f, Offset(cx - bw * 0.28f, cy - bh * 0.3f))
            drawCircle(Color(0xFFD88F3C), bw * 0.14f, Offset(cx + bw * 0.25f, cy - bh * 0.3f))
        }
        BuildingType.FRUIT_TREE -> {
            drawRect(Color(0xFF7D5636), Offset(cx - 5f, cy - tileH * 0.75f), androidx.compose.ui.geometry.Size(10f, tileH * 0.8f))
            drawCircle(accent.copy(green = (accent.green + 0.15f).coerceAtMost(0.85f)), tileW * 0.28f, Offset(cx, cy - tileH * 0.9f))
            drawCircle(Color(0xFF6BA648), tileW * 0.20f, Offset(cx - 14f, cy - tileH * 0.72f))
            drawCircle(Color(0xFF83C55E), tileW * 0.19f, Offset(cx + 14f, cy - tileH * 0.72f))
        }
        BuildingType.FOUNTAIN, BuildingType.WATER_WELL -> {
            drawOval(Color(0xFFE7DFCF), Offset(cx - tileW * 0.30f, cy - tileH * 0.28f), androidx.compose.ui.geometry.Size(tileW * 0.60f, tileH * 0.56f))
            drawOval(Color(0xFF5DC4D4), Offset(cx - tileW * 0.22f, cy - tileH * 0.20f), androidx.compose.ui.geometry.Size(tileW * 0.44f, tileH * 0.40f))
            drawCircle(Color.White.copy(alpha = 0.85f), 5f, Offset(cx, cy - tileH * 0.38f))
            drawCircle(accent, 4f, Offset(cx, cy - tileH * 0.55f))
        }
        BuildingType.GARDEN_BED, BuildingType.FLOWER_PATCH -> {
            drawOval(Color(0xFF9C7248), Offset(cx - tileW * 0.28f, cy - tileH * 0.22f), androidx.compose.ui.geometry.Size(tileW * 0.56f, tileH * 0.44f))
            val dotColor = if (building.type == BuildingType.FLOWER_PATCH) accent else Color(0xFF4CA84A)
            drawCircle(dotColor, 8f, Offset(cx - 10f, cy - 6f))
            drawCircle(if (building.type == BuildingType.FLOWER_PATCH) Color(0xFFF3C65F) else Color(0xFF68BE55), 8f, Offset(cx + 10f, cy - 4f))
            drawCircle(dotColor, 7f, Offset(cx, cy - 14f))
        }
        BuildingType.LANTERN_ARCH -> {
            drawPath(
                Path().apply {
                    moveTo(cx - tileW * 0.28f, cy + 4f)
                    lineTo(cx - tileW * 0.28f, cy - tileH * 0.9f)
                    quadraticTo(cx, cy - tileH * 1.45f, cx + tileW * 0.28f, cy - tileH * 0.9f)
                    lineTo(cx + tileW * 0.28f, cy + 4f)
                },
                color = accent,
                style = Stroke(width = 9f)
            )
            drawCircle(Color(0xFFF3C65F), 8f, Offset(cx, cy - tileH * 0.95f))
        }
        BuildingType.ANIMAL_SHELTER -> {
            drawRoundRect(Color(0xFFE7CEAA), Offset(cx - tileW * 0.25f, cy - tileH * 0.58f), androidx.compose.ui.geometry.Size(tileW * 0.50f, tileH * 0.58f), androidx.compose.ui.geometry.CornerRadius(10f))
            drawPath(
                Path().apply {
                    moveTo(cx - tileW * 0.30f, cy - tileH * 0.52f)
                    lineTo(cx, cy - tileH * 0.92f)
                    lineTo(cx + tileW * 0.30f, cy - tileH * 0.52f)
                    close()
                },
                accent
            )
            drawCircle(Color(0xFF5A402A), 7f, Offset(cx, cy - tileH * 0.20f))
        }
    }
}
