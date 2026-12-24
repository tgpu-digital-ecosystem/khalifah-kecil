package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DirectionsWalk
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppLanguage
import com.example.data.BuildingType
import com.example.data.CharacterConfig
import com.example.data.ChildProfile
import com.example.data.CropType
import com.example.data.GameCatalog
import com.example.data.LocalizedText
import com.example.data.PlacedBuilding
import com.example.data.UiStrings
import com.example.data.WorldRegion
import com.example.ui.components.CharacterAnimState
import com.example.ui.components.ResourceHudBar
import com.example.ui.components.drawStylizedCharacter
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
import com.example.ui.theme.TurquoiseAccent
import com.example.ui.theme.TurquoiseSoft
import kotlin.math.hypot
import kotlin.math.sin

private val buildingTints = listOf(
    Color(0xFF156E55), // Emerald
    Color(0xFF219690), // Turquoise
    Color(0xFFD79B2A), // Warm Gold
    Color(0xFFD85B45), // Coral
    Color(0xFF6F539A)  // Soft Lavender
)

private data class VillageNpc(
    val id: String,
    val name: LocalizedText,
    val role: LocalizedText,
    val gridX: Float,
    val gridY: Float,
    val config: CharacterConfig,
    val defaultAnim: CharacterAnimState,
    val badgeColor: Color,
    val line: LocalizedText
)

