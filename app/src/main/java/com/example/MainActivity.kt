package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Cottage
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppScreen
import com.example.data.LocalizedText
import com.example.data.UiStrings
import com.example.ui.KhalifaViewModel
import com.example.ui.screens.ArabicTreasureHuntScreen
import com.example.ui.screens.CharacterCreatorScreen
import com.example.ui.screens.GardenGuardianScreen
import com.example.ui.screens.HonestShopkeeperScreen
import com.example.ui.screens.InventorLabScreen
import com.example.ui.screens.MiniGamesScreen
import com.example.ui.screens.ParentWorkspaceScreen
import com.example.ui.screens.PassportScreen
import com.example.ui.screens.VillageScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.screens.WorldMapScreen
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
import com.example.ui.theme.KhalifaWorldTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KhalifaWorldApp()
        }
    }
}

private data class NavTab(
    val screen: AppScreen,
    val icon: ImageVector,
    val label: String,
    val tag: String
)

@Composable
fun KhalifaWorldApp(vm: KhalifaViewModel = viewModel()) {
    val state by vm.state.collectAsStateWithLifecycle()
    val currentScreen by vm.currentScreen.collectAsStateWithLifecycle()
    val selectedRegion by vm.selectedRegion.collectAsStateWithLifecycle()
    val activeMission by vm.activeMission.collectAsStateWithLifecycle()
    val toastMessage by vm.toastMessage.collectAsStateWithLifecycle()
    val celebrationBanner by vm.celebrationBanner.collectAsStateWithLifecycle()

    val language = state.language
    val ready by vm.ready.collectAsStateWithLifecycle()
    val freshLocalSetup by vm.freshLocalSetup.collectAsStateWithLifecycle()
    if (!ready || !state.parentConsentGiven) {
        KhalifaWorldTheme(language = language) {
            if (!ready) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    androidx.compose.material3.CircularProgressIndicator()
                }
            } else if (freshLocalSetup) {
                com.example.ui.screens.ParentLocalNotice(
                    language = language,
                    onContinue = vm::acknowledgeFreshLocalSetup,
                    onLanguageChange = vm::setLanguage
                )
            } else {
                com.example.ui.screens.GuardianCredentialGate(
                    language = language,
                    onUnlocked = vm::confirmGuardianConsent,
                    consent = true,
                    onLanguageChange = vm::setLanguage,
                    onDeleteExisting = vm::deleteAllLocalData,
                    storageStatus = toastMessage
                )
            }
        }
        return
    }
    val activeProfile = state.activeProfile

    // Auto-dismiss gentle toast & celebration banners
    LaunchedEffect(toastMessage) {
        if (toastMessage != null) {
            delay(2800L)
            vm.clearToast()
        }
    }
    LaunchedEffect(celebrationBanner) {
        if (celebrationBanner != null) {
            delay(3600L)
            vm.clearCelebration()
        }
    }

    val navTabs = listOf(
        NavTab(AppScreen.VILLAGE, Icons.Rounded.Cottage, UiStrings.navVillage(language), "nav_village"),
        NavTab(AppScreen.MAP, Icons.Rounded.Explore, UiStrings.navMap(language), "nav_map"),
        NavTab(AppScreen.MINI_GAMES, Icons.Rounded.Extension, UiStrings.navGames(language), "nav_games"),
        NavTab(AppScreen.PASSPORT, Icons.Rounded.Badge, UiStrings.navPassport(language), "nav_passport"),
        NavTab(AppScreen.PARENT, Icons.Rounded.Shield, UiStrings.navParent(language), "nav_parent")
    )

    val showChrome = currentScreen in setOf(
        AppScreen.VILLAGE,
        AppScreen.MAP,
        AppScreen.MINI_GAMES,
        AppScreen.PASSPORT,
        AppScreen.PARENT
    )

    // Handle system Back cleanly across secondary screens & primary tabs
    BackHandler(enabled = currentScreen != AppScreen.WELCOME && currentScreen != AppScreen.VILLAGE) {
        when (currentScreen) {
            AppScreen.CHARACTER -> vm.navigate(AppScreen.VILLAGE)
            AppScreen.INVENTOR -> vm.navigate(AppScreen.PASSPORT)
            AppScreen.GAME_GARDEN, AppScreen.GAME_SOUQ, AppScreen.GAME_ARABIC -> vm.navigate(AppScreen.MINI_GAMES)
            AppScreen.MAP, AppScreen.MINI_GAMES, AppScreen.PASSPORT, AppScreen.PARENT -> vm.navigate(AppScreen.VILLAGE)
            else -> {}
        }
    }

    KhalifaWorldTheme(language = language) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(CreamCanvas)
        ) {
            val useRail = showChrome && maxWidth >= 680.dp

            Scaffold(
                containerColor = CreamCanvas,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    if (showChrome && !useRail) {
                        NavigationBar(
                            containerColor = CreamSurface,
                            tonalElevation = 2.dp,
                            modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                        ) {
                            navTabs.forEach { tab ->
                                val selected = currentScreen == tab.screen
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { vm.navigate(tab.screen) },
                                    icon = { Icon(tab.icon, contentDescription = tab.label) },
                                    label = {
                                        Text(
                                            text = tab.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            maxLines = 1
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = EmeraldDeep,
                                        selectedTextColor = EmeraldDeep,
                                        indicatorColor = EmeraldSoft,
                                        unselectedIconColor = InkMuted,
                                        unselectedTextColor = InkMuted
                                    ),
                                    modifier = Modifier.testTag(tab.tag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useRail) {
                        NavigationRail(
                            containerColor = CreamSurface,
                            modifier = Modifier.fillMaxHeight()
                        ) {
                            Spacer(Modifier.height(12.dp))
                            navTabs.forEach { tab ->
                                val selected = currentScreen == tab.screen
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { vm.navigate(tab.screen) },
                                    icon = { Icon(tab.icon, contentDescription = tab.label) },
                                    label = {
                                        Text(
                                            text = tab.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            maxLines = 1
                                        )
                                    },
                                    colors = NavigationRailItemDefaults.colors(
                                        selectedIconColor = EmeraldDeep,
                                        selectedTextColor = EmeraldDeep,
                                        indicatorColor = EmeraldSoft,
                                        unselectedIconColor = InkMuted,
                                        unselectedTextColor = InkMuted
                                    ),
                                    modifier = Modifier.testTag(tab.tag)
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                        androidx.compose.animation.AnimatedContent(
                            targetState = currentScreen,
                            transitionSpec = {
                                androidx.compose.animation.fadeIn(
                                    animationSpec = androidx.compose.animation.core.tween(240)
                                ) togetherWith androidx.compose.animation.fadeOut(
                                    animationSpec = androidx.compose.animation.core.tween(180)
                                )
                            },
                            label = "khalifa_scene_transition"
                        ) { screen ->
                            when (screen) {
                                AppScreen.WELCOME -> WelcomeScreen(
                                    language = language,
                                    initialName = if (state.hasEnteredWorld) activeProfile.name else "",
                                    initialAge = activeProfile.age,
                                    character = activeProfile.character,
                                    reducedMotion = state.audioSettings.reducedMotion,
                                    onLanguageChange = vm::setLanguage,
                                    onEnterWorld = vm::enterWorld
                                )

                                AppScreen.VILLAGE -> VillageScreen(
                                    language = language,
                                    profile = activeProfile,
                                    reducedMotion = state.audioSettings.reducedMotion,
                                    sfxEnabled = state.audioSettings.sfxEnabled,
                                    qualityMode = state.audioSettings.qualityMode,
                                    onOpenCharacter = { vm.navigate(AppScreen.CHARACTER) },
                                    onOpenInventor = { vm.navigate(AppScreen.INVENTOR) },
                                    onPlaceBuilding = vm::placeOrUpdateBuilding,
                                    onUpgradeBuilding = vm::upgradeBuilding,
                                    onRecolorBuilding = vm::recolorBuilding,
                                    onRemoveBuilding = vm::removeBuilding,
                                    onCycleTheme = vm::cycleWorldTheme,
                                    onToggleAutoCycle = vm::toggleAutoDayCycle,
                                    onToggleQuality = vm::toggleQualityMode,
                                    onNpcChoice = vm::recordNpcChoice,
                                    onPlantPlot = vm::plantPlot,
                                    onWaterPlot = vm::waterPlot,
                                    onHarvestPlot = vm::harvestPlot,
                                    onCareAnimal = vm::careForAnimal,
                                    onOpenMiniGames = { vm.navigate(AppScreen.MINI_GAMES) },
                                    onOpenSpecificGame = vm::navigate
                                )

                                AppScreen.CHARACTER -> CharacterCreatorScreen(
                                    language = language,
                                    currentName = activeProfile.name,
                                    initialConfig = activeProfile.character,
                                    reducedMotion = state.audioSettings.reducedMotion,
                                    onSave = { cfg, newName ->
                                        vm.updateCharacter(cfg, newName)
                                        vm.navigate(AppScreen.VILLAGE)
                                    },
                                    onBack = { vm.navigate(AppScreen.VILLAGE) }
                                )

                                AppScreen.MAP -> WorldMapScreen(
                                    language = language,
                                    selectedRegion = selectedRegion,
                                    missionRecords = activeProfile.missionRecords,
                                    activeMission = activeMission,
                                    reducedMotion = state.audioSettings.reducedMotion,
                                    onSelectRegion = vm::selectRegion,
                                    onOpenMission = vm::openMission,
                                    onCloseMission = vm::closeMission,
                                    onCompleteMission = vm::completeMission
                                )

                            AppScreen.MINI_GAMES -> MiniGamesScreen(
                                language = language,
                                stats = activeProfile.stats,
                                onOpenGame = vm::navigate
                            )

                            AppScreen.GAME_GARDEN -> GardenGuardianScreen(
                                language = language,
                                onBack = { vm.navigate(AppScreen.MINI_GAMES) },
                                onRoundComplete = vm::rewardGardenCleanup
                            )

                            AppScreen.GAME_SOUQ -> HonestShopkeeperScreen(
                                language = language,
                                onBack = { vm.navigate(AppScreen.MINI_GAMES) },
                                onTradeComplete = vm::rewardSouqTrade
                            )

                            AppScreen.GAME_ARABIC -> ArabicTreasureHuntScreen(
                                language = language,
                                onBack = { vm.navigate(AppScreen.MINI_GAMES) },
                                onWordFound = vm::rewardArabicWordFound
                            )

                            AppScreen.PASSPORT -> PassportScreen(
                                language = language,
                                profile = activeProfile,
                                reducedMotion = state.audioSettings.reducedMotion,
                                onOpenInventorLab = { vm.navigate(AppScreen.INVENTOR) },
                                onSaveQuickNote = vm::saveQuickNote
                            )

                            AppScreen.INVENTOR -> InventorLabScreen(
                                language = language,
                                inventions = activeProfile.inventions,
                                onBack = { vm.navigate(AppScreen.PASSPORT) },
                                onSaveInvention = vm::addInvention
                            )

                                AppScreen.PARENT -> ParentWorkspaceScreen(
                                    appState = state,
                                    onLanguageChange = vm::setLanguage,
                                    onAddProfile = vm::addChildProfile,
                                    onSwitchProfile = vm::switchChildProfile,
                                    onUpdateAudio = vm::updateAudioSettings,
                                    onAddObservation = vm::addAdultObservation,
                                    onTestChime = vm::testChime,
                                    onDeleteAllData = vm::deleteAllLocalData
                                )
                            }
                        }

                        // Gentle Celebration Banner overlay
                        androidx.compose.animation.AnimatedVisibility(
                            visible = celebrationBanner != null,
                            enter = fadeIn(),
                            exit = fadeOut(),
                            modifier = Modifier
                                .align(Alignment.TopCenter)
                                .padding(horizontal = 16.dp, vertical = 12.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = EmeraldDeep,
                                border = BorderStroke(1.5.dp, GoldWarm),
                                shadowElevation = 6.dp
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = GoldSoft)
                                    Text(
                                        text = celebrationBanner.orEmpty(),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        // Soft Toast overlay
                        androidx.compose.animation.AnimatedVisibility(
                            visible = toastMessage != null && celebrationBanner == null,
                            enter = fadeIn(),
                            exit = fadeOut(),
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(horizontal = 16.dp, vertical = 14.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = InkDark.copy(alpha = 0.92f),
                                border = BorderStroke(1.dp, CreamBorder.copy(alpha = 0.3f)),
                                shadowElevation = 4.dp
                            ) {
                                Text(
                                    text = toastMessage.orEmpty(),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = CreamSurface,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                                )
                            }
                        }
                    }
                }
            }

            if (state.breakReminderShown) {
                AlertDialog(
                    onDismissRequest = vm::dismissBreakReminder,
                    containerColor = CreamSurface,
                    title = {
                        Text(
                            UiStrings.breakReminderTitle(language),
                            style = MaterialTheme.typography.titleLarge,
                            color = EmeraldDeep
                        )
                    },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(UiStrings.breakReminderBody(language), style = MaterialTheme.typography.bodyMedium, color = InkDark)
                            Text(
                                LocalizedText(
                                    "Session time reached ${state.sessionMinutesPlayed} min.",
                                    "Masa sesi mencapai ${state.sessionMinutesPlayed} minit.",
                                    "وصل وقت الجلسة إلى ${state.sessionMinutesPlayed} دقيقة."
                                ).get(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = InkMuted
                            )
                        }
                    },
                    confirmButton = {
                        Button(
                            onClick = vm::dismissBreakReminder,
                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                            modifier = Modifier.testTag("break_reminder_ok_btn")
                        ) {
                            Text(LocalizedText("Okay, Thanks!", "Baik, Terima Kasih!", "حسنًا، شكرًا!").get(language), color = Color.White)
                        }
                    }
                )
            }
        }
    }
}
