package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppTab
import com.example.data.StudyRoute
import com.example.ui.DokuritsuViewModel
import com.example.ui.components.DokuritsuBottomNav
import com.example.ui.screens.CheatsheetScreen
import com.example.ui.screens.DokkaiListScreen
import com.example.ui.screens.DokkaiReaderScreen
import com.example.ui.screens.FlashcardScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.KanaScreen
import com.example.ui.screens.KanjiStrokeScreen
import com.example.ui.screens.LevelDetailScreen
import com.example.ui.screens.MatchGameScreen
import com.example.ui.screens.MatomeQuizScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ScrambleGameScreen
import com.example.ui.screens.TimerScreen
import com.example.ui.screens.UnitStudyScreen
import com.example.ui.theme.CreamIvory
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.DokuritsuTheme
import com.example.ui.theme.InkBlack

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                scrim = CreamIvory.toArgb(),
                darkScrim = CreamIvory.toArgb()
            ),
            navigationBarStyle = SystemBarStyle.light(
                scrim = CreamSurface.toArgb(),
                darkScrim = CreamSurface.toArgb()
            )
        )
        setContent {
            DokuritsuTheme {
                DokuritsuApp()
            }
        }
    }
}

@Composable
private fun DokuritsuApp(
    vm: DokuritsuViewModel = viewModel()
) {
    val progress by vm.progress.collectAsStateWithLifecycle()
    val activeTab by vm.activeTab.collectAsStateWithLifecycle()
    val routeStack by vm.routeStack.collectAsStateWithLifecycle()
    val timerState by vm.timerState.collectAsStateWithLifecycle()
    val vmMessage by vm.message.collectAsStateWithLifecycle()
    val ttsStatus by vm.tts.statusNote.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(vmMessage, ttsStatus) {
        val msg = vmMessage ?: ttsStatus
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            vm.clearMessage()
        }
    }

    val topRoute = routeStack.lastOrNull()

    Scaffold(
        containerColor = CreamIvory,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = InkBlack,
                    contentColor = CreamSurface
                )
            }
        },
        bottomBar = {
            if (topRoute == null) {
                DokuritsuBottomNav(
                    activeTab = activeTab,
                    onSelectTab = vm::selectTab
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(CreamIvory)
                .statusBarsPadding()
                .then(
                    if (topRoute != null) Modifier.navigationBarsPadding()
                    else Modifier.padding(bottom = innerPadding.calculateBottomPadding())
                )
        ) {
            if (topRoute != null) {
                Crossfade(
                    targetState = topRoute,
                    animationSpec = tween(180),
                    label = "route_crossfade"
                ) { route ->
                    when (route) {
                        is StudyRoute.LevelDetail -> LevelDetailScreen(
                            level = route.level,
                            memorizedCount = vm.memorizedCountForLevel(route.level),
                            onBack = { vm.navigateBack() },
                            onNavigate = vm::navigateTo
                        )
                        is StudyRoute.UnitStudy -> UnitStudyScreen(
                            level = route.level,
                            category = route.category,
                            unitNumber = route.unitNumber,
                            progress = progress,
                            onBack = { vm.navigateBack() },
                            onOpenFlashcards = {
                                vm.navigateTo(StudyRoute.Flashcards(route.level, route.category, route.unitNumber))
                            },
                            onOpenQuiz = {
                                vm.navigateTo(
                                    StudyRoute.MatomeQuiz(
                                        level = route.level,
                                        unitNumber = route.unitNumber,
                                        title = "Kuis ${route.level.code} Unit ${route.unitNumber}"
                                    )
                                )
                            },
                            onOpenMatch = {
                                vm.navigateTo(StudyRoute.MatchGame(route.level, route.unitNumber))
                            },
                            onOpenScramble = {
                                vm.navigateTo(StudyRoute.ScrambleGame(route.level, route.unitNumber))
                            },
                            onToggleMemorized = vm::toggleMemorized,
                            onSpeak = { vm.speak(it) }
                        )
                        is StudyRoute.Flashcards -> FlashcardScreen(
                            level = route.level,
                            unitNumber = route.unitNumber,
                            progress = progress,
                            onBack = { vm.navigateBack() },
                            onToggleMemorized = vm::toggleMemorized,
                            onSpeak = { vm.speak(it) }
                        )
                        is StudyRoute.KanjiStudio -> KanjiStrokeScreen(
                            initialKanjiId = route.initialKanjiId,
                            level = route.level,
                            unitNumber = route.unitNumber,
                            progress = progress,
                            onBack = { vm.navigateBack() },
                            onToggleMemorized = vm::toggleMemorized,
                            onSpeak = { vm.speak(it) }
                        )
                        is StudyRoute.MatchGame -> MatchGameScreen(
                            level = route.level,
                            unitNumber = route.unitNumber,
                            onBack = { vm.navigateBack() },
                            onSpeak = { vm.speak(it) },
                            onFinishRound = { sc, tot ->
                                vm.recordQuizAttempt("Cocokkan Kata U${route.unitNumber}", route.level.code, sc, tot)
                            }
                        )
                        is StudyRoute.ScrambleGame -> ScrambleGameScreen(
                            level = route.level,
                            unitNumber = route.unitNumber,
                            onBack = { vm.navigateBack() },
                            onSpeak = { vm.speak(it) },
                            onFinishRound = { sc, tot ->
                                vm.recordQuizAttempt("Susun Huruf U${route.unitNumber}", route.level.code, sc, tot)
                            }
                        )
                        is StudyRoute.MatomeQuiz -> MatomeQuizScreen(
                            level = route.level,
                            unitNumber = route.unitNumber,
                            title = route.title,
                            onBack = { vm.navigateBack() },
                            onSpeak = { vm.speak(it) },
                            onFinishQuiz = vm::recordQuizAttempt
                        )
                        is StudyRoute.DokkaiReader -> DokkaiReaderScreen(
                            passageId = route.passageId,
                            onBack = { vm.navigateBack() },
                            onSpeak = { vm.speak(it) },
                            onSaveWord = vm::saveToDictionary
                        )
                        is StudyRoute.Cheatsheet -> CheatsheetScreen(
                            initialTab = route.initialTab,
                            onBack = { vm.navigateBack() }
                        )
                    }
                }
            } else {
                Crossfade(
                    targetState = activeTab,
                    animationSpec = tween(180),
                    label = "tab_crossfade"
                ) { tab ->
                    when (tab) {
                        AppTab.HOME -> HomeScreen(
                            progress = progress,
                            memorizedCountFor = vm::memorizedCountForLevel,
                            onOpenLevel = { vm.navigateTo(StudyRoute.LevelDetail(it)) },
                            onNavigate = vm::navigateTo,
                            onOpenKana = { vm.selectTab(AppTab.KANA) }
                        )
                        AppTab.KANA -> KanaScreen(
                            progress = progress,
                            onToggleMemorized = vm::toggleMemorized,
                            onSpeak = { vm.speak(it) }
                        )
                        AppTab.DOKKAI -> DokkaiListScreen(
                            progress = progress,
                            onOpenPassage = { vm.navigateTo(StudyRoute.DokkaiReader(it)) },
                            onSpeak = { vm.speak(it) },
                            onRemoveDict = vm::removeFromDictionary
                        )
                        AppTab.TIMER -> TimerScreen(
                            timerState = timerState,
                            progress = progress,
                            onSelectMode = vm::setTimerMode,
                            onSelectTrack = vm::selectLofiTrack,
                            onToggleTimer = vm::toggleTimer,
                            onResetTimer = vm::resetTimer
                        )
                        AppTab.PROFILE -> ProfileScreen(
                            progress = progress,
                            exportJsonProvider = vm::exportProgressJson,
                            onImportJson = vm::importProgressJson,
                            onResetProgress = vm::resetAllProgress,
                            onNavigate = vm::navigateTo,
                            onShowMessage = vm::showMessage
                        )
                    }
                }
            }
        }
    }
}