private val scriptedNpcs = listOf(
    VillageNpc(
        id = "npc_baker",
        name = LocalizedText("Baker Hakim", "Pak Hakim", "الخبّاز حكيم"),
        role = LocalizedText("Village Baker", "Pembuat Roti", "خبّاز القرية"),
        gridX = 0.48f,
        gridY = 3.22f,
        config = CharacterConfig(
            skinIndex = 2,
            hairIndex = 0,
            expressionIndex = 0,
            outfitColorIndex = 2,
            outfitStyleIndex = 3,
            headwearIndex = 2,
            backpackIndex = 0,
            accessoryIndex = 0
        ),
        defaultAnim = CharacterAnimState.WAVE,
        badgeColor = Color(0xFFD79B2A),
        line = LocalizedText(
            "As-salamu alaykum! Warm bread tastes even better when shared honestly with neighbours.",
            "Assalamualaikum! Roti hangat lebih sedap apabila dikongsi dengan jujur bersama jiran.",
            "السلام عليكم! طعم الخبز الدافئ أجمل عندما نشاركه بصدق مع الجيران."
        )
    ),
    VillageNpc(
        id = "npc_aminah",
        name = LocalizedText("Auntie Aminah", "Mak Cik Aminah", "الخالة أمينة"),
        role = LocalizedText("Garden Keeper", "Penjaga Taman", "حارسة الحديقة"),
        gridX = 3.20f,
        gridY = 2.65f,
        config = CharacterConfig(
            skinIndex = 3,
            hairIndex = 1,
            expressionIndex = 3,
            outfitColorIndex = 1,
            outfitStyleIndex = 1,
            headwearIndex = 1,
            backpackIndex = 0,
            accessoryIndex = 2
        ),
        defaultAnim = CharacterAnimState.WATER,
        badgeColor = Color(0xFF219690),
        line = LocalizedText(
            "Every small drop of water helps our garden bloom. Thank you for caring for creation!",
            "Setiap titisan air membantu taman kita mekar. Terima kasih kerana menjaga alam!",
            "كل قطرة ماء تساعد حديقتنا على الازدهار. شكرًا لاهتمامك بالطبيعة!"
        )
    )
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
    onOpenSpecificGame: (com.example.data.AppScreen) -> Unit = { onOpenMiniGames() },
    modifier: Modifier = Modifier
) {
    var exploreMode by remember { mutableStateOf(true) }
    var selectedType by remember { mutableStateOf(BuildingType.FLOWER_PATCH) }
    var selectedTile by remember { mutableStateOf(Pair(2, 1)) }
    var selectedCrop by remember { mutableStateOf(CropType.TOMATO) }

    // Genuine playable character movement state in continuous isometric grid space (0.15..3.85)
    var playerX by remember { mutableFloatStateOf(1.6f) }
    var playerY by remember { mutableFloatStateOf(2.6f) }
    var targetX by remember { mutableFloatStateOf(1.6f) }
    var targetY by remember { mutableFloatStateOf(2.6f) }
    var facingRight by remember { mutableStateOf(true) }
    var playerAnim by remember { mutableStateOf(CharacterAnimState.IDLE) }
    var emoteTimer by remember { mutableFloatStateOf(0f) }
    var worldPhase by remember { mutableFloatStateOf(0f) }
    var activeNpcDialogue by remember { mutableStateOf<VillageNpc?>(null) }
    var pendingAnimalCareId by remember { mutableStateOf<String?>(null) }
    var pendingNpcWave by remember { mutableStateOf(false) }

    // Lightweight 60fps simulation loop running strictly inside VillageScreen (zero React/engine bloat)
    LaunchedEffect(reducedMotion) {
        var lastNanos = 0L
        while (true) {
            withFrameNanos { nanos ->
                val rawDt = if (lastNanos == 0L) 0.016f else (nanos - lastNanos) / 1_000_000_000f
                lastNanos = nanos
                val dt = rawDt.coerceIn(0f, 0.05f)

                if (!reducedMotion) {
                    worldPhase += dt
                }

                // Walk player smoothly toward tapped point
                val dx = targetX - playerX
                val dy = targetY - playerY
                val dist = hypot(dx, dy)
                if (dist > 0.06f) {
                    val speed = 1.65f // cozy walking speed in tiles/second
                    val step = (speed * dt).coerceAtMost(dist)
                    val nx = dx / dist
                    val ny = dy / dist
                    playerX += nx * step
                    playerY += ny * step
                    // Isometric horizontal screen direction: gx - gy
                    val isoDx = nx - ny
                    if (isoDx > 0.05f) facingRight = true
                    else if (isoDx < -0.05f) facingRight = false
                    playerAnim = CharacterAnimState.WALK
                } else {
                    playerX = targetX
                    playerY = targetY
                    if (pendingAnimalCareId != null) {
                        val animalId = pendingAnimalCareId!!
                        pendingAnimalCareId = null
                        onCareAnimal(animalId)
                        playerAnim = CharacterAnimState.CARE
                        emoteTimer = 2.0f
                    } else if (pendingNpcWave) {
                        pendingNpcWave = false
                        activeNpcDialogue?.let { npc ->
                            facingRight = npc.gridX >= playerX
                        }
                        playerAnim = CharacterAnimState.WAVE
                        emoteTimer = 2.2f
                    } else if (emoteTimer > 0f) {
                        emoteTimer -= dt
                        if (emoteTimer <= 0f) {
                            playerAnim = CharacterAnimState.IDLE
                        }
                    } else if (playerAnim == CharacterAnimState.WALK) {
                        playerAnim = CharacterAnimState.IDLE
                    }
                }
            }
        }
    }

    val existingOnTile = profile.buildings.firstOrNull { it.gridX == selectedTile.first && it.gridY == selectedTile.second }

    // Warm storybook lighting palettes harmonized with img_village_hero / img_souq_banner / img_knowledge_banner
    val (skyTop, skyMid, meadowColor, isEvening) = when (profile.worldThemeTint) {
        1 -> QuadTheme(Color(0xFF284359), Color(0xFFD5A674), Color(0xFF6B995C), true) // Golden lantern evening
        2 -> QuadTheme(Color(0xFFBFE6F2), Color(0xFFF6F2E0), Color(0xFF83C58F), false) // Crisp morning breeze
        else -> QuadTheme(Color(0xFFCDEEE2), Color(0xFFFBF3D9), Color(0xFF8FC46A), false) // Warm sunlit meadow
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamCanvas)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        ResourceHudBar(
            childName = profile.name,
            character = profile.character,
            resources = profile.resources,
            reducedMotion = reducedMotion,
            onOpenCharacter = onOpenCharacter
        )

        // Interactive Living 2.5D Village Canvas Card (dominant centerpiece)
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
                        .height(448.dp)
                        .background(Brush.verticalGradient(listOf(skyTop, skyMid, meadowColor.copy(alpha = 0.25f))))
                        .pointerInput(profile.buildings, selectedType, exploreMode) {
                            detectTapGestures { offset ->
                                val w = size.width.toFloat()
                                val h = size.height.toFloat()
                                val originX = w / 2f
                                val originY = h * 0.27f
                                val tileW = (w * 0.21f).coerceAtMost(140f)
                                val tileH = tileW * 0.50f
                                val dx = offset.x - originX
                                val dy = offset.y - originY
                                val rawGx = (dx / (tileW / 2f) + dy / (tileH / 2f)) / 2f
                                val rawGy = (dy / (tileH / 2f) - dx / (tileW / 2f)) / 2f
                                val gxClamped = rawGx.coerceIn(0.25f, 3.75f)
                                val gyClamped = rawGy.coerceIn(0.25f, 3.75f)
                                val gx = rawGx.toInt()
                                val gy = rawGy.toInt()

                                if (exploreMode) {
                                    // Check if child tapped a scripted NPC
                                    val tappedNpc = scriptedNpcs.firstOrNull { npc ->
                                        hypot(rawGx - npc.gridX, rawGy - npc.gridY) < 0.58f
                                    }
                                    if (tappedNpc != null) {
                                        targetX = (tappedNpc.gridX + 0.45f).coerceIn(0.3f, 3.7f)
                                        targetY = tappedNpc.gridY.coerceIn(0.3f, 3.7f)
                                        activeNpcDialogue = tappedNpc
                                        pendingAnimalCareId = null
                                        pendingNpcWave = true
                                        return@detectTapGestures
                                    }

                                    // Check if child tapped the village kitten strolling near (2.6, 3.2)
                                    val catPos = animalIsoPosition("cat", worldPhase, reducedMotion)
                                    if (hypot(rawGx - catPos.first, rawGy - catPos.second) < 0.55f) {
                                        targetX = (catPos.first - 0.35f).coerceIn(0.3f, 3.7f)
                                        targetY = catPos.second.coerceIn(0.3f, 3.7f)
                                        pendingAnimalCareId = "cat"
                                        pendingNpcWave = false
                                        activeNpcDialogue = null
                                        return@detectTapGestures
                                    }

                                    // Free walkable tap-to-move anywhere on the village island!
                                    targetX = gxClamped
                                    targetY = gyClamped
                                    activeNpcDialogue = null
                                    pendingAnimalCareId = null
                                    pendingNpcWave = false
                                    if (gx in 0..3 && gy in 0..3) {
                                        selectedTile = Pair(gx, gy)
                                    }
                                } else {
                                    if (gx in 0..3 && gy in 0..3) {
                                        selectedTile = Pair(gx, gy)
                                        val occupied = profile.buildings.any { it.gridX == gx && it.gridY == gy }
                                        if (!occupied) {
                                            val placed = onPlaceBuilding(gx, gy, selectedType)
                                            if (placed) {
                                                // Player walks happily near new build & celebrates!
                                                targetX = (gx + 0.3f).coerceIn(0.3f, 3.7f)
                                                targetY = (gy + 0.65f).coerceIn(0.3f, 3.7f)
                                                playerAnim = CharacterAnimState.CELEBRATE
                                                emoteTimer = 1.8f
                                            }
                                        }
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
                        val originY = h * 0.27f
                        val tileW = (w * 0.21f).coerceAtMost(140f)
                        val tileH = tileW * 0.50f
                        val charHeight = (tileW * 0.88f).coerceIn(82f, 114f)

                        // Soft drifting storybook cream clouds
                        val drift = if (reducedMotion) 0f else sin(worldPhase * 0.18f) * 20f
                        drawCloud(Offset(w * 0.17f + drift, h * 0.16f), 26f, if (isEvening) Color(0x66FFE4B8) else Color(0xD8FFF9EC))
                        drawCloud(Offset(w * 0.72f - drift * 0.7f, h * 0.13f), 21f, if (isEvening) Color(0x55FFD29B) else Color(0xCCFFF8E7))

                        // Delicate little soaring birds matching the hero village illustration
                        if (!isEvening) {
                            val birdShift = if (reducedMotion) 0f else sin(worldPhase * 0.8f) * 14f
                            val wingBob = if (reducedMotion) 0f else sin(worldPhase * 6f) * 3f
                            drawBird(Offset(w * 0.34f + birdShift, h * 0.21f), 7f, wingBob, Color(0xFF457A6B))
                            drawBird(Offset(w * 0.42f + birdShift * 0.8f, h * 0.18f), 5.5f, -wingBob * 0.8f, Color(0xFF5A8D7D))
                        }

                        // Warm sun glow or crescent moon
                        if (isEvening) {
                            drawCircle(Color(0x33FFE08A), 40f, Offset(w * 0.86f, h * 0.19f))
                            drawCircle(Color(0xFFFBE6A2), 20f, Offset(w * 0.86f, h * 0.19f))
                            drawCircle(skyTop, 17f, Offset(w * 0.835f, h * 0.17f))
                        } else {
                            drawCircle(Color(0x33F9D882), 48f, Offset(w * 0.86f, h * 0.18f))
                            drawCircle(Color(0xFFFBE19A).copy(alpha = 0.90f), 24f, Offset(w * 0.86f, h * 0.18f))
                        }

                        // Distant rolling pastel hills matching illustrated world warmth
                        val hillBack = if (isEvening) Color(0xFF395958) else Color(0xFFB3D9BE)
                        val hillFront = if (isEvening) Color(0xFF2D4D4A) else Color(0xFF91C798)
                        drawPath(
                            Path().apply {
                                moveTo(0f, h * 0.56f)
                                quadraticTo(w * 0.22f, h * 0.29f, w * 0.50f, h * 0.43f)
                                quadraticTo(w * 0.78f, h * 0.25f, w, h * 0.47f)
                                lineTo(w, h)
                                lineTo(0f, h)
                                close()
                            },
                            hillBack.copy(alpha = 0.72f)
                        )
                        drawPath(
                            Path().apply {
                                moveTo(0f, h * 0.64f)
                                quadraticTo(w * 0.30f, h * 0.43f, w * 0.62f, h * 0.54f)
                                quadraticTo(w * 0.85f, h * 0.40f, w, h * 0.59f)
                                lineTo(w, h)
                                lineTo(0f, h)
                                close()
                            },
                            hillFront.copy(alpha = 0.62f)
                        )

                        // Base island plinth with warm sandstone soil strata
                        val islandDepth = 32f
                        val right = Offset(originX + tileW * 2.15f, originY + tileH * 2.0f)
                        val bottom = Offset(originX, originY + tileH * 4.15f)
                        val left = Offset(originX - tileW * 2.15f, originY + tileH * 2.0f)

                        drawPath(
                            Path().apply {
                                moveTo(left.x, left.y)
                                lineTo(bottom.x, bottom.y)
                                lineTo(bottom.x, bottom.y + islandDepth)
                                lineTo(left.x, left.y + islandDepth)
                                close()
                            },
                            Color(0xFFC49762)
                        )
                        drawPath(
                            Path().apply {
                                moveTo(right.x, right.y)
                                lineTo(bottom.x, bottom.y)
                                lineTo(bottom.x, bottom.y + islandDepth)
                                lineTo(right.x, right.y + islandDepth)
                                close()
                            },
                            Color(0xFF936A3E)
                        )
                        // Subtle mossy overhang edge along bottom plinth
                        drawLine(Color(0xFF6DA150), left, bottom, strokeWidth = 6f, cap = StrokeCap.Round)
                        drawLine(Color(0xFF5A8A40), bottom, right, strokeWidth = 6f, cap = StrokeCap.Round)

                        // Draw 4x4 diamond tiles with storybook cobblestone paths, wildflowers & central geometric tile courtyard
                        for (gx in 0..3) {
                            for (gy in 0..3) {
                                val cx = originX + (gx - gy) * (tileW / 2f)
                                val cy = originY + (gx + gy) * (tileH / 2f)
                                val isSelected = selectedTile.first == gx && selectedTile.second == gy
                                val hasBuilding = profile.buildings.any { it.gridX == gx && it.gridY == gy }
                                val isPathTile = (gx == 1 && gy in 1..3) || (gy == 2 && gx in 0..3)
                                val isCourtyardCenter = gx == 1 && gy == 2
                                val altGrass = (gx + gy) % 2 == 0
                                val fill = when {
                                    isCourtyardCenter -> Color(0xFFF3E4C5)
                                    isPathTile -> Color(0xFFECD8B7)
                                    altGrass -> meadowColor
                                    else -> meadowColor.copy(red = (meadowColor.red - 0.05f).coerceAtLeast(0f))
                                }
                                drawIsoDiamond(cx, cy, tileW, tileH, fill, isSelected && (!exploreMode || hasBuilding))

                                if (isCourtyardCenter) {
                                    // Turquoise & gold geometric mosaic courtyard matching hero banner!
                                    val midY = cy + tileH / 2f
                                    drawIsoDiamond(cx, cy + tileH * 0.16f, tileW * 0.68f, tileH * 0.68f, Color(0xFF219690), false)
                                    drawIsoDiamond(cx, cy + tileH * 0.28f, tileW * 0.44f, tileH * 0.44f, Color(0xFFF8EFDA), false)
                                    drawCircle(Color(0xFFD79B2A), tileH * 0.12f, Offset(cx, midY))
                                } else if (isPathTile) {
                                    // Soft rounded cobblestones
                                    drawOval(Color(0x45B09166), Offset(cx - 12f, cy + tileH * 0.30f), Size(18f, 9f))
                                    drawOval(Color(0x38B09166), Offset(cx + 4f, cy + tileH * 0.50f), Size(16f, 8f))
                                } else if (!hasBuilding) {
                                    // Tiny storybook wildflowers (rose, lavender, gold) dotted on meadows
                                    when ((gx * 3 + gy) % 4) {
                                        0 -> {
                                            drawCircle(Color(0xFFE77F93), 3.4f, Offset(cx - 10f, cy + tileH * 0.44f))
                                            drawCircle(Color(0xFFF9DC7A), 2.8f, Offset(cx + 12f, cy + tileH * 0.58f))
                                        }
                                        1 -> {
                                            drawCircle(Color(0xFF9F84C9), 3.2f, Offset(cx - 6f, cy + tileH * 0.52f))
                                            drawCircle(Color(0xFFFFF8E2), 2.6f, Offset(cx + 9f, cy + tileH * 0.38f))
                                        }
                                        else -> {
                                            drawCircle(Color(0xFFFFF9E6), 2.6f, Offset(cx + 4f, cy + tileH * 0.46f))
                                        }
                                    }
                                }
                            }
                        }

                        // Crystal-turquoise winding stream with white ripple sheen, lily pads & wooden footbridge
                        val shimmer = if (reducedMotion) 0f else sin(worldPhase * 3.0f) * 3f
                        val streamPath = Path().apply {
                            moveTo(originX - tileW * 0.92f, originY + tileH * 0.45f)
                            quadraticTo(originX + tileW * 0.18f + shimmer, originY + tileH * 1.55f, originX + tileW * 1.18f, originY + tileH * 3.05f)
                        }
                        drawPath(streamPath, Color(0xFF5DC4D4).copy(alpha = if (isEvening) 0.48f else 0.72f), style = Stroke(width = 18f, cap = StrokeCap.Round))
                        drawPath(streamPath, Color(0xFFE6FAFC).copy(alpha = 0.45f), style = Stroke(width = 4f, cap = StrokeCap.Round))
                        // Tiny lily pad + pink lotus blossom
                        val padC = Offset(originX - tileW * 0.25f, originY + tileH * 1.18f)
                        drawOval(Color(0xFF589C62), Offset(padC.x - 8f, padC.y - 4f), Size(16f, 8f))
                        drawCircle(Color(0xFFF39CB0), 3.2f, Offset(padC.x + 1f, padC.y - 2f))
                        // Cozy arched wooden footbridge over the stream
                        val bx = originX + tileW * 0.32f
                        val by = originY + tileH * 1.88f
                        drawRoundRect(Color(0xFF9E6B42), Offset(bx - 16f, by - 7f), Size(32f, 12f), CornerRadius(4f))
                        drawLine(Color(0xFF714828), Offset(bx - 15f, by - 10f), Offset(bx + 15f, by - 10f), strokeWidth = 2.6f, cap = StrokeCap.Round)
                        drawLine(Color(0xFF714828), Offset(bx - 15f, by + 3f), Offset(bx + 15f, by + 3f), strokeWidth = 2.6f, cap = StrokeCap.Round)

                        // Animated walk-target ripple ring when walking
                        val walkDist = hypot(targetX - playerX, targetY - playerY)
                        if (walkDist > 0.08f) {
                            val tx = originX + (targetX - targetY) * (tileW / 2f)
                            val ty = originY + (targetX + targetY) * (tileH / 2f) + tileH * 0.35f
                            val ringR = 12f + (sin(worldPhase * 8f) + 1f) * 5f
                            drawOval(
                                color = Color(0xFFF3C65F).copy(alpha = 0.85f),
                                topLeft = Offset(tx - ringR, ty - ringR * 0.5f),
                                size = Size(ringR * 2f, ringR),
                                style = Stroke(width = 3f)
                            )
                        }

                        // Build painter's-order depth list: buildings + NPCs + roaming animals + player avatar!
                        data class DepthDrawable(val depth: Float, val draw: DrawScope.() -> Unit)
                        val drawList = mutableListOf<DepthDrawable>()

                        profile.buildings.forEach { b ->
                            val cx = originX + (b.gridX - b.gridY) * (tileW / 2f)
                            val cy = originY + (b.gridX + b.gridY) * (tileH / 2f)
                            drawList.add(
                                DepthDrawable(depth = (b.gridX + b.gridY + 0.5f)) {
                                    drawIsoBuilding(cx, cy + tileH / 2f, tileW, tileH, b, worldPhase, isEvening, reducedMotion)
                                }
                            )
                        }

                        // Scripted living NPCs using the SAME articulated CharacterRig
                        scriptedNpcs.forEach { npc ->
                            val nx = originX + (npc.gridX - npc.gridY) * (tileW / 2f)
                            val ny = originY + (npc.gridX + npc.gridY) * (tileH / 2f) + tileH * 0.45f
                            drawList.add(
                                DepthDrawable(depth = npc.gridX + npc.gridY) {
                                    drawStylizedCharacter(
                                        config = npc.config,
                                        centerX = nx,
                                        feetY = ny,
                                        heightPx = charHeight * 0.90f,
                                        animState = if (reducedMotion) CharacterAnimState.IDLE else npc.defaultAnim,
                                        phase = worldPhase + npc.id.length * 0.7f,
                                        facingRight = npc.gridX < 2f,
                                        showGroundShadow = true,
                                        drawRoleBadgeColor = npc.badgeColor
                                    )
                                }
                            )
                        }

                        // Friendly animated village animals walking/breathing directly in the world
                        val catPos = animalIsoPosition("cat", worldPhase, reducedMotion)
                        val catScreenX = originX + (catPos.first - catPos.second) * (tileW / 2f)
                        val catScreenY = originY + (catPos.first + catPos.second) * (tileH / 2f) + tileH * 0.42f
                        drawList.add(
                            DepthDrawable(depth = catPos.first + catPos.second) {
                                drawVillageCritter(
                                    center = Offset(catScreenX, catScreenY),
                                    bodyColor = Color(0xFFD99A52),
                                    isHappy = profile.caredAnimals.contains("cat"),
                                    phase = worldPhase,
                                    reducedMotion = reducedMotion
                                )
                            }
                        )

                        // Player's customized articulated character!
                        val px = originX + (playerX - playerY) * (tileW / 2f)
                        val py = originY + (playerX + playerY) * (tileH / 2f) + tileH * 0.45f
                        drawList.add(
                            DepthDrawable(depth = playerX + playerY) {
                                // Subtle warm spotlight halo under player avatar so kids always spot themselves
                                drawOval(
                                    color = Color(0x45F3C65F),
                                    topLeft = Offset(px - 22f, py - 9f),
                                    size = Size(44f, 18f)
                                )
                                drawStylizedCharacter(
                                    config = profile.character,
                                    centerX = px,
                                    feetY = py,
                                    heightPx = charHeight,
                                    animState = if (reducedMotion && playerAnim != CharacterAnimState.WALK) CharacterAnimState.IDLE else playerAnim,
                                    phase = worldPhase,
                                    facingRight = facingRight,
                                    showGroundShadow = true
                                )
                            }
                        )

                        drawList.sortedBy { it.depth }.forEach { it.draw(this) }
                    }

                    // Top bar: Region chip + Explore/Build mode toggle + Sky lighting toggle (RTL/narrow-screen safe)
                    Row(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier.weight(1f, fill = false).padding(end = 6.dp),
                            shape = RoundedCornerShape(999.dp),
                            color = EmeraldDeep.copy(alpha = 0.90f)
                        ) {
                            Text(
                                text = "🏡 ${GameCatalog.regionNames[WorldRegion.MY_VILLAGE]?.get(language)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = GoldSoft,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = CreamSurface.copy(alpha = 0.94f),
                                border = BorderStroke(1.dp, CreamBorder)
                            ) {
                                Row(modifier = Modifier.padding(2.dp), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                    ModePill(
                                        selected = exploreMode,
                                        icon = Icons.Rounded.DirectionsWalk,
                                        label = LocalizedText("Walk", "Jalan", "مشي").get(language),
                                        tag = "village_mode_explore",
                                        onClick = { exploreMode = true }
                                    )
                                    ModePill(
                                        selected = !exploreMode,
                                        icon = Icons.Rounded.Build,
                                        label = LocalizedText("Build", "Bina", "بناء").get(language),
                                        tag = "village_mode_build",
                                        onClick = { exploreMode = false; activeNpcDialogue = null; pendingNpcWave = false }
                                    )
                                }
                            }
                            Surface(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clickable(onClick = onCycleTheme)
                                    .testTag("village_theme_toggle"),
                                shape = CircleShape,
                                color = CreamSurface.copy(alpha = 0.92f),
                                border = BorderStroke(1.dp, CreamBorder)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.WbSunny,
                                        contentDescription = LocalizedText("Change sky lighting", "Tukar cahaya langit", "تغيير إضاءة السماء").get(language),
                                        tint = if (isEvening) Color(0xFFF3C65F) else GoldWarm,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }

                    // Floating compact emote pill tucked inside bottom-end corner so the village stays dominant!
                    androidx.compose.animation.AnimatedVisibility(
                        visible = activeNpcDialogue == null,
                        enter = fadeIn(),
                        exit = fadeOut(),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(end = 10.dp, bottom = 10.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            EmoteButton("👋", LocalizedText("Wave", "Lambai", "تحية").get(language), "emote_wave_btn") {
                                playerAnim = CharacterAnimState.WAVE
                                emoteTimer = 2.0f
                            }
                            EmoteButton("💧", LocalizedText("Water", "Siram", "سقي").get(language), "emote_water_btn") {
                                playerAnim = CharacterAnimState.WATER
                                emoteTimer = 2.2f
                            }
                            EmoteButton("✨", LocalizedText("Cheer", "Ceria", "فرح").get(language), "emote_cheer_btn") {
                                playerAnim = CharacterAnimState.CELEBRATE
                                emoteTimer = 2.0f
                            }
                        }
                    }

                    // Scripted NPC speech bubble overlay (non-AI, warm localized dialogue)
                    androidx.compose.animation.AnimatedVisibility(
                        visible = activeNpcDialogue != null,
                        enter = fadeIn(),
                        exit = fadeOut(),
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        activeNpcDialogue?.let { npc ->
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = CreamSurface,
                                border = BorderStroke(1.5.dp, npc.badgeColor),
                                shadowElevation = 6.dp,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(start = 14.dp, end = 4.dp, top = 10.dp, bottom = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(
                                            text = "${npc.name.get(language)} · ${npc.role.get(language)}",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = EmeraldDeep
                                        )
                                        Text(
                                            text = npc.line.get(language),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = InkDark
                                        )
                                    }
                                    IconButton(
                                        onClick = { activeNpcDialogue = null },
                                        modifier = Modifier.testTag("npc_dialogue_close")
                                    ) {
                                        Icon(Icons.Rounded.Close, contentDescription = UiStrings.back(language), tint = InkMuted, modifier = Modifier.size(18.dp))
                                    }
                                }
                            }
                        }
                    }
                }

                // Selected tile action bar (preserves full building/recolor/remove flows)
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
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            val linkedGame = when (existingOnTile.type) {
                                BuildingType.BAKERY_STALL -> com.example.data.AppScreen.GAME_SOUQ to LocalizedText("Play Souq", "Main Pasar", "العب السوق")
                                BuildingType.GARDEN_BED, BuildingType.FLOWER_PATCH -> com.example.data.AppScreen.GAME_GARDEN to LocalizedText("Garden Game", "Main Taman", "لعبة الحديقة")
                                BuildingType.LIBRARY_NOOK, BuildingType.LANTERN_ARCH -> com.example.data.AppScreen.GAME_ARABIC to LocalizedText("Arabic Hunt", "Khazanah Arab", "كنز العربية")
                                else -> null
                            }
                            if (linkedGame != null) {
                                Surface(
                                    modifier = Modifier
                                        .height(48.dp)
                                        .clickable { onOpenSpecificGame(linkedGame.first) }
                                        .testTag("tile_play_linked_game"),
                                    shape = RoundedCornerShape(14.dp),
                                    color = GoldSoft,
                                    border = BorderStroke(1.dp, GoldWarm)
                                ) {
                                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 10.dp)) {
                                        Text(
                                            text = "▶ ${linkedGame.second.get(language)}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = InkDark,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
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
                            onClick = {
                                val placed = onPlaceBuilding(selectedTile.first, selectedTile.second, selectedType)
                                if (placed) {
                                    targetX = (selectedTile.first + 0.3f).coerceIn(0.3f, 3.7f)
                                    targetY = (selectedTile.second + 0.65f).coerceIn(0.3f, 3.7f)
                                    playerAnim = CharacterAnimState.CELEBRATE
                                    emoteTimer = 1.8f
                                }
                            },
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
                            .clickable {
                                selectedType = type
                                exploreMode = false
                            }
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
                                        plot.cropType == null -> {
                                            onPlantPlot(plot.index, selectedCrop)
                                            playerAnim = CharacterAnimState.CARE
                                            emoteTimer = 1.6f
                                        }
                                        plot.stage < 3 -> {
                                            onWaterPlot(plot.index)
                                            playerAnim = CharacterAnimState.WATER
                                            emoteTimer = 1.8f
                                        }
                                        else -> {
                                            onHarvestPlot(plot.index)
                                            playerAnim = CharacterAnimState.CELEBRATE
                                            emoteTimer = 2.0f
                                        }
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
                                onClick = {
                                    onCareAnimal(animal.id)
                                    playerAnim = CharacterAnimState.CARE
                                    emoteTimer = 1.8f
                                },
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

private data class QuadTheme(val top: Color, val mid: Color, val meadow: Color, val evening: Boolean)

private fun animalIsoPosition(id: String, phase: Float, reducedMotion: Boolean): Pair<Float, Float> {
    if (reducedMotion) return 2.55f to 3.15f
    val swayX = sin(phase * 0.55f) * 0.35f
    val swayY = sin(phase * 0.35f + 1f) * 0.20f
    return (2.55f + swayX) to (3.15f + swayY)
}

@Composable
private fun ModePill(
    selected: Boolean,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    tag: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .heightIn(min = 42.dp)
            .clip(RoundedCornerShape(999.dp))
            .background(if (selected) EmeraldDeep else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp)
            .testTag(tag),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(icon, contentDescription = null, tint = if (selected) GoldSoft else InkMuted, modifier = Modifier.size(16.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (selected) CreamSurface else InkDark,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
    }
}

@Composable
private fun EmoteButton(emoji: String, contentDesc: String, tag: String, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .size(48.dp)
            .clickable(onClick = onClick)
            .testTag(tag),
        shape = CircleShape,
        color = CreamSurface.copy(alpha = 0.90f),
        border = BorderStroke(1.2.dp, CreamBorder),
        shadowElevation = 3.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(emoji, fontSize = 20.sp)
        }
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

private fun DrawScope.drawCloud(center: Offset, r: Float, color: Color) {
    drawCircle(color, r, center)
    drawCircle(color, r * 0.72f, Offset(center.x + r * 0.85f, center.y + r * 0.16f))
    drawCircle(color, r * 0.65f, Offset(center.x - r * 0.78f, center.y + r * 0.22f))
}

private fun DrawScope.drawBird(center: Offset, wingSpan: Float, bob: Float, color: Color) {
    drawPath(
        Path().apply {
            moveTo(center.x - wingSpan, center.y + bob)
            quadraticTo(center.x - wingSpan * 0.45f, center.y - wingSpan * 0.55f, center.x, center.y)
            quadraticTo(center.x + wingSpan * 0.45f, center.y - wingSpan * 0.55f, center.x + wingSpan, center.y + bob)
        },
        color = color,
        style = Stroke(width = 2f, cap = StrokeCap.Round)
    )
}

private fun DrawScope.drawVillageCritter(
    center: Offset,
    bodyColor: Color,
    isHappy: Boolean,
    phase: Float,
    reducedMotion: Boolean
) {
    val hop = if (reducedMotion) 0f else kotlin.math.abs(sin(phase * 3.8f)) * -4f
    val y = center.y + hop
    // Ground contact shadow
    drawOval(Color(0x360F382B), Offset(center.x - 14f, center.y - 4f), Size(28f, 9f))
    // Curled tail wag
    val tailWag = if (reducedMotion) 0f else sin(phase * 6f) * 5f
    drawPath(
        Path().apply {
            moveTo(center.x - 10f, y - 10f)
            quadraticTo(center.x - 21f, y - 12f, center.x - 20f, y - 22f + tailWag)
        },
        color = bodyColor,
        style = Stroke(width = 4.6f, cap = StrokeCap.Round)
    )
    // Soft body + tabby stripes
    drawOval(bodyColor, Offset(center.x - 12f, y - 17f), Size(24f, 15f))
    drawLine(Color(0xFFAE6E34), Offset(center.x - 5f, y - 15f), Offset(center.x - 3f, y - 9f), strokeWidth = 2.4f, cap = StrokeCap.Round)
    drawLine(Color(0xFFAE6E34), Offset(center.x + 1f, y - 16f), Offset(center.x + 2f, y - 9f), strokeWidth = 2.4f, cap = StrokeCap.Round)
    // Head
    drawCircle(bodyColor, 10.5f, Offset(center.x + 10f, y - 18f))
    // Perked outer + warm pink inner ears
    drawPath(Path().apply {
        moveTo(center.x + 3.5f, y - 25f); lineTo(center.x + 6f, y - 35f); lineTo(center.x + 12f, y - 27f); close()
    }, bodyColor)
    drawPath(Path().apply {
        moveTo(center.x + 5.5f, y - 26f); lineTo(center.x + 6.5f, y - 32f); lineTo(center.x + 10f, y - 27f); close()
    }, Color(0xFFF3B0A8))
    drawPath(Path().apply {
        moveTo(center.x + 12f, y - 27f); lineTo(center.x + 17.5f, y - 35f); lineTo(center.x + 19f, y - 24f); close()
    }, bodyColor)
    drawPath(Path().apply {
        moveTo(center.x + 13.5f, y - 27f); lineTo(center.x + 16.5f, y - 32f); lineTo(center.x + 17.5f, y - 25.5f); close()
    }, Color(0xFFF3B0A8))
    // Muzzle & tiny pink nose
    drawOval(Color(0xFFFBE9D4), Offset(center.x + 8f, y - 17f), Size(8f, 5.5f))
    drawCircle(Color(0xFFD87A70), 1.4f, Offset(center.x + 12f, y - 15.5f))
    // Expressive eyes
    drawCircle(Color(0xFF1F2421), 1.9f, Offset(center.x + 8f, y - 20f))
    drawCircle(Color(0xFF1F2421), 1.9f, Offset(center.x + 14.5f, y - 20f))
    drawCircle(Color.White, 0.7f, Offset(center.x + 7.5f, y - 20.6f))
    drawCircle(Color.White, 0.7f, Offset(center.x + 14f, y - 20.6f))
    // Floating kindness heart when happy
    if (isHappy) {
        val rise = if (reducedMotion) 0f else (phase * 12f) % 14f
        val hx = center.x + 12f
        val hy = y - 41f - rise
        drawPath(
            Path().apply {
                moveTo(hx, hy + 4.5f)
                cubicTo(hx - 6f, hy - 0.5f, hx - 5f, hy - 6f, hx, hy - 2f)
                cubicTo(hx + 5f, hy - 6f, hx + 6f, hy - 0.5f, hx, hy + 4.5f)
                close()
            },
            Color(0xFFD85B45).copy(alpha = 0.90f)
        )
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
        style = Stroke(width = if (selected) 4.2f else 1.4f)
    )
}

private fun DrawScope.drawIsoBuilding(
    cx: Float,
    cy: Float,
    tileW: Float,
    tileH: Float,
    building: PlacedBuilding,
    worldPhase: Float,
    isEvening: Boolean,
    reducedMotion: Boolean
) {
    val accent = buildingTints[building.tintIndex.mod(buildingTints.size)]
    val wallLeft = Color(0xFFFBF2DC)
    val wallRight = Color(0xFFE9DAC0)
    val domeColor = if (building.type == BuildingType.HOME && building.tintIndex == 0) Color(0xFF28A49B) else accent

    // Soft ambient contact shadow under every building
    drawOval(Color(0x280F382B), Offset(cx - tileW * 0.38f, cy - tileH * 0.14f), Size(tileW * 0.76f, tileH * 0.44f))

    when (building.type) {
        BuildingType.HOME, BuildingType.LIBRARY_NOOK, BuildingType.WORKSHOP, BuildingType.PAVILION -> {
            val bw = tileW * 0.46f
            val bh = if (building.type == BuildingType.HOME) tileH * 0.98f else tileH * 0.84f
            // Left & right ivory-sandstone walls
            drawPath(Path().apply {
                moveTo(cx - bw, cy); lineTo(cx, cy + tileH * 0.25f)
                lineTo(cx, cy + tileH * 0.25f - bh); lineTo(cx - bw, cy - bh); close()
            }, wallLeft)
            drawPath(Path().apply {
                moveTo(cx + bw, cy); lineTo(cx, cy + tileH * 0.25f)
                lineTo(cx, cy + tileH * 0.25f - bh); lineTo(cx + bw, cy - bh); close()
            }, wallRight)
            // Teal & gold mosaic frieze band along roofline (matches hero illustration!)
            drawLine(domeColor, Offset(cx - bw, cy - bh + 5f), Offset(cx, cy + tileH * 0.25f - bh + 5f), strokeWidth = 5f)
            drawLine(Color(0xFFD79B2A), Offset(cx, cy + tileH * 0.25f - bh + 5f), Offset(cx + bw, cy - bh + 5f), strokeWidth = 5f)
            // Arched wooden doorway with golden knocker
            drawRoundRect(
                color = Color(0xFF8B5D36),
                topLeft = Offset(cx - bw * 0.62f, cy - bh * 0.44f),
                size = Size(bw * 0.34f, bh * 0.46f),
                cornerRadius = CornerRadius(bw * 0.18f)
            )
            drawCircle(Color(0xFFF3C65F), 2.5f, Offset(cx - bw * 0.40f, cy - bh * 0.18f))
            // Warm glowing window
            drawRoundRect(
                color = if (isEvening) Color(0xFFFFD978) else Color(0xFF7EC5D1),
                topLeft = Offset(cx + bw * 0.26f, cy - bh * 0.56f),
                size = Size(bw * 0.32f, bh * 0.30f),
                cornerRadius = CornerRadius(6f)
            )
            if (isEvening) {
                drawCircle(Color(0x44FFE082), bw * 0.35f, Offset(cx + bw * 0.42f, cy - bh * 0.41f))
            }
            // Ribbed dome roof + golden crescent finial
            val domeCenter = Offset(cx, cy - bh * 0.92f)
            drawCircle(domeColor, bw * 0.72f, domeCenter)
            drawOval(
                color = Color.White.copy(alpha = 0.22f),
                topLeft = Offset(domeCenter.x - bw * 0.46f, domeCenter.y - bw * 0.52f),
                size = Size(bw * 0.42f, bw * 0.62f)
            )
            drawCircle(Color(0xFFF3C65F), bw * 0.13f, Offset(cx, cy - bh * 1.66f))
            drawLine(Color(0xFFF3C65F), Offset(cx, cy - bh * 1.56f), Offset(cx, cy - bh * 1.78f), strokeWidth = 2.4f, cap = StrokeCap.Round)
        }
        BuildingType.BAKERY_STALL -> {
            val bw = tileW * 0.44f
            val bh = tileH * 0.66f
            // Warm timber stall counter
            drawRoundRect(Color(0xFFA06C42), Offset(cx - bw * 0.88f, cy - bh * 0.70f), Size(bw * 1.76f, bh * 0.72f), CornerRadius(6f))
            // Corner wooden posts
            drawLine(Color(0xFF734828), Offset(cx - bw * 0.82f, cy - bh * 0.65f), Offset(cx - bw * 0.82f, cy - bh * 1.15f), strokeWidth = 4f)
            drawLine(Color(0xFF734828), Offset(cx + bw * 0.82f, cy - bh * 0.65f), Offset(cx + bw * 0.82f, cy - bh * 1.15f), strokeWidth = 4f)
            // Striped souq awning matching img_souq_banner.jpg (turquoise, coral, warm cream!)
            val awningTopY = cy - bh * 1.28f
            val awningBotY = cy - bh * 0.70f
            val stripes = listOf(Color(0xFF28A49B), Color(0xFFF7ECD6), Color(0xFFD96D54), Color(0xFFF3C65F), Color(0xFF28A49B))
            val stripeW = (bw * 2.04f) / stripes.size
            stripes.forEachIndexed { idx, col ->
                val sx = cx - bw * 1.02f + idx * stripeW
                drawRoundRect(col, Offset(sx, awningTopY), Size(stripeW + 0.5f, awningBotY - awningTopY), CornerRadius(3f))
            }
            // Golden loaves & fruit basket on counter
            drawOval(Color(0xFFE39E46), Offset(cx - bw * 0.52f, cy - bh * 0.42f), Size(bw * 0.36f, bh * 0.22f))
            drawOval(Color(0xFFD98434), Offset(cx + bw * 0.08f, cy - bh * 0.40f), Size(bw * 0.34f, bh * 0.20f))
            drawCircle(Color(0xFFD94F42), bw * 0.11f, Offset(cx + bw * 0.55f, cy - bh * 0.32f))
        }
        BuildingType.FRUIT_TREE -> {
            val sway = if (reducedMotion) 0f else sin(worldPhase * 1.6f + building.gridX) * 4f
            // Gentle curved olive trunk
            drawRoundRect(Color(0xFF7D5636), Offset(cx - 5f, cy - tileH * 0.78f), Size(10f, tileH * 0.82f), CornerRadius(4f))
            // Soft sage-olive layered canopy matching hero illustration
            val topCanopy = if (building.tintIndex == 0) Color(0xFF7DAE62) else accent.copy(green = (accent.green + 0.14f).coerceAtMost(0.84f))
            drawCircle(topCanopy, tileW * 0.28f, Offset(cx + sway, cy - tileH * 0.92f))
            drawCircle(Color(0xFF699D52), tileW * 0.20f, Offset(cx - 14f + sway * 0.8f, cy - tileH * 0.72f))
            drawCircle(Color(0xFF8EC26C), tileW * 0.19f, Offset(cx + 14f + sway * 0.8f, cy - tileH * 0.72f))
            // Tiny golden-green olive fruits
            drawCircle(Color(0xFF425D33), 2.8f, Offset(cx - 8f + sway, cy - tileH * 0.94f))
            drawCircle(Color(0xFF425D33), 2.6f, Offset(cx + 10f + sway, cy - tileH * 0.82f))
            drawCircle(Color(0xFFE7B650), 2.5f, Offset(cx + 1f + sway, cy - tileH * 0.70f))
        }
        BuildingType.FOUNTAIN, BuildingType.WATER_WELL -> {
            val ripple = if (reducedMotion) 0f else sin(worldPhase * 4.5f) * 2.5f
            // Sandstone rim matching img_knowledge_banner.jpg octagonal fountain
            drawOval(Color(0xFFEDE2CC), Offset(cx - tileW * 0.32f, cy - tileH * 0.30f), Size(tileW * 0.64f, tileH * 0.60f))
            drawOval(Color(0xFF5DC4D4), Offset(cx - tileW * 0.23f, cy - tileH * 0.21f), Size(tileW * 0.46f, tileH * 0.42f))
            // Sparkling water arc spray
            drawCircle(Color.White.copy(alpha = 0.88f), 5f + ripple * 0.4f, Offset(cx, cy - tileH * 0.38f + ripple))
            drawCircle(Color.White.copy(alpha = 0.70f), 2.8f, Offset(cx - 8f, cy - tileH * 0.24f - ripple * 0.5f))
            drawCircle(Color.White.copy(alpha = 0.70f), 2.8f, Offset(cx + 8f, cy - tileH * 0.24f - ripple * 0.5f))
            drawCircle(Color(0xFFF3C65F), 4f, Offset(cx, cy - tileH * 0.56f))
        }
        BuildingType.GARDEN_BED, BuildingType.FLOWER_PATCH -> {
            // Raised timber garden box with leafy sprouts & bright tomatoes/blossoms
            drawRoundRect(Color(0xFF9C6D42), Offset(cx - tileW * 0.30f, cy - tileH * 0.24f), Size(tileW * 0.60f, tileH * 0.48f), CornerRadius(8f))
            drawRoundRect(Color(0xFF6B4828), Offset(cx - tileW * 0.25f, cy - tileH * 0.19f), Size(tileW * 0.50f, tileH * 0.36f), CornerRadius(6f))
            val leaf = if (building.type == BuildingType.FLOWER_PATCH) accent else Color(0xFF56A84C)
            drawCircle(leaf, 8f, Offset(cx - 10f, cy - 5f))
            drawCircle(if (building.type == BuildingType.FLOWER_PATCH) Color(0xFFF3C65F) else Color(0xFF6CBE59), 8f, Offset(cx + 10f, cy - 4f))
            drawCircle(leaf, 7f, Offset(cx, cy - 13f))
            // Bright ripe tomatoes or blossom centers
            drawCircle(if (building.type == BuildingType.FLOWER_PATCH) Color(0xFFFFF8E2) else Color(0xFFD94A38), 3.4f, Offset(cx - 9f, cy - 5f))
            drawCircle(if (building.type == BuildingType.FLOWER_PATCH) Color(0xFFE77F93) else Color(0xFFD94A38), 3.2f, Offset(cx + 10f, cy - 5f))
        }
        BuildingType.LANTERN_ARCH -> {
            drawPath(
                Path().apply {
                    moveTo(cx - tileW * 0.28f, cy + 4f)
                    lineTo(cx - tileW * 0.28f, cy - tileH * 0.9f)
                    quadraticTo(cx, cy - tileH * 1.48f, cx + tileW * 0.28f, cy - tileH * 0.9f)
                    lineTo(cx + tileW * 0.28f, cy + 4f)
                },
                color = domeColor,
                style = Stroke(width = 9f)
            )
            // Soft golden brass lantern + warm glow halo
            drawCircle(Color(if (isEvening) 0x66FFE07D else 0x33FFE07D), if (isEvening) 24f else 16f, Offset(cx, cy - tileH * 0.95f))
            drawRoundRect(Color(0xFFF3C65F), Offset(cx - 6f, cy - tileH * 1.06f), Size(12f, 15f), CornerRadius(4f))
            drawCircle(Color(0xFFFFF6D6), 3.5f, Offset(cx, cy - tileH * 0.96f))
        }
        BuildingType.ANIMAL_SHELTER -> {
            drawRoundRect(Color(0xFFF2DEC0), Offset(cx - tileW * 0.26f, cy - tileH * 0.58f), Size(tileW * 0.52f, tileH * 0.58f), CornerRadius(10f))
            drawPath(Path().apply {
                moveTo(cx - tileW * 0.32f, cy - tileH * 0.52f); lineTo(cx, cy - tileH * 0.95f); lineTo(cx + tileW * 0.32f, cy - tileH * 0.52f); close()
            }, accent)
            drawRoundRect(Color(0xFF5A402A), Offset(cx - 7f, cy - tileH * 0.32f), Size(14f, tileH * 0.32f), CornerRadius(7f))
        }
    }
}
