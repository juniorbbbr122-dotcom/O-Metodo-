package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.MentalTrunfo
import com.example.ui.MindsetViewModel
import com.example.ui.components.AppImportNoticeModal
import com.example.ui.components.CelebrationModal
import com.example.ui.components.ChestRewardDialog
import com.example.ui.components.HonorCodeModal
import com.example.ui.components.TopHeader
import com.example.ui.screens.AvatarCustomizerScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.MethodologyLibraryScreen
import com.example.ui.screens.ProfileAndGamificationScreen
import com.example.ui.screens.RitualsScreen
import com.example.ui.screens.TrunfoDetailScreen
import com.example.ui.screens.WorkoutJournalScreen
import com.example.ui.theme.AppSkinId

class MainActivity : ComponentActivity() {
    private val viewModel: MindsetViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()
            val workoutLogs by viewModel.workoutLogs.collectAsStateWithLifecycle()
            val todayReadiness by viewModel.todayReadiness.collectAsStateWithLifecycle()
            val selectedSession by viewModel.selectedSessionType.collectAsStateWithLifecycle()
            val recommendedTrunfos by viewModel.recommendedTrunfos.collectAsStateWithLifecycle()
            val activeTrunfoDetail by viewModel.activeTrunfo.collectAsStateWithLifecycle()
            val weeklyChallenges by viewModel.weeklyChallenges.collectAsStateWithLifecycle()

            val activeTab by viewModel.activeTab.collectAsStateWithLifecycle()
            val showCelebration by viewModel.showCelebrationModal.collectAsStateWithLifecycle()
            val showChest by viewModel.showChestRewardModal.collectAsStateWithLifecycle()
            val showImportApp by viewModel.showImportModalApp.collectAsStateWithLifecycle()
            val showHonorCode by viewModel.showHonorCodeModal.collectAsStateWithLifecycle()

            var showingTrunfoDetailScreen by remember { mutableStateOf(false) }

            val skin = AppSkinId.fromId(userProfile.activeThemeId)

            MaterialTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(skin.backgroundColor),
                    color = skin.backgroundColor
                ) {
                    Scaffold(
                        modifier = Modifier
                            .fillMaxSize()
                            .windowInsetsPadding(WindowInsets.statusBars),
                        containerColor = skin.backgroundColor,
                        topBar = {
                            if (!showingTrunfoDetailScreen && activeTab != 5) {
                                TopHeader(
                                    profile = userProfile,
                                    skin = skin,
                                    onProfileClick = { viewModel.activeTab.value = 3 }
                                )
                            }
                        },
                        bottomBar = {
                            if (!showingTrunfoDetailScreen && activeTab != 5) {
                                NavigationBar(
                                    modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars),
                                    containerColor = skin.surfaceColor,
                                    tonalElevation = 8.dp
                                ) {
                                    val navItems = listOf(
                                        Triple(0, "Dashboard", Icons.Default.DirectionsRun),
                                        Triple(1, "Rituais", Icons.Default.BatteryChargingFull),
                                        Triple(2, "Diário", Icons.Default.History),
                                        Triple(3, "Perfil", Icons.Default.EmojiEvents),
                                        Triple(4, "Biblioteca", Icons.Default.MenuBook)
                                    )

                                    navItems.forEach { (tabIndex, label, icon) ->
                                        val isSelected = activeTab == tabIndex
                                        NavigationBarItem(
                                            selected = isSelected,
                                            onClick = { viewModel.activeTab.value = tabIndex },
                                            icon = {
                                                Icon(
                                                    imageVector = icon,
                                                    contentDescription = label,
                                                    tint = if (isSelected) skin.primaryColor else skin.textSecondary
                                                )
                                            },
                                            label = {
                                                Text(
                                                    text = label,
                                                    fontSize = 11.sp,
                                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                    color = if (isSelected) skin.primaryColor else skin.textSecondary
                                                )
                                            },
                                            colors = NavigationBarItemDefaults.colors(
                                                indicatorColor = skin.primaryColor.copy(alpha = 0.2f)
                                            ),
                                            modifier = Modifier.testTag("nav_tab_$tabIndex")
                                        )
                                    }
                                }
                            }
                        }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            if (showingTrunfoDetailScreen && activeTrunfoDetail != null) {
                                TrunfoDetailScreen(
                                    trunfo = activeTrunfoDetail!!,
                                    skin = skin,
                                    targetPace = viewModel.getTargetPacePerKm(),
                                    onBack = { showingTrunfoDetailScreen = false }
                                )
                            } else {
                                when (activeTab) {
                                    0 -> DashboardScreen(
                                        profile = userProfile,
                                        readiness = todayReadiness,
                                        selectedSession = selectedSession,
                                        recommendedTrunfos = recommendedTrunfos,
                                        weeklyChallenges = weeklyChallenges,
                                        skin = skin,
                                        targetPace = viewModel.getTargetPacePerKm(),
                                        lapSplit = viewModel.getLapSplit400m(),
                                        onSelectSession = { viewModel.selectSessionType(it) },
                                        onTrunfoClick = { trunfo ->
                                            viewModel.selectTrunfoDetail(trunfo)
                                            showingTrunfoDetailScreen = true
                                        },
                                        onClaimChallengeReward = { ch -> viewModel.claimChallengeReward(ch) },
                                        onGoToRituals = { viewModel.activeTab.value = 1 }
                                    )

                                    1 -> RitualsScreen(
                                        profile = userProfile,
                                        todayReadiness = todayReadiness,
                                        skin = skin,
                                        onSaveReadiness = { e, f, s, h, m ->
                                            viewModel.calculateAndSaveReadiness(e, f, s, h, m)
                                        },
                                        onToggleRitual = { viewModel.toggleRitual(it) }
                                    )

                                    2 -> WorkoutJournalScreen(
                                        workoutLogs = workoutLogs,
                                        skin = skin,
                                        onLogWorkout = { title, sType, dist, dur, rpe, tId, notes, imp ->
                                            viewModel.logWorkout(title, sType, dist, dur, rpe, tId, notes, imp)
                                        },
                                        onOpenAppNotice = { appName ->
                                            viewModel.showImportModalApp.value = appName
                                        }
                                    )

                                    3 -> ProfileAndGamificationScreen(
                                        profile = userProfile,
                                        activeSkin = skin,
                                        onOpenAvatarStudio = { viewModel.activeTab.value = 5 },
                                        onSelectSkin = { viewModel.updateSkin(it) },
                                        onBuyFreeze = { viewModel.buyStreakFreeze() },
                                        onEquipTitle = { viewModel.equipTitle(it) },
                                        onUpdateGoals = { d, rp, tt ->
                                            viewModel.updateGoals(d, rp, tt)
                                        },
                                        onShowPactModal = { viewModel.showHonorCodeModal.value = true }
                                    )

                                    4 -> MethodologyLibraryScreen(
                                        skin = skin,
                                        onTrunfoClick = { trunfo ->
                                            viewModel.selectTrunfoDetail(trunfo)
                                            showingTrunfoDetailScreen = true
                                        }
                                    )

                                    5 -> AvatarCustomizerScreen(
                                        userProfile = userProfile,
                                        skin = skin,
                                        onSaveAvatar = { gender, skinTone, hairStyle, hairColor, outfit, accessory, newXp, unlockedItems ->
                                            viewModel.updateAvatar(
                                                gender, skinTone, hairStyle, hairColor, outfit, accessory, newXp, unlockedItems
                                            )
                                            viewModel.activeTab.value = 3 // Return to profile
                                        },
                                        onBack = { viewModel.activeTab.value = 3 }
                                    )

                                    else -> DashboardScreen(
                                        profile = userProfile,
                                        readiness = todayReadiness,
                                        selectedSession = selectedSession,
                                        recommendedTrunfos = recommendedTrunfos,
                                        weeklyChallenges = weeklyChallenges,
                                        skin = skin,
                                        targetPace = viewModel.getTargetPacePerKm(),
                                        lapSplit = viewModel.getLapSplit400m(),
                                        onSelectSession = { viewModel.selectSessionType(it) },
                                        onTrunfoClick = { trunfo ->
                                            viewModel.selectTrunfoDetail(trunfo)
                                            showingTrunfoDetailScreen = true
                                        },
                                        onClaimChallengeReward = { ch -> viewModel.claimChallengeReward(ch) },
                                        onGoToRituals = { viewModel.activeTab.value = 1 }
                                    )
                                }
                            }
                        }
                    }

                    // MODALS & DIALOGS
                    if (showCelebration) {
                        CelebrationModal(
                            skin = skin,
                            onDismiss = {
                                viewModel.showCelebrationModal.value = false
                                viewModel.activeTab.value = 0
                            },
                            onOpenChest = {
                                viewModel.showCelebrationModal.value = false
                                viewModel.showChestRewardModal.value = true
                            }
                        )
                    }

                    if (showChest) {
                        ChestRewardDialog(
                            skin = skin,
                            onDismiss = {
                                viewModel.showChestRewardModal.value = false
                                viewModel.activeTab.value = 0
                            }
                        )
                    }

                    if (showImportApp != null) {
                        AppImportNoticeModal(
                            appName = showImportApp!!,
                            skin = skin,
                            onDismiss = { viewModel.showImportModalApp.value = null }
                        )
                    }

                    if (showHonorCode) {
                        HonorCodeModal(
                            skin = skin,
                            onAcceptPact = { viewModel.pledgeHonorCode() }
                        )
                    }
                }
            }
        }
    }
}
