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

    val (skyTop, skyMid, meadowColor, isEvening) = when (profile.worldThemeTint) {
        1 -> QuadTheme(Color(0xFF284359), Color(0xFF9C7B63), Color(0xFF6B935E), true) // Cozy golden evening
        2 -> QuadTheme(Color(0xFFCDEAF8), Color(0xFFF3F8F5), Color(0xFF83C58F), false) // Morning breeze
        else -> QuadTheme(Color(0xFFD7F2E6), Color(0xFFF6F2E5), Color(0xFF8EC56B), false) // Sunlit meadow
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

        // Interactive Living 2.5D Village Canvas Card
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
                        .height(408.dp)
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
                                        emoteTimer = 1.4f
                                        return@detectTapGestures
                                    }

                                    // Check if child tapped the village kitten strolling near (2.6, 3.2)
                                    val catPos = animalIsoPosition("cat", worldPhase, reducedMotion)
                                    if (hypot(rawGx - catPos.first, rawGy - catPos.second) < 0.55f) {
                                        targetX = (catPos.first - 0.35f).coerceIn(0.3f, 3.7f)
                                        targetY = catPos.second.coerceIn(0.3f, 3.7f)
                                        pendingAnimalCareId = "cat"
                                        activeNpcDialogue = null
                                        return@detectTapGestures
                                    }

                                    // Free walkable tap-to-move anywhere on the village island!
                                    targetX = gxClamped
                                    targetY = gyClamped
                                    activeNpcDialogue = null
                                    pendingAnimalCareId = null
                                    if (gx in 0..3 && gy in 0..3) {
                                        selectedTile = Pair(gx, gy)
                                    }
                                } else {
                                    if (gx in 0..3 && gy in 0..3) {
                                        selectedTile = Pair(gx, gy)
                                        val occupied = profile.buildings.any { it.gridX == gx && it.gridY == gy }
                                        if (!occupied) {
                                            onPlaceBuilding(gx, gy, selectedType)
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

                        // Soft drifting clouds
                        val drift = if (reducedMotion) 0f else sin(worldPhase * 0.18f) * 20f
                        drawCloud(Offset(w * 0.17f + drift, h * 0.16f), 26f, if (isEvening) Color(0x55FFE6C8) else Color(0xBBFFFFFF))
                        drawCloud(Offset(w * 0.78f - drift * 0.7f, h * 0.14f), 22f, if (isEvening) Color(0x48FFD3A0) else Color(0xAAFFFFFF))

                        // Sun or gentle crescent moon
                        if (isEvening) {
                            drawCircle(Color(0x33FFE08A), 38f, Offset(w * 0.86f, h * 0.19f))
                            drawCircle(Color(0xFFFBE6A2), 20f, Offset(w * 0.86f, h * 0.19f))
                            drawCircle(skyTop, 17f, Offset(w * 0.835f, h * 0.17f))
                        } else {
                            drawCircle(Color(0x33F6D072), 42f, Offset(w * 0.86f, h * 0.18f))
                            drawCircle(Color(0xFFF6D072).copy(alpha = 0.92f), 24f, Offset(w * 0.86f, h * 0.18f))
                        }

                        // Distant rolling pastel hills matching illustrated world warmth
                        val hillBack = if (isEvening) Color(0xFF395958) else Color(0xFFB5DBC8)
                        val hillFront = if (isEvening) Color(0xFF2D4D4A) else Color(0xFF9ACFA8)
                        drawPath(
                            Path().apply {
                                moveTo(0f, h * 0.56f)
                                quadraticTo(w * 0.22f, h * 0.30f, w * 0.50f, h * 0.44f)
                                quadraticTo(w * 0.78f, h * 0.26f, w, h * 0.48f)
                                lineTo(w, h)
                                lineTo(0f, h)
                                close()
                            },
                            hillBack.copy(alpha = 0.65f)
                        )
                        drawPath(
                            Path().apply {
                                moveTo(0f, h * 0.64f)
                                quadraticTo(w * 0.30f, h * 0.44f, w * 0.62f, h * 0.56f)
                                quadraticTo(w * 0.85f, h * 0.42f, w, h * 0.60f)
                                lineTo(w, h)
                                lineTo(0f, h)
                                close()
                            },
                            hillFront.copy(alpha = 0.55f)
                        )

                        // Base island plinth with warm soil strata
                        val islandDepth = 30f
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
                            Color(0xFFB58C5E)
                        )
                        drawPath(
                            Path().apply {
                                moveTo(right.x, right.y)
                                lineTo(bottom.x, bottom.y)
                                lineTo(bottom.x, bottom.y + islandDepth)
                                lineTo(right.x, right.y + islandDepth)
                                close()
                            },
                            Color(0xFF8C663F)
                        )

                        // Draw 4x4 diamond tiles with soft stone courtyard path
                        for (gx in 0..3) {
                            for (gy in 0..3) {
                                val cx = originX + (gx - gy) * (tileW / 2f)
                                val cy = originY + (gx + gy) * (tileH / 2f)
                                val isSelected = selectedTile.first == gx && selectedTile.second == gy
                                val isPathTile = (gx == 1 && gy in 1..3) || (gy == 2 && gx in 0..3)
                                val altGrass = (gx + gy) % 2 == 0
                                val fill = when {
                                    isPathTile -> Color(0xFFEBDAC0)
                                    altGrass -> meadowColor
                                    else -> meadowColor.copy(red = (meadowColor.red - 0.05f).coerceAtLeast(0f))
                                }
                                drawIsoDiamond(cx, cy, tileW, tileH, fill, isSelected && !exploreMode)
                                if (isPathTile) {
                                    drawOval(Color(0x44B59A73), Offset(cx - 10f, cy + tileH * 0.36f), Size(20f, 10f))
                                }
                            }
                        }

                        // Gentle shimmering stream along outer corner
                        val shimmer = if (reducedMotion) 0f else sin(worldPhase * 3.0f) * 3f
                        drawPath(
                            Path().apply {
                                moveTo(originX - tileW * 0.92f, originY + tileH * 0.45f)
                                quadraticTo(originX + tileW * 0.18f + shimmer, originY + tileH * 1.55f, originX + tileW * 1.18f, originY + tileH * 3.05f)
                            },
                            color = Color(0xFF5DC4D4).copy(alpha = if (isEvening) 0.40f else 0.56f),
                            style = Stroke(width = 14f, cap = StrokeCap.Round)
                        )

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

                    // Top bar: Region chip + Explore/Build mode toggle + Sky lighting toggle
                    Row(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .fillMaxWidth()
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = EmeraldDeep.copy(alpha = 0.88f)
                        ) {
                            Text(
                                text = "🏡 ${GameCatalog.regionNames[WorldRegion.MY_VILLAGE]?.get(language)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = GoldSoft,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = CreamSurface.copy(alpha = 0.94f),
                                border = BorderStroke(1.dp, CreamBorder)
                            ) {
                                Row(modifier = Modifier.padding(3.dp), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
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
                                        onClick = { exploreMode = false; activeNpcDialogue = null }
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
                                    Icon(Icons.Rounded.WbSunny, contentDescription = "Sky light", tint = if (isEvening) Color(0xFFF3C65F) else GoldWarm, modifier = Modifier.size(20.dp))
                                }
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

                // Emote & Animation control ribbon (genuine role-play joy!)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CreamCardAlt.copy(alpha = 0.65f))
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (exploreMode)
                            LocalizedText("Tap ground, cat or neighbour:", "Ketuk tanah, kucing atau jiran:", "انقر للمشي أو التحية:").get(language)
                        else
                            LocalizedText("Build mode:", "Mod bina:", "وضع البناء:").get(language),
                        style = MaterialTheme.typography.labelSmall,
                        color = InkMuted,
                        modifier = Modifier.weight(1f),
                        maxLines = 1
                    )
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
            .height(40.dp)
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
            fontWeight = FontWeight.Bold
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
        color = CreamSurface,
        border = BorderStroke(1.dp, CreamBorder)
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
    drawOval(Color(0x330F382B), Offset(center.x - 14f, center.y - 4f), Size(28f, 9f))
    // Tail wag
    val tailWag = if (reducedMotion) 0f else sin(phase * 6f) * 5f
    drawLine(bodyColor, Offset(center.x - 10f, y - 10f), Offset(center.x - 20f, y - 20f + tailWag), strokeWidth = 5f, cap = StrokeCap.Round)
    // Body
    drawOval(bodyColor, Offset(center.x - 12f, y - 17f), Size(24f, 15f))
    // Head
    drawCircle(bodyColor, 10f, Offset(center.x + 10f, y - 18f))
    // Ears
    drawPath(Path().apply {
        moveTo(center.x + 4f, y - 25f); lineTo(center.x + 6f, y - 34f); lineTo(center.x + 12f, y - 27f); close()
    }, bodyColor)
    drawPath(Path().apply {
        moveTo(center.x + 12f, y - 27f); lineTo(center.x + 17f, y - 34f); lineTo(center.x + 19f, y - 24f); close()
    }, bodyColor)
    // Eyes
    drawCircle(Color(0xFF1F2421), 1.8f, Offset(center.x + 8f, y - 19f))
    drawCircle(Color(0xFF1F2421), 1.8f, Offset(center.x + 14f, y - 19f))
    // Floating kindness indicator when happy
    if (isHappy) {
        val rise = if (reducedMotion) 0f else (phase * 12f) % 14f
        drawCircle(Color(0xFFD85B45).copy(alpha = 0.85f), 4f, Offset(center.x + 12f, y - 40f - rise))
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
    building: PlacedBuilding,
    worldPhase: Float,
    isEvening: Boolean,
    reducedMotion: Boolean
) {
    val accent = buildingTints[building.tintIndex.mod(buildingTints.size)]
    val wallLeft = Color(0xFFFAF3E3)
    val wallRight = Color(0xFFE5D9BF)

    when (building.type) {
        BuildingType.HOME, BuildingType.LIBRARY_NOOK, BuildingType.WORKSHOP, BuildingType.PAVILION -> {
            val bw = tileW * 0.46f
            val bh = if (building.type == BuildingType.HOME) tileH * 0.96f else tileH * 0.82f
            drawPath(Path().apply {
                moveTo(cx - bw, cy); lineTo(cx, cy + tileH * 0.25f)
                lineTo(cx, cy + tileH * 0.25f - bh); lineTo(cx - bw, cy - bh); close()
            }, wallLeft)
            drawPath(Path().apply {
                moveTo(cx + bw, cy); lineTo(cx, cy + tileH * 0.25f)
                lineTo(cx, cy + tileH * 0.25f - bh); lineTo(cx + bw, cy - bh); close()
            }, wallRight)
            // Warm glowing arched doorway & window in evening mode!
            drawCircle(Color(0xFF6B4E34), bw * 0.22f, Offset(cx - bw * 0.46f, cy - bh * 0.14f))
            drawRoundRect(
                color = if (isEvening) Color(0xFFFFD978) else Color(0xFF83C5D4),
                topLeft = Offset(cx + bw * 0.28f, cy - bh * 0.56f),
                size = Size(bw * 0.30f, bh * 0.28f),
                cornerRadius = CornerRadius(4f)
            )
            // Soft dome roof + finial
            drawCircle(accent, bw * 0.72f, Offset(cx, cy - bh * 0.92f))
            drawCircle(Color(0xFFF3C65F), bw * 0.12f, Offset(cx, cy - bh * 1.66f))
        }
        BuildingType.BAKERY_STALL -> {
            val bw = tileW * 0.42f
            val bh = tileH * 0.65f
            drawRect(Color(0xFF9C6D44), Offset(cx - bw * 0.85f, cy - bh * 0.7f), Size(bw * 1.7f, bh * 0.7f))
            drawPath(Path().apply {
                moveTo(cx - bw * 1.05f, cy - bh * 0.5f); lineTo(cx, cy - bh * 1.25f); lineTo(cx + bw * 1.05f, cy - bh * 0.5f); close()
            }, accent)
            drawCircle(Color(0xFFF3C65F), bw * 0.16f, Offset(cx - bw * 0.28f, cy - bh * 0.3f))
            drawCircle(Color(0xFFD88F3C), bw * 0.14f, Offset(cx + bw * 0.25f, cy - bh * 0.3f))
        }
        BuildingType.FRUIT_TREE -> {
            val sway = if (reducedMotion) 0f else sin(worldPhase * 1.6f + building.gridX) * 4f
            drawRect(Color(0xFF7D5636), Offset(cx - 5f, cy - tileH * 0.75f), Size(10f, tileH * 0.8f))
            drawCircle(accent.copy(green = (accent.green + 0.15f).coerceAtMost(0.85f)), tileW * 0.28f, Offset(cx + sway, cy - tileH * 0.9f))
            drawCircle(Color(0xFF6BA648), tileW * 0.20f, Offset(cx - 14f + sway * 0.8f, cy - tileH * 0.72f))
            drawCircle(Color(0xFF83C55E), tileW * 0.19f, Offset(cx + 14f + sway * 0.8f, cy - tileH * 0.72f))
        }
        BuildingType.FOUNTAIN, BuildingType.WATER_WELL -> {
            val ripple = if (reducedMotion) 0f else sin(worldPhase * 4.5f) * 2.5f
            drawOval(Color(0xFFE7DFCF), Offset(cx - tileW * 0.30f, cy - tileH * 0.28f), Size(tileW * 0.60f, tileH * 0.56f))
            drawOval(Color(0xFF5DC4D4), Offset(cx - tileW * 0.22f, cy - tileH * 0.20f), Size(tileW * 0.44f, tileH * 0.40f))
            drawCircle(Color.White.copy(alpha = 0.88f), 5f + ripple * 0.4f, Offset(cx, cy - tileH * 0.38f + ripple))
            drawCircle(accent, 4f, Offset(cx, cy - tileH * 0.56f))
        }
        BuildingType.GARDEN_BED, BuildingType.FLOWER_PATCH -> {
            drawOval(Color(0xFF9C7248), Offset(cx - tileW * 0.28f, cy - tileH * 0.22f), Size(tileW * 0.56f, tileH * 0.44f))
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
            if (isEvening) {
                drawCircle(Color(0x55FFE07D), 22f, Offset(cx, cy - tileH * 0.95f))
            }
            drawCircle(Color(0xFFF3C65F), 8f, Offset(cx, cy - tileH * 0.95f))
        }
        BuildingType.ANIMAL_SHELTER -> {
            drawRoundRect(Color(0xFFE7CEAA), Offset(cx - tileW * 0.25f, cy - tileH * 0.58f), Size(tileW * 0.50f, tileH * 0.58f), CornerRadius(10f))
            drawPath(Path().apply {
                moveTo(cx - tileW * 0.30f, cy - tileH * 0.52f); lineTo(cx, cy - tileH * 0.92f); lineTo(cx + tileW * 0.30f, cy - tileH * 0.52f); close()
            }, accent)
            drawCircle(Color(0xFF5A402A), 7f, Offset(cx, cy - tileH * 0.20f))
        }
    }
}
