package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DirectionsWalk
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.NightsStay
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Upgrade
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material.icons.rounded.ZoomIn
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
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.audio.SoundEffects
import com.example.data.AppLanguage
import com.example.data.AppScreen
import com.example.data.BuildingType
import com.example.data.CharacterConfig
import com.example.data.ChildProfile
import com.example.data.CropType
import com.example.data.GameCatalog
import com.example.data.LocalizedText
import com.example.data.NpcChoiceOption
import com.example.data.PlacedBuilding
import com.example.data.UiStrings
import com.example.data.WorldRegion
import com.example.ui.components.BuildingMiniatureIcon
import com.example.ui.components.CedarWoodIcon
import com.example.ui.components.CharacterAnimState
import com.example.ui.components.ClayBrickIcon
import com.example.ui.components.DinarCoinIcon
import com.example.ui.components.EmeraldSeedIcon
import com.example.ui.components.ExplorerStarIcon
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
import com.example.ui.theme.SkyDeep
import com.example.ui.theme.SkyPastel
import com.example.ui.theme.TurquoiseAccent
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.village.VillageEngine
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

private val buildingTints = listOf(
    Color(0xFF156E55), // Emerald
    Color(0xFF219690), // Turquoise
    Color(0xFFD79B2A), // Warm Gold
    Color(0xFFD85B45), // Coral
    Color(0xFF6F539A)  // Lapis Lavender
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
    val line: LocalizedText,
    val choices: List<NpcChoiceOption>
)

private val scriptedNpcs = listOf(
    VillageNpc(
        id = "npc_baker",
        name = LocalizedText("Baker Hakim", "Pak Hakim", "الخبّاز حكيم"),
        role = LocalizedText("Souq Baker", "Pembuat Roti", "خبّاز القرية"),
        gridX = 0.85f,
        gridY = 4.45f,
        config = CharacterConfig(
            skinIndex = 2, hairIndex = 0, expressionIndex = 0,
            outfitColorIndex = 2, outfitStyleIndex = 3, headwearIndex = 2,
            backpackIndex = 0, accessoryIndex = 0
        ),
        defaultAnim = CharacterAnimState.WAVE,
        badgeColor = Color(0xFFD79B2A),
        line = LocalizedText(
            "As-salamu alaykum! My oven just finished fresh flatbread. How should we share today's extra loaves?",
            "Assalamualaikum! Roti hangat baru masak. Bagaimana kita patut kongsi roti lebih hari ini?",
            "السلام عليكم! خرج الخبز الدافئ للتو. كيف نشارك الأرغفة الإضافية اليوم؟"
        ),
        choices = listOf(
            NpcChoiceOption(
                id = "share_elder",
                label = LocalizedText("Share with elders", "Kongsi bersama jiran", "نشاركها مع الجيران"),
                reply = LocalizedText(
                    "Beautiful choice! Sharing warms the whole village. Take these dinars for your builds!",
                    "Pilihan mulia! Berkongsi menghangatkan seluruh kampung. Ambil syiling ini!",
                    "اختيار رائع! المشاركة تنشر الدفء في القرية. خذ هذه العملات لبنائك!"
                ),
                bonusCoins = 12, bonusXp = 20
            ),
            NpcChoiceOption(
                id = "teach_recipe",
                label = LocalizedText("Learn fair weighing", "Belajar timbang adil", "أتعلم الوزن العادل"),
                reply = LocalizedText(
                    "Smart thinker! Honest scales build lasting trust in the Souq.",
                    "Bijak! Timbangan jujur membina kepercayaan di Pasar.",
                    "ذكي جدًا! الميزان الصادق يبني الثقة في السوق."
                ),
                bonusCoins = 8, bonusClay = 4, bonusXp = 22
            )
        )
    ),
    VillageNpc(
        id = "npc_aminah",
        name = LocalizedText("Auntie Aminah", "Mak Cik Aminah", "الخالة أمينة"),
        role = LocalizedText("Oasis Botanist", "Penjaga Taman", "حارسة الحديقة"),
        gridX = 4.65f,
        gridY = 3.70f,
        config = CharacterConfig(
            skinIndex = 3, hairIndex = 1, expressionIndex = 3,
            outfitColorIndex = 1, outfitStyleIndex = 1, headwearIndex = 1,
            backpackIndex = 0, accessoryIndex = 2
        ),
        defaultAnim = CharacterAnimState.WATER,
        badgeColor = Color(0xFF219690),
        line = LocalizedText(
            "Our stream feeds every olive tree and lotus pad. What shall we plant beside the canal next?",
            "Sungai kita menyuburkan pokok zaitun dan teratai. Apa yang patut kita tanam seterusnya?",
            "نهرنا يروي أشجار الزيتون والزهور. ماذا نزرع بجانب القناة الآن؟"
        ),
        choices = listOf(
            NpcChoiceOption(
                id = "plant_mint",
                label = LocalizedText("Fragrant mint", "Pudina wangi", "نعناع عطِر"),
                reply = LocalizedText(
                    "Mint keeps our garden cool and fresh! Here are extra seeds for your plots.",
                    "Pudina menyegarkan taman kita! Ini benih tambahan untuk batas kamu.",
                    "النعناع ينعش الحديقة! إليك بذورًا إضافية لأحواضك."
                ),
                bonusSeeds = 3, bonusXp = 18
            ),
            NpcChoiceOption(
                id = "plant_shade",
                label = LocalizedText("Shade for animals", "Teduhan haiwan", "ظل للحيوانات"),
                reply = LocalizedText(
                    "Miso, Safi, and Noor will love the cool shade! Kindness to creation brings joy.",
                    "Miso, Safi dan Noor pasti suka teduhan sejuk! Kasih sayang membawa rahmat.",
                    "ستسعد ميسو وصافي ونور بالظل البارد! الرفق بالحيوان جميل."
                ),
                bonusSeeds = 2, bonusCoins = 6, bonusXp = 22
            )
        )
    ),
    VillageNpc(
        id = "npc_tariq",
        name = LocalizedText("Scholar Tariq", "Cendekiawan Tariq", "العالِم طارق"),
        role = LocalizedText("Star Observer", "Ahli Astronomi", "راصد النجوم"),
        gridX = 1.15f,
        gridY = 1.25f,
        config = CharacterConfig(
            skinIndex = 1, hairIndex = 0, expressionIndex = 1,
            outfitColorIndex = 5, outfitStyleIndex = 1, headwearIndex = 2,
            backpackIndex = 0, accessoryIndex = 3
        ),
        defaultAnim = CharacterAnimState.IDLE,
        badgeColor = Color(0xFF2E6B8A),
        line = LocalizedText(
            "Watch the sun arc across the sky! Historically, scholars built brass astrolabes to measure time and stars.",
            "Lihat matahari melintasi langit! Cendekiawan silam membina astrolab untuk mengukur masa dan bintang.",
            "انظر إلى مسار الشمس! صنع العلماء قديمًا الأسطرلاب لقياس الوقت ومواقع النجوم."
        ),
        choices = listOf(
            NpcChoiceOption(
                id = "study_optics",
                label = LocalizedText("Ask about light", "Tanya tentang cahaya", "اسأل عن الضوء"),
                reply = LocalizedText(
                    "Ibn al-Haytham showed that light travels in straight lines and enters our eyes so we can see!",
                    "Ibn al-Haytham membuktikan cahaya bergerak lurus dan masuk ke mata supaya kita melihat!",
                    "أثبت ابن الهيثم أن الضوء يسير في خطوط مستقيمة ويدخل العين لنرى!"
                ),
                bonusCoins = 10, bonusXp = 25
            ),
            NpcChoiceOption(
                id = "study_clocks",
                label = LocalizedText("Ask about water clocks", "Tanya jam air", "اسأل عن ساعات الماء"),
                reply = LocalizedText(
                    "Al-Jazari designed clever water-powered clocks and fountains using gears and balance!",
                    "Al-Jazari mencipta jam air dan air pancut pintar menggunakan gear dan imbangan!",
                    "صمّم الجزري ساعات مائية ونافورات ذكية بالتروس والتوازن!"
                ),
                bonusClay = 5, bonusXp = 25
            )
        )
    ),
    VillageNpc(
        id = "npc_bilal",
        name = LocalizedText("Artisan Bilal", "Tukang Bilal", "الحرفي بلال"),
        role = LocalizedText("Tile Architect", "Arkitek Jubin", "مهندس الفسيفساء"),
        gridX = 4.55f,
        gridY = 1.15f,
        config = CharacterConfig(
            skinIndex = 4, hairIndex = 0, expressionIndex = 0,
            outfitColorIndex = 0, outfitStyleIndex = 2, headwearIndex = 3,
            backpackIndex = 1, accessoryIndex = 0
        ),
        defaultAnim = CharacterAnimState.CARE,
        badgeColor = Color(0xFFB8673D),
        line = LocalizedText(
            "Every courtyard arch starts with patient clay bricks and geometric harmony. Ready to upgrade a landmark?",
            "Setiap gerbang bermula dengan bata tanah liat dan geometri harmoni. Sedia naik taraf binaan?",
            "كل قوس جميل يبدأ بطوب الطين والتناسق الهندسي. هل أنت مستعد لتطوير معلم؟"
        ),
        choices = listOf(
            NpcChoiceOption(
                id = "collect_clay",
                label = LocalizedText("Craft mosaic clay", "Uli tanah liat", "تجهيز طين الفسيفساء"),
                reply = LocalizedText(
                    "Splendid! Take these glazed clay bricks to upgrade your Cozy Home or Library to Tier 2.",
                    "Hebat! Ambil bata tanah liat ini untuk menaik taraf Rumah atau Pustaka ke Tahap 2.",
                    "رائع! خذ طوب الطين المزجّج لتطوير بيتك أو مكتبتك إلى المستوى 2."
                ),
                bonusClay = 6, bonusXp = 20
            ),
            NpcChoiceOption(
                id = "design_arch",
                label = LocalizedText("Sketch an archway", "Lakar gerbang", "ارسم قوسًا"),
                reply = LocalizedText(
                    "Curved arches spread weight evenly so roofs stand strong for centuries!",
                    "Gerbang melengkung menyebarkan beban sekata supaya binaan kekal kukuh berabad lamanya!",
                    "الأقواس توزّع الوزن بالتساوي لتبقى المباني قوية لقرون!"
                ),
                bonusCoins = 8, bonusClay = 4, bonusXp = 20
            )
        )
    )
)

private enum class VillageDrawerTab {
    BUILD,
    FARM_ANIMALS,
    QUESTS
}

@Composable
fun VillageScreen(
    language: AppLanguage,
    profile: ChildProfile,
    reducedMotion: Boolean,
    sfxEnabled: Boolean = true,
    qualityMode: String = "high",
    onOpenCharacter: () -> Unit,
    onOpenInventor: () -> Unit,
    onPlaceBuilding: (gridX: Int, gridY: Int, type: BuildingType) -> Boolean,
    onUpgradeBuilding: (buildingId: String) -> Boolean = { false },
    onRecolorBuilding: (buildingId: String) -> Unit,
    onRemoveBuilding: (buildingId: String) -> Unit,
    onCycleTheme: () -> Unit,
    onToggleAutoCycle: () -> Unit = {},
    onToggleQuality: () -> Unit = {},
    onNpcChoice: (npcId: String, choice: NpcChoiceOption) -> Unit = { _, _ -> },
    onPlantPlot: (index: Int, crop: CropType) -> Unit,
    onWaterPlot: (index: Int) -> Unit,
    onHarvestPlot: (index: Int) -> Unit,
    onCareAnimal: (animalId: String) -> Unit,
    onOpenMiniGames: () -> Unit,
    onOpenSpecificGame: (AppScreen) -> Unit = { onOpenMiniGames() },
    modifier: Modifier = Modifier
) {
    val highQuality = qualityMode != "smooth"
    var exploreMode by remember { mutableStateOf(true) }
    var selectedType by remember { mutableStateOf(BuildingType.FLOWER_PATCH) }
    var selectedTile by remember { mutableStateOf(Pair(2, 2)) }
    var selectedCrop by remember { mutableStateOf(CropType.TOMATO) }
    var activeDrawer by remember { mutableStateOf(VillageDrawerTab.BUILD) }

    // Continuous 6x6 isometric oasis state
    var playerX by remember { mutableFloatStateOf(2.55f) }
    var playerY by remember { mutableFloatStateOf(3.55f) }
    var targetX by remember { mutableFloatStateOf(2.55f) }
    var targetY by remember { mutableFloatStateOf(3.55f) }
    var facingRight by remember { mutableStateOf(true) }
    var playerAnim by remember { mutableStateOf(CharacterAnimState.IDLE) }
    var emoteTimer by remember { mutableFloatStateOf(0f) }
    var worldPhase by remember { mutableFloatStateOf(0f) }
    var footstepAcc by remember { mutableFloatStateOf(0f) }

    // Continuous 24h Day-Night time state
    var localDayTime by remember(profile.dayTimeNormalized) { mutableFloatStateOf(profile.dayTimeNormalized) }

    // Smooth follow-camera + user pan & zoom state
    var cameraPanX by remember { mutableFloatStateOf(0f) }
    var cameraPanY by remember { mutableFloatStateOf(0f) }
    var cameraZoom by remember { mutableFloatStateOf(1.0f) }
    var followPlayer by remember { mutableStateOf(true) }
    var canvasWidthPx by remember { mutableFloatStateOf(900f) }
    var canvasHeightPx by remember { mutableFloatStateOf(900f) }

    // Zero-GC particle pool
    val particlePool = remember { VillageEngine.ParticlePool(56) }

    // Interactive NPC dialogue & choice state
    var activeNpcDialogue by remember { mutableStateOf<VillageNpc?>(null) }
    var npcChoiceReply by remember { mutableStateOf<String?>(null) }
    var pendingAnimalCareId by remember { mutableStateOf<String?>(null) }
    var pendingNpcWave by remember { mutableStateOf(false) }

    // High-efficiency 60 FPS simulation loop
    LaunchedEffect(reducedMotion, profile.autoDayCycle, highQuality, sfxEnabled, profile.buildings) {
        var lastNanos = 0L
        while (true) {
            withFrameNanos { nanos ->
                val rawDt = if (lastNanos == 0L) 0.016f else (nanos - lastNanos) / 1_000_000_000f
                lastNanos = nanos
                val dt = rawDt.coerceIn(0f, 0.05f)

                if (!reducedMotion) {
                    worldPhase += dt
                    if (profile.autoDayCycle) {
                        // Gentle 95-second full oasis day-night cycle
                        localDayTime = (localDayTime + dt / 95f) % 1f
                    }
                    val atmoNow = VillageEngine.computeAtmosphere(localDayTime)
                    particlePool.update(dt, canvasWidthPx, canvasHeightPx, atmoNow.isNight, highQuality)
                }

                // Collision-aware smooth walking
                val dx = targetX - playerX
                val dy = targetY - playerY
                val dist = hypot(dx, dy)
                if (dist > 0.06f) {
                    val (nx, ny) = VillageEngine.stepCharacterWithCollision(
                        curX = playerX,
                        curY = playerY,
                        targetX = targetX,
                        targetY = targetY,
                        dt = dt,
                        buildings = profile.buildings
                    )
                    val moveDx = nx - playerX
                    val moveDy = ny - playerY
                    playerX = nx
                    playerY = ny
                    val isoDx = moveDx - moveDy
                    if (isoDx > 0.004f) facingRight = true
                    else if (isoDx < -0.004f) facingRight = false
                    playerAnim = CharacterAnimState.WALK

                    footstepAcc += dt
                    if (footstepAcc >= 0.34f) {
                        footstepAcc = 0f
                        SoundEffects.playFootstep(sfxEnabled)
                    }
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
                        activeNpcDialogue?.let { npc -> facingRight = npc.gridX >= playerX }
                        playerAnim = CharacterAnimState.WAVE
                        emoteTimer = 2.2f
                    } else if (emoteTimer > 0f) {
                        emoteTimer -= dt
                        if (emoteTimer <= 0f) playerAnim = CharacterAnimState.IDLE
                    } else if (playerAnim == CharacterAnimState.WALK) {
                        playerAnim = CharacterAnimState.IDLE
                    }
                }

                // Smooth camera follow lerp when active
                if (followPlayer && !reducedMotion) {
                    val desiredPanX = -((playerX - playerY) * 14f)
                    val desiredPanY = -(((playerX + playerY) - 5.5f) * 10f)
                    val lerpF = (dt * 3.8f).coerceAtMost(1f)
                    cameraPanX += (desiredPanX - cameraPanX) * lerpF
                    cameraPanY += (desiredPanY - cameraPanY) * lerpF
                }
            }
        }
    }

    val atmosphere = VillageEngine.computeAtmosphere(localDayTime)
    val existingOnTile = profile.buildings.firstOrNull { it.gridX == selectedTile.first && it.gridY == selectedTile.second }
    val activeQuest = remember(profile.completedQuests) {
        GameCatalog.storyQuests.firstOrNull { !profile.completedQuests.contains(it.id) }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamCanvas)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        ResourceHudBar(
            childName = profile.name,
            character = profile.character,
            resources = profile.resources,
            reducedMotion = reducedMotion,
            onOpenCharacter = onOpenCharacter
        )

        // Active Chapter Quest Tracker Banner (compact non-intrusive game ribbon)
        if (activeQuest != null) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { activeDrawer = VillageDrawerTab.QUESTS }
                    .testTag("active_quest_banner"),
                shape = RoundedCornerShape(18.dp),
                color = EmeraldDeep,
                border = BorderStroke(1.2.dp, GoldWarm.copy(alpha = 0.65f)),
                shadowElevation = 3.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ExplorerStarIcon(size = 20.dp)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${LocalizedText("Chapter", "Bab", "الفصل").get(language)} ${activeQuest.chapter} · ${activeQuest.title.get(language)}",
                            style = MaterialTheme.typography.labelLarge,
                            color = GoldSoft,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = activeQuest.summary.get(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = CreamSurface.copy(alpha = 0.90f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Text(
                        text = "+${activeQuest.rewardXp} XP",
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldSoft,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // DOMINANT 6x6 LIVING ISOMETRIC OASIS CANVAS
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CreamSurface,
            border = BorderStroke(1.5.dp, GoldWarm.copy(alpha = 0.45f)),
            shadowElevation = 6.dp
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(500.dp)
                        .background(Brush.verticalGradient(listOf(atmosphere.skyTop, atmosphere.skyMid, atmosphere.meadow.copy(alpha = 0.35f))))
                        .pointerInput(Unit) {
                            detectDragGestures { change, dragAmount ->
                                change.consume()
                                followPlayer = false
                                cameraPanX = (cameraPanX + dragAmount.x).coerceIn(-160f, 160f)
                                cameraPanY = (cameraPanY + dragAmount.y).coerceIn(-130f, 130f)
                            }
                        }
                        .pointerInput(profile.buildings, selectedType, exploreMode, cameraPanX, cameraPanY, cameraZoom) {
                            detectTapGestures { offset ->
                                val w = size.width.toFloat()
                                val h = size.height.toFloat()
                                val tileW = ((w * 0.148f).coerceIn(58f, 108f)) * cameraZoom
                                val tileH = tileW * 0.50f
                                val originX = w / 2f + cameraPanX
                                val originY = h * 0.25f + cameraPanY

                                val dx = offset.x - originX
                                val dy = offset.y - originY
                                val rawGx = (dx / (tileW / 2f) + dy / (tileH / 2f)) / 2f
                                val rawGy = (dy / (tileH / 2f) - dx / (tileW / 2f)) / 2f
                                val gx = rawGx.toInt()
                                val gy = rawGy.toInt()

                                if (exploreMode) {
                                    // 1. Check scripted NPCs
                                    val tappedNpc = scriptedNpcs.firstOrNull { npc ->
                                        hypot(rawGx - npc.gridX, rawGy - npc.gridY) < 0.65f
                                    }
                                    if (tappedNpc != null) {
                                        val (wx, wy) = VillageEngine.resolveWalkableTarget(tappedNpc.gridX + 0.5f, tappedNpc.gridY + 0.2f, profile.buildings)
                                        targetX = wx
                                        targetY = wy
                                        activeNpcDialogue = tappedNpc
                                        npcChoiceReply = null
                                        pendingAnimalCareId = null
                                        pendingNpcWave = true
                                        return@detectTapGestures
                                    }

                                    // 2. Check all 3 roaming village animals
                                    val animalHit = listOf("cat", "bird", "goat").firstOrNull { id ->
                                        val pos = animalIsoPosition(id, worldPhase, reducedMotion)
                                        hypot(rawGx - pos.first, rawGy - pos.second) < 0.62f
                                    }
                                    if (animalHit != null) {
                                        val pos = animalIsoPosition(animalHit, worldPhase, reducedMotion)
                                        val (wx, wy) = VillageEngine.resolveWalkableTarget(pos.first - 0.35f, pos.second, profile.buildings)
                                        targetX = wx
                                        targetY = wy
                                        pendingAnimalCareId = animalHit
                                        pendingNpcWave = false
                                        activeNpcDialogue = null
                                        particlePool.spawnBurst(offset.x, offset.y, VillageEngine.ParticleKind.BURST_STAR, 8)
                                        return@detectTapGestures
                                    }

                                    // 3. Free walkable tap-to-move with collision avoidance
                                    val (wx, wy) = VillageEngine.resolveWalkableTarget(rawGx, rawGy, profile.buildings)
                                    targetX = wx
                                    targetY = wy
                                    activeNpcDialogue = null
                                    npcChoiceReply = null
                                    pendingAnimalCareId = null
                                    pendingNpcWave = false
                                    if (gx in 0 until VillageEngine.GRID_SIZE && gy in 0 until VillageEngine.GRID_SIZE) {
                                        selectedTile = Pair(gx, gy)
                                    }
                                } else {
                                    if (gx in 0 until VillageEngine.GRID_SIZE && gy in 0 until VillageEngine.GRID_SIZE) {
                                        selectedTile = Pair(gx, gy)
                                        val occupied = profile.buildings.any { it.gridX == gx && it.gridY == gy }
                                        if (!occupied) {
                                            val placed = onPlaceBuilding(gx, gy, selectedType)
                                            if (placed) {
                                                val (wx, wy) = VillageEngine.resolveWalkableTarget(gx + 0.5f, gy + 1.05f, profile.buildings)
                                                targetX = wx
                                                targetY = wy
                                                playerAnim = CharacterAnimState.CELEBRATE
                                                emoteTimer = 1.8f
                                                particlePool.spawnBurst(offset.x, offset.y, VillageEngine.ParticleKind.BUILD_DUST, 14)
                                                particlePool.spawnBurst(offset.x, offset.y - 20f, VillageEngine.ParticleKind.BURST_STAR, 8)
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
                        canvasWidthPx = w
                        canvasHeightPx = h

                        val tileW = ((w * 0.148f).coerceIn(58f, 108f)) * cameraZoom
                        val tileH = tileW * 0.50f
                        val originX = w / 2f + cameraPanX
                        val originY = h * 0.25f + cameraPanY
                        val charHeight = (tileW * 0.96f).coerceIn(68f, 104f)

                        // 1. Twinkling Stars at Night
                        if (atmosphere.starAlpha > 0.02f) {
                            val starPositions = listOf(
                                0.12f to 0.10f, 0.24f to 0.16f, 0.36f to 0.08f, 0.51f to 0.14f,
                                0.64f to 0.09f, 0.77f to 0.17f, 0.89f to 0.11f, 0.19f to 0.22f,
                                0.43f to 0.19f, 0.72f to 0.23f, 0.92f to 0.22f, 0.08f to 0.19f
                            )
                            starPositions.forEachIndexed { idx, (sx, sy) ->
                                val twinkle = if (reducedMotion) 1f else 0.55f + 0.45f * sin(worldPhase * 2.4f + idx * 1.3f)
                                drawCircle(
                                    color = Color(0xFFFFF8D6).copy(alpha = atmosphere.starAlpha * twinkle),
                                    radius = if (idx % 3 == 0) 2.6f else 1.7f,
                                    center = Offset(w * sx, h * sy)
                                )
                            }
                        }

                        // 2. Arcing Sun or Golden Crescent Moon
                        val arcAngle = atmosphere.sunProgress * PI
                        val celestialX = w * (0.14f + 0.72f * atmosphere.sunProgress)
                        val celestialY = h * (0.28f - sin(arcAngle).toFloat() * 0.16f)
                        if (atmosphere.isNight) {
                            val moonCenter = Offset(w * 0.82f, h * 0.16f)
                            drawCircle(Color(0x38FFE08A), 46f, moonCenter)
                            drawCircle(Color(0xFFFBE6A2), 20f, moonCenter)
                            drawCircle(atmosphere.skyTop, 17f, Offset(moonCenter.x - 7f, moonCenter.y - 4f))
                        } else {
                            drawCircle(Color(0x30F9D882), 54f, Offset(celestialX, celestialY))
                            drawCircle(Color(0x66FFE49E), 32f, Offset(celestialX, celestialY))
                            drawCircle(Color(0xFFFFF2C2), 19f, Offset(celestialX, celestialY))
                        }

                        // 3. Soft Drifting Clouds & Soaring Birds
                        val drift = if (reducedMotion) 0f else sin(worldPhase * 0.16f) * 24f
                        val cloudCol = if (atmosphere.isNight) Color(0x38FFE4B8) else Color(0xD2FFF9EC)
                        drawCloud(Offset(w * 0.18f + drift, h * 0.15f), 25f, cloudCol)
                        drawCloud(Offset(w * 0.68f - drift * 0.8f, h * 0.12f), 20f, cloudCol)
                        if (!atmosphere.isNight) {
                            val birdShift = if (reducedMotion) 0f else sin(worldPhase * 0.7f) * 18f
                            val wingBob = if (reducedMotion) 0f else sin(worldPhase * 5.8f) * 3f
                            drawBird(Offset(w * 0.35f + birdShift, h * 0.20f), 7f, wingBob, Color(0xFF457A6B))
                            drawBird(Offset(w * 0.44f + birdShift * 0.75f, h * 0.17f), 5.5f, -wingBob * 0.8f, Color(0xFF5A8D7D))
                        }

                        // 4. Parallax Distant Hills & Silhouette Minarets on Horizon
                        drawPath(
                            Path().apply {
                                moveTo(0f, h * 0.54f)
                                quadraticTo(w * 0.24f, h * 0.28f, w * 0.52f, h * 0.42f)
                                quadraticTo(w * 0.80f, h * 0.24f, w, h * 0.46f)
                                lineTo(w, h); lineTo(0f, h); close()
                            },
                            atmosphere.hillBack.copy(alpha = 0.76f)
                        )
                        drawPath(
                            Path().apply {
                                moveTo(0f, h * 0.64f)
                                quadraticTo(w * 0.32f, h * 0.42f, w * 0.64f, h * 0.54f)
                                quadraticTo(w * 0.86f, h * 0.38f, w, h * 0.58f)
                                lineTo(w, h); lineTo(0f, h); close()
                            },
                            atmosphere.hillFront.copy(alpha = 0.66f)
                        )

                        // 5. 6x6 Oasis Island Plinth with Layered Sandstone Cliff Strata
                        val g = VillageEngine.GRID_SIZE.toFloat()
                        val islandDepth = 34f * cameraZoom
                        val leftCorner = Offset(originX - tileW * (g / 2f + 0.12f), originY + tileH * (g / 2f))
                        val bottomCorner = Offset(originX, originY + tileH * (g + 0.12f))
                        val rightCorner = Offset(originX + tileW * (g / 2f + 0.12f), originY + tileH * (g / 2f))

                        drawPath(
                            Path().apply {
                                moveTo(leftCorner.x, leftCorner.y); lineTo(bottomCorner.x, bottomCorner.y)
                                lineTo(bottomCorner.x, bottomCorner.y + islandDepth); lineTo(leftCorner.x, leftCorner.y + islandDepth); close()
                            },
                            Color(0xFFC49762)
                        )
                        drawPath(
                            Path().apply {
                                moveTo(rightCorner.x, rightCorner.y); lineTo(bottomCorner.x, bottomCorner.y)
                                lineTo(bottomCorner.x, bottomCorner.y + islandDepth); lineTo(rightCorner.x, rightCorner.y + islandDepth); close()
                            },
                            Color(0xFF936A3E)
                        )
                        drawLine(Color(0xFF6DA150), leftCorner, bottomCorner, strokeWidth = 6f, cap = StrokeCap.Round)
                        drawLine(Color(0xFF5A8A40), bottomCorner, rightCorner, strokeWidth = 6f, cap = StrokeCap.Round)

                        // 6. 6x6 Isometric Diamond Tiles with Zellige Courtyard, Cobblestone Paths & Wildflowers
                        for (gx in 0 until VillageEngine.GRID_SIZE) {
                            for (gy in 0 until VillageEngine.GRID_SIZE) {
                                val cx = originX + (gx - gy) * (tileW / 2f)
                                val cy = originY + (gx + gy) * (tileH / 2f)
                                val isSelected = selectedTile.first == gx && selectedTile.second == gy
                                val hasBuilding = profile.buildings.any { it.gridX == gx && it.gridY == gy }
                                val isCourtyard = gx == 2 && gy == 3
                                val isPath = (gx == 2 && gy in 1..5) || (gy == 3 && gx in 0..5)
                                val altGrass = (gx + gy) % 2 == 0
                                val fill = when {
                                    isCourtyard -> Color(0xFFF5E6C8)
                                    isPath -> Color(0xFFECD8B7)
                                    altGrass -> atmosphere.meadow
                                    else -> atmosphere.meadow.copy(red = (atmosphere.meadow.red - 0.045f).coerceAtLeast(0f))
                                }
                                drawIsoDiamond(cx, cy, tileW, tileH, fill, isSelected && (!exploreMode || hasBuilding))

                                if (isCourtyard) {
                                    // Rub el Hizb turquoise & gold mosaic courtyard center
                                    drawIsoDiamond(cx, cy + tileH * 0.16f, tileW * 0.68f, tileH * 0.68f, Color(0xFF219690), false)
                                    drawIsoDiamond(cx, cy + tileH * 0.28f, tileW * 0.44f, tileH * 0.44f, Color(0xFFF8EFDA), false)
                                    drawCircle(Color(0xFFD79B2A), tileH * 0.12f, Offset(cx, cy + tileH / 2f))
                                } else if (isPath) {
                                    drawOval(Color(0x45B09166), Offset(cx - 10f, cy + tileH * 0.30f), Size(14f, 7f))
                                    drawOval(Color(0x38B09166), Offset(cx + 3f, cy + tileH * 0.50f), Size(12f, 6f))
                                } else if (!hasBuilding) {
                                    when ((gx * 3 + gy) % 4) {
                                        0 -> {
                                            drawCircle(Color(0xFFE77F93), 2.8f, Offset(cx - 8f, cy + tileH * 0.44f))
                                            drawCircle(Color(0xFFF9DC7A), 2.4f, Offset(cx + 9f, cy + tileH * 0.58f))
                                        }
                                        1 -> drawCircle(Color(0xFF9F84C9), 2.6f, Offset(cx - 5f, cy + tileH * 0.50f))
                                        else -> drawCircle(Color(0xFFFFF9E6), 2.2f, Offset(cx + 4f, cy + tileH * 0.46f))
                                    }
                                }
                            }
                        }

                        // 7. Animated Turquoise Oasis Canal, Lily Pads, Ripples & Arched Timber Bridge
                        val shimmer = if (reducedMotion) 0f else sin(worldPhase * 3.2f) * 3.2f
                        val streamPath = Path().apply {
                            moveTo(originX - tileW * 1.45f, originY + tileH * 0.95f)
                            quadraticTo(originX + tileW * 0.20f + shimmer, originY + tileH * 2.55f, originX + tileW * 1.65f, originY + tileH * 4.45f)
                        }
                        drawPath(streamPath, Color(0xFF4BBAD0).copy(alpha = if (atmosphere.isNight) 0.56f else 0.78f), style = Stroke(width = 17f * cameraZoom, cap = StrokeCap.Round))
                        drawPath(streamPath, Color(0xFFE6FAFC).copy(alpha = 0.50f), style = Stroke(width = 3.5f * cameraZoom, cap = StrokeCap.Round))
                        // Animated water sparkle dots
                        for (sIdx in 0..3) {
                            val sp = ((worldPhase * 0.25f + sIdx * 0.25f) % 1f)
                            val sx = originX - tileW * 1.2f + tileW * 2.6f * sp
                            val sy = originY + tileH * (1.2f + 3.0f * sp)
                            drawCircle(Color.White.copy(alpha = 0.72f * (1f - abs(sp - 0.5f) * 2f)), 2.5f, Offset(sx, sy))
                        }
                        // Lily pad + pink lotus
                        val padC = Offset(originX - tileW * 0.35f, originY + tileH * 1.92f)
                        drawOval(Color(0xFF589C62), Offset(padC.x - 8f, padC.y - 4f), Size(16f, 8f))
                        drawCircle(Color(0xFFF39CB0), 3.0f, Offset(padC.x + 1f, padC.y - 2f))
                        // Arched footbridge
                        val bx = originX + tileW * 0.42f
                        val by = originY + tileH * 2.95f
                        drawRoundRect(Color(0xFF9E6B42), Offset(bx - 16f, by - 7f), Size(32f, 12f), CornerRadius(4f))
                        drawLine(Color(0xFF714828), Offset(bx - 15f, by - 10f), Offset(bx + 15f, by - 10f), strokeWidth = 2.6f, cap = StrokeCap.Round)
                        drawLine(Color(0xFF714828), Offset(bx - 15f, by + 3f), Offset(bx + 15f, by + 3f), strokeWidth = 2.6f, cap = StrokeCap.Round)

                        // 8. Walk-target ripple ring
                        val walkDist = hypot(targetX - playerX, targetY - playerY)
                        if (walkDist > 0.08f) {
                            val tx = originX + (targetX - targetY) * (tileW / 2f)
                            val ty = originY + (targetX + targetY) * (tileH / 2f) + tileH * 0.35f
                            val ringR = 11f + (sin(worldPhase * 8f) + 1f) * 4.5f
                            drawOval(
                                color = Color(0xFFF3C65F).copy(alpha = 0.88f),
                                topLeft = Offset(tx - ringR, ty - ringR * 0.5f),
                                size = Size(ringR * 2f, ringR),
                                style = Stroke(width = 3f)
                            )
                        }

                        // 9. Painter's-Order Depth Sorted Drawables: Buildings + 4 NPCs + 3 Animals + Player
                        data class DepthDrawable(val depth: Float, val draw: DrawScope.() -> Unit)
                        val drawList = mutableListOf<DepthDrawable>()

                        profile.buildings.forEach { b ->
                            val cx = originX + (b.gridX - b.gridY) * (tileW / 2f)
                            val cy = originY + (b.gridX + b.gridY) * (tileH / 2f)
                            drawList.add(
                                DepthDrawable(depth = b.gridX + b.gridY + 0.55f) {
                                    drawIsoBuilding4(cx, cy + tileH / 2f, tileW, tileH, b, worldPhase, atmosphere, reducedMotion)
                                }
                            )
                        }

                        // 4 Scripted NPCs with floating quest indicators
                        scriptedNpcs.forEach { npc ->
                            val nx = originX + (npc.gridX - npc.gridY) * (tileW / 2f)
                            val ny = originY + (npc.gridX + npc.gridY) * (tileH / 2f) + tileH * 0.45f
                            val talked = profile.npcChoices.containsKey(npc.id)
                            drawList.add(
                                DepthDrawable(depth = npc.gridX + npc.gridY) {
                                    drawStylizedCharacter(
                                        config = npc.config,
                                        centerX = nx,
                                        feetY = ny,
                                        heightPx = charHeight * 0.88f,
                                        animState = if (reducedMotion) CharacterAnimState.IDLE else npc.defaultAnim,
                                        phase = worldPhase + npc.id.length * 0.7f,
                                        facingRight = npc.gridX < 3f,
                                        showGroundShadow = true,
                                        drawRoleBadgeColor = npc.badgeColor
                                    )
                                    // Floating golden quest marker (!) above unvisited NPCs
                                    if (!talked) {
                                        val bob = if (reducedMotion) 0f else sin(worldPhase * 4.5f) * 3.5f
                                        val my = ny - charHeight * 1.02f + bob
                                        drawCircle(Color(0xFFF3C65F), 9f, Offset(nx, my))
                                        drawCircle(EmeraldDeep, 9f, Offset(nx, my), style = Stroke(width = 2f))
                                        drawLine(EmeraldDeep, Offset(nx, my - 4.2f), Offset(nx, my + 0.8f), strokeWidth = 2.4f, cap = StrokeCap.Round)
                                        drawCircle(EmeraldDeep, 1.4f, Offset(nx, my + 4.0f))
                                    }
                                }
                            )
                        }

                        // All 3 living village animals (Miso the Kitten, Safi the Sparrow, Noor the Kid Goat)
                        listOf("cat", "bird", "goat").forEach { animalId ->
                            val pos = animalIsoPosition(animalId, worldPhase, reducedMotion)
                            val sx = originX + (pos.first - pos.second) * (tileW / 2f)
                            val sy = originY + (pos.first + pos.second) * (tileH / 2f) + tileH * 0.42f
                            drawList.add(
                                DepthDrawable(depth = pos.first + pos.second) {
                                    drawVillageAnimal4(
                                        animalId = animalId,
                                        center = Offset(sx, sy),
                                        isHappy = profile.caredAnimals.contains(animalId),
                                        phase = worldPhase,
                                        reducedMotion = reducedMotion
                                    )
                                }
                            )
                        }

                        // Player customized articulated explorer
                        val px = originX + (playerX - playerY) * (tileW / 2f)
                        val py = originY + (playerX + playerY) * (tileH / 2f) + tileH * 0.45f
                        drawList.add(
                            DepthDrawable(depth = playerX + playerY) {
                                drawOval(
                                    color = Color(0x4AF3C65F),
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

                        // 10. Atmospheric Particles (Sun Motes, Falling Petals, Night Fireflies, Build Puffs, Stars)
                        for (p in particlePool.particles) {
                            if (!p.active) continue
                            val ratio = (p.life / p.maxLife).coerceIn(0f, 1f)
                            val alpha = sin(ratio * PI).toFloat().coerceIn(0f, 1f)
                            when (p.kind) {
                                VillageEngine.ParticleKind.FIREFLY -> {
                                    drawCircle(Color(0x55F9E47A).copy(alpha = alpha * 0.6f), p.size * 2.5f, Offset(p.x, p.y))
                                    drawCircle(Color(0xFFFFF8B8).copy(alpha = alpha), p.size * 0.85f, Offset(p.x, p.y))
                                }
                                VillageEngine.ParticleKind.SUN_MOTE -> {
                                    drawCircle(Color(0xFFFFF6CE).copy(alpha = alpha * 0.65f), p.size, Offset(p.x, p.y))
                                }
                                VillageEngine.ParticleKind.PETAL -> {
                                    drawOval(Color(0xFFF6B4C2).copy(alpha = alpha * 0.8f), Offset(p.x, p.y), Size(p.size * 1.5f, p.size * 0.9f))
                                }
                                VillageEngine.ParticleKind.BUILD_DUST -> {
                                    drawCircle(Color(0xFFEBD9BC).copy(alpha = alpha * 0.7f), p.size * (1f + ratio * 0.8f), Offset(p.x, p.y))
                                }
                                VillageEngine.ParticleKind.BURST_STAR -> {
                                    drawCircle(Color(0xFFF3C65F).copy(alpha = alpha), p.size * 0.9f, Offset(p.x, p.y))
                                }
                            }
                        }
                    }

                    // Top Floating Game Bar: Time-of-Day Chip + Walk/Build Toggle + Day/Night & Quality Controls
                    Row(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier
                                .weight(1f, fill = false)
                                .padding(end = 6.dp)
                                .clickable(onClick = onToggleAutoCycle),
                            shape = RoundedCornerShape(999.dp),
                            color = EmeraldDeep.copy(alpha = 0.88f),
                            border = BorderStroke(1.dp, GoldWarm.copy(alpha = 0.45f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    if (atmosphere.isNight) Icons.Rounded.NightsStay else Icons.Rounded.WbSunny,
                                    contentDescription = null,
                                    tint = GoldSoft,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = "${atmosphere.phaseLabel.get(language)} · ${GameCatalog.regionNames[WorldRegion.MY_VILLAGE]?.get(language)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = GoldSoft,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(5.dp), verticalAlignment = Alignment.CenterVertically) {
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
                                    .size(44.dp)
                                    .clickable(onClick = onCycleTheme)
                                    .testTag("village_theme_toggle"),
                                shape = CircleShape,
                                color = CreamSurface.copy(alpha = 0.92f),
                                border = BorderStroke(1.dp, CreamBorder)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        if (atmosphere.isNight) Icons.Rounded.NightsStay else Icons.Rounded.WbSunny,
                                        contentDescription = LocalizedText("Change time of day", "Tukar waktu siang/malam", "تغيير وقت اليوم").get(language),
                                        tint = if (atmosphere.isNight) Color(0xFF4A6FA5) else GoldWarm,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }

                    // Bottom-Start Camera & Quality Controls (Zoom, Re-center, Quality Mode)
                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(start = 10.dp, bottom = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        FloatingHudIconBtn(
                            icon = Icons.Rounded.ZoomIn,
                            desc = "Zoom",
                            active = cameraZoom > 1.05f,
                            tag = "camera_zoom_btn"
                        ) {
                            cameraZoom = if (cameraZoom > 1.05f) 1.0f else 1.24f
                        }
                        FloatingHudIconBtn(
                            icon = Icons.Rounded.MyLocation,
                            desc = "Center camera",
                            active = followPlayer,
                            tag = "camera_center_btn"
                        ) {
                            followPlayer = true
                            cameraPanX = 0f
                            cameraPanY = 0f
                        }
                        FloatingHudIconBtn(
                            icon = Icons.Rounded.Speed,
                            desc = if (highQuality) "60 FPS High FX" else "Battery Saver Mode",
                            active = highQuality,
                            tag = "quality_mode_btn",
                            onClick = onToggleQuality
                        )
                    }

                    // Bottom-End Emote Pills (custom vector badges, zero emoji dependence)
                    androidx.compose.animation.AnimatedVisibility(
                        visible = activeNpcDialogue == null,
                        enter = fadeIn(),
                        exit = fadeOut(),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(end = 10.dp, bottom = 10.dp)
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                            EmotePillBtn(LocalizedText("Wave", "Lambai", "تحية").get(language), EmeraldPrimary, "emote_wave_btn") {
                                playerAnim = CharacterAnimState.WAVE
                                emoteTimer = 2.0f
                            }
                            EmotePillBtn(LocalizedText("Water", "Siram", "سقي").get(language), TurquoiseAccent, "emote_water_btn") {
                                playerAnim = CharacterAnimState.WATER
                                emoteTimer = 2.2f
                            }
                            EmotePillBtn(LocalizedText("Cheer", "Ceria", "فرح").get(language), GoldWarm, "emote_cheer_btn") {
                                playerAnim = CharacterAnimState.CELEBRATE
                                emoteTimer = 2.0f
                            }
                        }
                    }

                    // Interactive Branching NPC Dialogue Overlay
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
                                shape = RoundedCornerShape(22.dp),
                                color = CreamSurface.copy(alpha = 0.97f),
                                border = BorderStroke(1.5.dp, npc.badgeColor),
                                shadowElevation = 8.dp,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "${npc.name.get(language)} · ${npc.role.get(language)}",
                                                style = MaterialTheme.typography.labelLarge,
                                                color = EmeraldDeep
                                            )
                                            Text(
                                                text = npcChoiceReply ?: npc.line.get(language),
                                                style = MaterialTheme.typography.bodySmall,
                                                color = InkDark
                                            )
                                        }
                                        IconButton(
                                            onClick = { activeNpcDialogue = null; npcChoiceReply = null },
                                            modifier = Modifier.testTag("npc_dialogue_close")
                                        ) {
                                            Icon(Icons.Rounded.Close, contentDescription = UiStrings.back(language), tint = InkMuted, modifier = Modifier.size(18.dp))
                                        }
                                    }
                                    if (npcChoiceReply == null) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            npc.choices.forEach { choice ->
                                                Button(
                                                    onClick = {
                                                        npcChoiceReply = choice.reply.get(language)
                                                        onNpcChoice(npc.id, choice)
                                                        playerAnim = CharacterAnimState.CELEBRATE
                                                        emoteTimer = 1.8f
                                                    },
                                                    shape = RoundedCornerShape(14.dp),
                                                    colors = ButtonDefaults.buttonColors(containerColor = npc.badgeColor),
                                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                                                    modifier = Modifier
                                                        .weight(1f)
                                                        .heightIn(min = 44.dp)
                                                        .testTag("npc_choice_${choice.id}")
                                                ) {
                                                    Text(
                                                        text = choice.label.get(language),
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = Color.White,
                                                        textAlign = TextAlign.Center,
                                                        maxLines = 2
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Selected Tile Action Bar (with Building Upgrade Tier 1->2->3 + Linked Mini-Game + Recolor + Remove)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CreamCardAlt)
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    if (existingOnTile != null) {
                        val bName = GameCatalog.buildingNames[existingOnTile.type]?.get(language) ?: ""
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            BuildingMiniatureIcon(type = existingOnTile.type, size = 34.dp)
                            Column {
                                Text(
                                    text = "$bName · T${existingOnTile.level}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = InkDark,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${UiStrings.selectedTile(language)} (${selectedTile.first + 1}, ${selectedTile.second + 1})",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkMuted
                                )
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                            if (existingOnTile.level < 3) {
                                Surface(
                                    modifier = Modifier
                                        .height(44.dp)
                                        .clickable {
                                            if (onUpgradeBuilding(existingOnTile.id)) {
                                                playerAnim = CharacterAnimState.CELEBRATE
                                                emoteTimer = 1.8f
                                            }
                                        }
                                        .testTag("tile_upgrade_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    color = GoldSoft,
                                    border = BorderStroke(1.2.dp, GoldWarm)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(Icons.Rounded.Upgrade, contentDescription = null, tint = EmeraldDeep, modifier = Modifier.size(18.dp))
                                        Text(
                                            text = LocalizedText("T${existingOnTile.level + 1}", "T${existingOnTile.level + 1}", "م${existingOnTile.level + 1}").get(language),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = EmeraldDeep,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                            val linkedGame = when (existingOnTile.type) {
                                BuildingType.BAKERY_STALL -> AppScreen.GAME_SOUQ to LocalizedText("Souq", "Pasar", "السوق")
                                BuildingType.GARDEN_BED, BuildingType.FLOWER_PATCH -> AppScreen.GAME_GARDEN to LocalizedText("Garden", "Taman", "الحديقة")
                                BuildingType.LIBRARY_NOOK, BuildingType.LANTERN_ARCH -> AppScreen.GAME_ARABIC to LocalizedText("Arabic", "Arab", "العربية")
                                else -> null
                            }
                            if (linkedGame != null) {
                                Surface(
                                    modifier = Modifier
                                        .height(44.dp)
                                        .clickable { onOpenSpecificGame(linkedGame.first) }
                                        .testTag("tile_play_linked_game"),
                                    shape = RoundedCornerShape(14.dp),
                                    color = TurquoiseSoft,
                                    border = BorderStroke(1.dp, TurquoiseAccent)
                                ) {
                                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 10.dp)) {
                                        Text(
                                            text = linkedGame.second.get(language),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = EmeraldDeep,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                            Surface(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clickable { onRecolorBuilding(existingOnTile.id) }
                                    .testTag("tile_recolor_button"),
                                shape = RoundedCornerShape(14.dp),
                                color = EmeraldSoft,
                                border = BorderStroke(1.dp, EmeraldPrimary.copy(alpha = 0.35f))
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Rounded.Palette, contentDescription = UiStrings.changeTint(language), tint = EmeraldDeep, modifier = Modifier.size(18.dp))
                                }
                            }
                            if (existingOnTile.type != BuildingType.HOME) {
                                Surface(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clickable { onRemoveBuilding(existingOnTile.id) }
                                        .testTag("tile_remove_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    color = Color(0xFFFCEBE7),
                                    border = BorderStroke(1.dp, CoralJoy.copy(alpha = 0.3f))
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(Icons.Rounded.DeleteOutline, contentDescription = UiStrings.removeTile(language), tint = CoralJoy, modifier = Modifier.size(18.dp))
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
                                    val (wx, wy) = VillageEngine.resolveWalkableTarget(selectedTile.first + 0.5f, selectedTile.second + 1.0f, profile.buildings)
                                    targetX = wx
                                    targetY = wy
                                    playerAnim = CharacterAnimState.CELEBRATE
                                    emoteTimer = 1.8f
                                }
                            },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                            modifier = Modifier.height(48.dp).testTag("place_building_button")
                        ) {
                            Text(UiStrings.placeHere(language), style = MaterialTheme.typography.labelSmall, color = Color.White)
                        }
                    }
                }
            }
        }

        // Quick Shortcuts Row
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            QuickGameShortcut(UiStrings.customizeHero(language), EmeraldSoft, EmeraldDeep, Modifier.weight(1f), onOpenCharacter, "open_character_pill")
            QuickGameShortcut(UiStrings.inventorLab(language), GoldSoft, InkDark, Modifier.weight(1f), onOpenInventor, "open_inventor_pill")
            QuickGameShortcut(UiStrings.navGames(language), TurquoiseSoft, EmeraldDeep, Modifier.weight(1f), onOpenMiniGames, "open_games_pill")
        }

        // Segmented Game Drawer Tabs (keeps village uncluttered like an AAA mobile world-builder)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            DrawerTabChip(
                selected = activeDrawer == VillageDrawerTab.BUILD,
                label = UiStrings.buildPaletteTitle(language),
                icon = Icons.Rounded.Build,
                modifier = Modifier.weight(1f),
                onClick = { activeDrawer = VillageDrawerTab.BUILD }
            )
            DrawerTabChip(
                selected = activeDrawer == VillageDrawerTab.FARM_ANIMALS,
                label = LocalizedText("Garden & Pets", "Kebun & Haiwan", "الحديقة والحيوان").get(language),
                icon = Icons.Rounded.Pets,
                modifier = Modifier.weight(1f),
                onClick = { activeDrawer = VillageDrawerTab.FARM_ANIMALS }
            )
            DrawerTabChip(
                selected = activeDrawer == VillageDrawerTab.QUESTS,
                label = LocalizedText("Quests (${profile.completedQuests.size}/5)", "Misi (${profile.completedQuests.size}/5)", "المهام (${profile.completedQuests.size}/5)").get(language),
                icon = Icons.Rounded.EmojiEvents,
                modifier = Modifier.weight(1f),
                onClick = { activeDrawer = VillageDrawerTab.QUESTS }
            )
        }

        when (activeDrawer) {
            VillageDrawerTab.BUILD -> {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(BuildingType.entries.filter { it != BuildingType.HOME }) { type ->
                        val active = selectedType == type
                        Surface(
                            modifier = Modifier
                                .width(132.dp)
                                .clickable {
                                    selectedType = type
                                    exploreMode = false
                                }
                                .testTag("build_item_${type.id}"),
                            shape = RoundedCornerShape(20.dp),
                            color = if (active) EmeraldSoft else CreamSurface,
                            border = BorderStroke(if (active) 2.dp else 1.dp, if (active) EmeraldPrimary else CreamBorder),
                            shadowElevation = if (active) 3.dp else 1.dp
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                BuildingMiniatureIcon(type = type, size = 42.dp)
                                Text(
                                    text = GameCatalog.buildingNames[type]?.get(language) ?: type.id,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = InkDark,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                        DinarCoinIcon(size = 13.dp)
                                        Text("${type.coinCost}", style = MaterialTheme.typography.labelSmall, color = InkMuted)
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                        CedarWoodIcon(size = 13.dp)
                                        Text("${type.woodCost}", style = MaterialTheme.typography.labelSmall, color = InkMuted)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            VillageDrawerTab.FARM_ANIMALS -> {
                // Garden Farming Plots
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = CreamSurface,
                    border = BorderStroke(1.dp, CreamBorder)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(UiStrings.farmTitle(language), style = MaterialTheme.typography.titleMedium, color = EmeraldDeep)
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                EmeraldSeedIcon(size = 16.dp)
                                Text("${profile.resources.seeds}", style = MaterialTheme.typography.labelLarge, color = EmeraldPrimary)
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CropType.entries.forEach { crop ->
                                val active = selectedCrop == crop
                                Surface(
                                    modifier = Modifier.height(44.dp).clickable { selectedCrop = crop },
                                    shape = RoundedCornerShape(999.dp),
                                    color = if (active) SageSoft else CreamCanvas,
                                    border = BorderStroke(1.5.dp, if (active) SageLeaf else CreamBorder)
                                ) {
                                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp)) {
                                        Text(
                                            text = GameCatalog.cropNames[crop]?.get(language) ?: crop.id,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = InkDark,
                                            fontWeight = if (active) FontWeight.Bold else FontWeight.Normal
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
                                        .height(94.dp)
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
                                    shape = RoundedCornerShape(16.dp),
                                    color = plotBg,
                                    border = BorderStroke(1.5.dp, if (plot.stage >= 3) GoldWarm else CreamBorder)
                                ) {
                                    Column(
                                        modifier = Modifier.fillMaxSize().padding(6.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Canvas(modifier = Modifier.size(34.dp)) {
                                            val w = size.width; val h = size.height
                                            drawRoundRect(Color(0xFF7B5434), Offset(w * 0.1f, h * 0.65f), Size(w * 0.8f, h * 0.28f), CornerRadius(6f))
                                            if (plot.stage >= 1) {
                                                drawLine(Color(0xFF3E8E4C), Offset(w * 0.5f, h * 0.66f), Offset(w * 0.5f, h * (0.48f - plot.stage * 0.1f)), strokeWidth = 3.5f, cap = StrokeCap.Round)
                                                drawCircle(Color(0xFF5FA84E), 5f + plot.stage * 2.2f, Offset(w * 0.5f, h * (0.44f - plot.stage * 0.08f)))
                                            }
                                            if (plot.stage >= 3) {
                                                val fruitCol = when (plot.cropType) {
                                                    CropType.TOMATO -> Color(0xFFD94A38)
                                                    CropType.SUNFLOWER -> Color(0xFFF3C65F)
                                                    CropType.DATE_SPROUT -> Color(0xFFA05B28)
                                                    else -> Color(0xFF219690)
                                                }
                                                drawCircle(fruitCol, 6f, Offset(w * 0.36f, h * 0.34f))
                                                drawCircle(fruitCol, 5.5f, Offset(w * 0.64f, h * 0.36f))
                                            }
                                        }
                                        Spacer(Modifier.height(4.dp))
                                        val action = when {
                                            plot.cropType == null -> UiStrings.plantSeed(language)
                                            plot.stage < 3 -> UiStrings.waterCrop(language)
                                            else -> UiStrings.harvestCrop(language)
                                        }
                                        Text(action, style = MaterialTheme.typography.labelSmall, color = InkDark, textAlign = TextAlign.Center, maxLines = 2)
                                    }
                                }
                            }
                        }
                    }
                }

                // Village Animals Care List
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = CreamSurface,
                    border = BorderStroke(1.dp, CreamBorder)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(UiStrings.animalsTitle(language), style = MaterialTheme.typography.titleMedium, color = EmeraldDeep)
                        GameCatalog.villageAnimals.forEach { animal ->
                            val cared = profile.caredAnimals.contains(animal.id)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (cared) EmeraldSoft else CreamCanvas)
                                    .border(1.dp, CreamBorder, RoundedCornerShape(16.dp))
                                    .padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(animal.name.get(language), style = MaterialTheme.typography.titleSmall, color = InkDark)
                                    Text(
                                        text = if (cared) UiStrings.caredFor(language)
                                        else LocalizedText("Would love fresh water", "Perlukan air bersih", "يحتاج إلى ماء نقي").get(language),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = InkMuted
                                    )
                                }
                                if (cared) {
                                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = EmeraldPrimary, modifier = Modifier.size(24.dp))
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
                                        modifier = Modifier.height(44.dp).testTag("care_animal_${animal.id}")
                                    ) {
                                        Text(UiStrings.giveWater(language), style = MaterialTheme.typography.labelSmall, color = TurquoiseAccent)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            VillageDrawerTab.QUESTS -> {
                // Story Chapters & Achievements
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = CreamSurface,
                    border = BorderStroke(1.dp, CreamBorder)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = LocalizedText("Oasis Story Chapters", "Bab Cerita Oasis", "فصول قصة الواحة").get(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = EmeraldDeep
                        )
                        GameCatalog.storyQuests.forEach { q ->
                            val done = profile.completedQuests.contains(q.id)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (done) EmeraldSoft else CreamCanvas)
                                    .border(1.dp, if (done) EmeraldPrimary else CreamBorder, RoundedCornerShape(16.dp))
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(CircleShape)
                                        .background(if (done) EmeraldPrimary else GoldSoft),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (done) {
                                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                                    } else {
                                        Text("${q.chapter}", style = MaterialTheme.typography.titleSmall, color = EmeraldDeep)
                                    }
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(q.title.get(language), style = MaterialTheme.typography.titleSmall, color = InkDark)
                                    Text(q.summary.get(language), style = MaterialTheme.typography.bodySmall, color = InkMuted)
                                }
                                Text("+${q.rewardXp} XP", style = MaterialTheme.typography.labelSmall, color = GoldWarm, fontWeight = FontWeight.Bold)
                            }
                        }

                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = LocalizedText(
                                "Milestones (${profile.resources.achievements.size}/${GameCatalog.achievements.size})",
                                "Pencapaian (${profile.resources.achievements.size}/${GameCatalog.achievements.size})",
                                "الإنجازات (${profile.resources.achievements.size}/${GameCatalog.achievements.size})"
                            ).get(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = EmeraldDeep
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(GameCatalog.achievements) { ach ->
                                val unlocked = profile.resources.achievements.contains(ach.id)
                                Surface(
                                    modifier = Modifier.width(156.dp),
                                    shape = RoundedCornerShape(18.dp),
                                    color = if (unlocked) Color(ach.accentHex).copy(alpha = 0.14f) else CreamCardAlt,
                                    border = BorderStroke(1.2.dp, if (unlocked) Color(ach.accentHex) else CreamBorder)
                                ) {
                                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            ExplorerStarIcon(size = 18.dp, tint = if (unlocked) Color(ach.accentHex) else InkMuted.copy(alpha = 0.35f))
                                            Text(
                                                text = ach.title.get(language),
                                                style = MaterialTheme.typography.labelLarge,
                                                color = if (unlocked) InkDark else InkMuted,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        Text(
                                            text = ach.description.get(language),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = InkMuted,
                                            maxLines = 2
                                        )
                                    }
                                }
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
            modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp)
        )
    }
}

private fun animalIsoPosition(id: String, phase: Float, reducedMotion: Boolean): Pair<Float, Float> {
    val sway = if (reducedMotion) 0f else 1f
    return when (id) {
        "cat" -> (3.35f + sin(phase * 0.55f) * 0.45f * sway) to (4.45f + sin(phase * 0.35f + 1f) * 0.28f * sway)
        "bird" -> (1.35f + sin(phase * 0.90f) * 0.30f * sway) to (2.75f + cos(phase * 0.70f) * 0.25f * sway)
        else -> (4.65f + sin(phase * 0.45f + 2f) * 0.35f * sway) to (2.65f + sin(phase * 0.32f) * 0.25f * sway)
    }
}

@Composable
private fun FloatingHudIconBtn(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    desc: String,
    active: Boolean,
    tag: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .size(44.dp)
            .clickable(onClick = onClick)
            .testTag(tag),
        shape = CircleShape,
        color = if (active) EmeraldDeep.copy(alpha = 0.90f) else CreamSurface.copy(alpha = 0.90f),
        border = BorderStroke(1.2.dp, if (active) GoldWarm else CreamBorder),
        shadowElevation = 3.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = desc, tint = if (active) GoldSoft else InkDark, modifier = Modifier.size(19.dp))
        }
    }
}

@Composable
private fun EmotePillBtn(label: String, accent: Color, tag: String, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .height(44.dp)
            .clickable(onClick = onClick)
            .testTag(tag),
        shape = RoundedCornerShape(999.dp),
        color = CreamSurface.copy(alpha = 0.94f),
        border = BorderStroke(1.2.dp, accent.copy(alpha = 0.65f)),
        shadowElevation = 3.dp
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 12.dp)) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = EmeraldDeep, fontWeight = FontWeight.Bold)
        }
    }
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
            .heightIn(min = 40.dp)
            .clip(RoundedCornerShape(999.dp))
            .background(if (selected) EmeraldDeep else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp)
            .testTag(tag),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(icon, contentDescription = null, tint = if (selected) GoldSoft else InkMuted, modifier = Modifier.size(15.dp))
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
private fun QuickGameShortcut(
    label: String,
    bg: Color,
    fg: Color,
    modifier: Modifier,
    onClick: () -> Unit,
    tag: String
) {
    Surface(
        modifier = modifier
            .height(48.dp)
            .clickable(onClick = onClick)
            .testTag(tag),
        shape = RoundedCornerShape(16.dp),
        color = bg,
        border = BorderStroke(1.dp, CreamBorder)
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 8.dp)) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = fg, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun DrawerTabChip(
    selected: Boolean,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier.height(44.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = if (selected) EmeraldDeep else CreamSurface,
        border = BorderStroke(1.dp, if (selected) GoldWarm else CreamBorder)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = null, tint = if (selected) GoldSoft else InkMuted, modifier = Modifier.size(15.dp))
            Spacer(Modifier.width(4.dp))
            Text(label, style = MaterialTheme.typography.labelSmall, color = if (selected) CreamSurface else InkDark, maxLines = 1, overflow = TextOverflow.Ellipsis)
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

private fun DrawScope.drawVillageAnimal4(
    animalId: String,
    center: Offset,
    isHappy: Boolean,
    phase: Float,
    reducedMotion: Boolean
) {
    val hop = if (reducedMotion) 0f else abs(sin(phase * 3.8f + animalId.length)) * -4f
    val y = center.y + hop
    drawOval(Color(0x320F382B), Offset(center.x - 12f, center.y - 4f), Size(24f, 8f))

    when (animalId) {
        "bird" -> {
            // Safi the Turquoise-Gold Sparrow
            val flap = if (reducedMotion) 0f else sin(phase * 10f) * 4f
            drawOval(Color(0xFF2E7D8A), Offset(center.x - 9f, y - 15f), Size(18f, 11f))
            drawCircle(Color(0xFF3998A6), 6.5f, Offset(center.x + 7f, y - 16f))
            drawPath(Path().apply {
                moveTo(center.x + 12f, y - 16f); lineTo(center.x + 18f, y - 14.5f); lineTo(center.x + 12f, y - 13f); close()
            }, Color(0xFFD79B2A))
            drawOval(Color(0xFF1F5D68), Offset(center.x - 6f, y - 14f - flap * 0.4f), Size(11f, 6f))
            drawCircle(Color(0xFF1F2421), 1.4f, Offset(center.x + 8.5f, y - 17f))
        }
        "goat" -> {
            // Noor the Cream Kid Goat
            drawOval(Color(0xFFF6EFE0), Offset(center.x - 12f, y - 18f), Size(24f, 14f))
            drawLine(Color(0xFFD5C4A6), Offset(center.x - 7f, y - 6f), Offset(center.x - 7f, y), strokeWidth = 3f)
            drawLine(Color(0xFFD5C4A6), Offset(center.x + 7f, y - 6f), Offset(center.x + 7f, y), strokeWidth = 3f)
            drawCircle(Color(0xFFFDF8EC), 8.5f, Offset(center.x + 11f, y - 21f))
            drawLine(Color(0xFFC29C6B), Offset(center.x + 9f, y - 28f), Offset(center.x + 7f, y - 34f), strokeWidth = 2.4f, cap = StrokeCap.Round)
            drawLine(Color(0xFFC29C6B), Offset(center.x + 13f, y - 28f), Offset(center.x + 15f, y - 34f), strokeWidth = 2.4f, cap = StrokeCap.Round)
            drawCircle(Color(0xFF1F2421), 1.6f, Offset(center.x + 13f, y - 21f))
        }
        else -> {
            // Miso the Ginger Tabby Kitten
            val bodyColor = Color(0xFFD99A52)
            val tailWag = if (reducedMotion) 0f else sin(phase * 6f) * 5f
            drawPath(
                Path().apply {
                    moveTo(center.x - 10f, y - 10f)
                    quadraticTo(center.x - 20f, y - 12f, center.x - 19f, y - 21f + tailWag)
                },
                color = bodyColor,
                style = Stroke(width = 4.2f, cap = StrokeCap.Round)
            )
            drawOval(bodyColor, Offset(center.x - 11f, y - 16f), Size(22f, 14f))
            drawCircle(bodyColor, 9.5f, Offset(center.x + 9f, y - 17f))
            drawPath(Path().apply {
                moveTo(center.x + 3.5f, y - 24f); lineTo(center.x + 5.5f, y - 33f); lineTo(center.x + 11f, y - 26f); close()
            }, bodyColor)
            drawPath(Path().apply {
                moveTo(center.x + 11f, y - 26f); lineTo(center.x + 16f, y - 33f); lineTo(center.x + 17.5f, y - 23f); close()
            }, bodyColor)
            drawCircle(Color(0xFF1F2421), 1.7f, Offset(center.x + 7.5f, y - 19f))
            drawCircle(Color(0xFF1F2421), 1.7f, Offset(center.x + 13f, y - 19f))
        }
    }

    if (isHappy) {
        val rise = if (reducedMotion) 0f else (phase * 12f) % 14f
        val hx = center.x + 10f
        val hy = y - 36f - rise
        drawCircle(Color(0xFFD85B45).copy(alpha = 0.88f), 4f, Offset(hx, hy))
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
        color = if (selected) Color(0xFFF3C65F) else Color(0x3CFFFFFF),
        style = Stroke(width = if (selected) 3.8f else 1.2f)
    )
}

/**
 * Khalifa World 4.0 Architectural Renderer with dynamic sun cast shadows,
 * Tier 1/2/3 visual upgrades, zellige friezes, and automatic twilight lantern illumination.
 */
private fun DrawScope.drawIsoBuilding4(
    cx: Float,
    cy: Float,
    tileW: Float,
    tileH: Float,
    building: PlacedBuilding,
    worldPhase: Float,
    atmo: VillageEngine.DayNightPalette,
    reducedMotion: Boolean
) {
    val accent = buildingTints[building.tintIndex.mod(buildingTints.size)]
    val wallLeft = Color(0xFFFBF2DC)
    val wallRight = Color(0xFFE7D7BA)
    val domeColor = if (building.type == BuildingType.HOME && building.tintIndex == 0) Color(0xFF28A49B) else accent
    val tierBoost = 1f + (building.level - 1) * 0.14f

    // Directional dynamic cast shadow rotating with sun arc
    drawOval(
        color = Color(0xFF0F382B).copy(alpha = atmo.shadowAlpha),
        topLeft = Offset(cx - tileW * 0.40f + atmo.shadowOffsetX * 0.55f, cy - tileH * 0.14f),
        size = Size(tileW * 0.80f, tileH * 0.46f)
    )

    when (building.type) {
        BuildingType.HOME, BuildingType.LIBRARY_NOOK, BuildingType.WORKSHOP, BuildingType.PAVILION -> {
            val bw = tileW * 0.46f
            val bh = (if (building.type == BuildingType.HOME) tileH * 0.98f else tileH * 0.86f) * tierBoost

            // Ivory sandstone walls
            drawPath(Path().apply {
                moveTo(cx - bw, cy); lineTo(cx, cy + tileH * 0.25f)
                lineTo(cx, cy + tileH * 0.25f - bh); lineTo(cx - bw, cy - bh); close()
            }, wallLeft)
            drawPath(Path().apply {
                moveTo(cx + bw, cy); lineTo(cx, cy + tileH * 0.25f)
                lineTo(cx, cy + tileH * 0.25f - bh); lineTo(cx + bw, cy - bh); close()
            }, wallRight)

            // Zellige turquoise & gold geometric frieze
            drawLine(domeColor, Offset(cx - bw, cy - bh + 5f), Offset(cx, cy + tileH * 0.25f - bh + 5f), strokeWidth = 5.5f)
            drawLine(Color(0xFFD79B2A), Offset(cx, cy + tileH * 0.25f - bh + 5f), Offset(cx + bw, cy - bh + 5f), strokeWidth = 5.5f)

            // Horseshoe arched cedar doorway
            drawRoundRect(
                color = Color(0xFF8B5D36),
                topLeft = Offset(cx - bw * 0.62f, cy - bh * 0.44f),
                size = Size(bw * 0.34f, bh * 0.46f),
                cornerRadius = CornerRadius(bw * 0.18f)
            )
            drawCircle(Color(0xFFF3C65F), 2.3f, Offset(cx - bw * 0.40f, cy - bh * 0.18f))

            // Illuminated window + dynamic twilight glow pool
            val winGlow = atmo.lanternGlowAlpha
            val winCol = if (winGlow > 0.2f) Color(0xFFFFDE7A) else Color(0xFF7EC5D1)
            drawRoundRect(winCol, Offset(cx + bw * 0.26f, cy - bh * 0.56f), Size(bw * 0.32f, bh * 0.28f), CornerRadius(6f))
            if (winGlow > 0.08f) {
                drawCircle(Color(0xFFFFE082).copy(alpha = 0.38f * winGlow), bw * 0.52f, Offset(cx + bw * 0.42f, cy - bh * 0.42f))
            }

            // Tier 2+ Side Turrets & Gold Trim
            if (building.level >= 2) {
                drawCircle(domeColor.copy(alpha = 0.92f), bw * 0.34f, Offset(cx - bw * 0.68f, cy - bh * 0.92f))
                drawCircle(Color(0xFFF3C65F), 2.8f, Offset(cx - bw * 0.68f, cy - bh * 1.26f))
            }
            if (building.level >= 3) {
                drawCircle(Color(0xFFD79B2A), bw * 0.34f, Offset(cx + bw * 0.68f, cy - bh * 0.92f))
                drawCircle(Color(0xFFFFF4C2), 3.2f, Offset(cx + bw * 0.68f, cy - bh * 1.26f))
            }

            // Ribbed Central Dome + Crescent Finial
            val domeCenter = Offset(cx, cy - bh * 0.92f)
            drawCircle(domeColor, bw * 0.72f, domeCenter)
            drawOval(
                color = Color.White.copy(alpha = 0.24f),
                topLeft = Offset(domeCenter.x - bw * 0.46f, domeCenter.y - bw * 0.52f),
                size = Size(bw * 0.42f, bw * 0.62f)
            )
            drawCircle(Color(0xFFF3C65F), bw * 0.14f, Offset(cx, cy - bh * 1.64f))
            drawLine(Color(0xFFF3C65F), Offset(cx, cy - bh * 1.54f), Offset(cx, cy - bh * 1.78f), strokeWidth = 2.4f, cap = StrokeCap.Round)
        }

        BuildingType.BAKERY_STALL -> {
            val bw = tileW * 0.45f
            val bh = tileH * 0.68f * tierBoost
            drawRoundRect(Color(0xFFA06C42), Offset(cx - bw * 0.88f, cy - bh * 0.70f), Size(bw * 1.76f, bh * 0.72f), CornerRadius(6f))
            drawLine(Color(0xFF734828), Offset(cx - bw * 0.82f, cy - bh * 0.65f), Offset(cx - bw * 0.82f, cy - bh * 1.15f), strokeWidth = 3.8f)
            drawLine(Color(0xFF734828), Offset(cx + bw * 0.82f, cy - bh * 0.65f), Offset(cx + bw * 0.82f, cy - bh * 1.15f), strokeWidth = 3.8f)
            val stripes = listOf(Color(0xFF28A49B), Color(0xFFF7ECD6), Color(0xFFD96D54), Color(0xFFF3C65F), Color(0xFF28A49B))
            val stripeW = (bw * 2.04f) / stripes.size
            stripes.forEachIndexed { idx, col ->
                drawRoundRect(col, Offset(cx - bw * 1.02f + idx * stripeW, cy - bh * 1.28f), Size(stripeW + 0.5f, bh * 0.58f), CornerRadius(3f))
            }
            if (atmo.lanternGlowAlpha > 0.1f) {
                drawCircle(Color(0xFFFFDE7A).copy(alpha = 0.42f * atmo.lanternGlowAlpha), 18f, Offset(cx, cy - bh * 0.72f))
            }
        }

        BuildingType.FRUIT_TREE -> {
            val sway = if (reducedMotion) 0f else sin(worldPhase * 1.6f + building.gridX) * 4f
            drawRoundRect(Color(0xFF7D5636), Offset(cx - 4.5f, cy - tileH * 0.82f), Size(9f, tileH * 0.86f), CornerRadius(4f))
            val topCanopy = if (building.tintIndex == 0) Color(0xFF7DAE62) else accent.copy(green = (accent.green + 0.14f).coerceAtMost(0.84f))
            drawCircle(topCanopy, tileW * 0.28f * tierBoost, Offset(cx + sway, cy - tileH * 0.94f))
            drawCircle(Color(0xFF699D52), tileW * 0.20f, Offset(cx - 12f + sway * 0.8f, cy - tileH * 0.74f))
            drawCircle(Color(0xFF8EC26C), tileW * 0.19f, Offset(cx + 12f + sway * 0.8f, cy - tileH * 0.74f))
            drawCircle(Color(0xFFE7B650), 2.6f, Offset(cx + 2f + sway, cy - tileH * 0.76f))
        }

        BuildingType.FOUNTAIN, BuildingType.WATER_WELL -> {
            val ripple = if (reducedMotion) 0f else sin(worldPhase * 4.8f) * 2.8f
            drawOval(Color(0xFFEDE2CC), Offset(cx - tileW * 0.34f, cy - tileH * 0.32f), Size(tileW * 0.68f, tileH * 0.64f))
            drawOval(Color(0xFF5DC4D4), Offset(cx - tileW * 0.25f, cy - tileH * 0.22f), Size(tileW * 0.50f, tileH * 0.44f))
            drawCircle(Color.White.copy(alpha = 0.90f), 5f + ripple * 0.35f, Offset(cx, cy - tileH * 0.40f + ripple))
            drawCircle(Color.White.copy(alpha = 0.70f), 2.8f, Offset(cx - 8f, cy - tileH * 0.26f - ripple * 0.5f))
            drawCircle(Color.White.copy(alpha = 0.70f), 2.8f, Offset(cx + 8f, cy - tileH * 0.26f - ripple * 0.5f))
            drawCircle(Color(0xFFF3C65F), 4f * tierBoost, Offset(cx, cy - tileH * 0.58f))
        }

        BuildingType.GARDEN_BED, BuildingType.FLOWER_PATCH -> {
            drawRoundRect(Color(0xFF9C6D42), Offset(cx - tileW * 0.30f, cy - tileH * 0.24f), Size(tileW * 0.60f, tileH * 0.48f), CornerRadius(8f))
            drawRoundRect(Color(0xFF6B4828), Offset(cx - tileW * 0.25f, cy - tileH * 0.19f), Size(tileW * 0.50f, tileH * 0.36f), CornerRadius(6f))
            val leaf = if (building.type == BuildingType.FLOWER_PATCH) accent else Color(0xFF56A84C)
            drawCircle(leaf, 7.5f, Offset(cx - 9f, cy - 5f))
            drawCircle(if (building.type == BuildingType.FLOWER_PATCH) Color(0xFFF3C65F) else Color(0xFF6CBE59), 7.5f, Offset(cx + 9f, cy - 4f))
            drawCircle(leaf, 6.5f, Offset(cx, cy - 12f))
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
                style = Stroke(width = 8f)
            )
            val glowAlpha = (0.25f + atmo.lanternGlowAlpha * 0.65f).coerceIn(0f, 0.9f)
            drawCircle(Color(0xFFFFE07D).copy(alpha = glowAlpha), 18f + atmo.lanternGlowAlpha * 20f, Offset(cx, cy - tileH * 0.95f))
            drawRoundRect(Color(0xFFF3C65F), Offset(cx - 5.5f, cy - tileH * 1.06f), Size(11f, 14f), CornerRadius(4f))
            drawCircle(Color(0xFFFFF6D6), 3.2f, Offset(cx, cy - tileH * 0.96f))
        }

        BuildingType.ANIMAL_SHELTER -> {
            drawRoundRect(Color(0xFFF2DEC0), Offset(cx - tileW * 0.26f, cy - tileH * 0.58f), Size(tileW * 0.52f, tileH * 0.58f), CornerRadius(10f))
            drawPath(Path().apply {
                moveTo(cx - tileW * 0.32f, cy - tileH * 0.52f); lineTo(cx, cy - tileH * 0.95f); lineTo(cx + tileW * 0.32f, cy - tileH * 0.52f); close()
            }, accent)
            drawRoundRect(Color(0xFF5A402A), Offset(cx - 6f, cy - tileH * 0.32f), Size(12f, tileH * 0.32f), CornerRadius(6f))
        }
    }

    // Subtle golden tier pips above upgraded Tier 2 / Tier 3 landmarks
    if (building.level >= 2) {
        for (s in 0 until building.level) {
            val sx = cx + (s - (building.level - 1) / 2f) * 9f
            drawCircle(Color(0xFFF3C65F), 3.2f, Offset(sx, cy - tileH * 1.68f))
        }
    }
}
