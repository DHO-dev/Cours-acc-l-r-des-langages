package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.People
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.CurriculumCatalog
import com.example.data.LanguageId
import com.example.ui.screens.CourseDetailScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.ExerciseLabScreen
import com.example.ui.screens.LessonReaderScreen
import com.example.ui.screens.PracticeHubScreen
import com.example.ui.screens.ProfilesScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.theme.CodeSprintTheme

object Routes {
    const val COURSES = "courses"
    const val PRACTICE = "practice"
    const val PROGRESS = "progress"
    const val PROFILES = "profiles"
    const val COURSE_DETAIL = "course/{langCode}"
    const val LESSON = "lesson/{lessonId}"
    const val EXERCISE = "exercise/{exerciseId}"
    const val QUIZ = "quiz/{langCode}"

    fun course(lang: LanguageId) = "course/${lang.code}"
    fun lesson(lessonId: String) = "lesson/$lessonId"
    fun exercise(exerciseId: String) = "exercise/$exerciseId"
    fun quiz(lang: LanguageId) = "quiz/${lang.code}"
}

private enum class TopDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    COURSES(Routes.COURSES, "Cours", Icons.Rounded.MenuBook, Icons.Outlined.MenuBook),
    PRACTICE(Routes.PRACTICE, "Pratique", Icons.Rounded.Code, Icons.Outlined.Code),
    PROGRESS(Routes.PROGRESS, "Progrès", Icons.Rounded.BarChart, Icons.Outlined.BarChart),
    PROFILES(Routes.PROFILES, "Profils", Icons.Rounded.People, Icons.Outlined.People)
}

@Composable
fun CodeSprintApp(viewModel: CodeSprintViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CodeSprintTheme(darkTheme = uiState.darkModeEnabled) {
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route
        val showPrimaryChrome = TopDestination.entries.any { it.route == currentRoute }

        fun navigateTab(route: String) {
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp && showPrimaryChrome

            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    if (showPrimaryChrome && !useRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 0.dp
                        ) {
                            TopDestination.entries.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTab(dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = { Text(dest.label, maxLines = 1) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.primary,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag("nav_${dest.route}")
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
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            TopDestination.entries.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateTab(dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = { Text(dest.label, maxLines = 1) }
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                        NavHost(
                            navController = navController,
                            startDestination = Routes.COURSES
                        ) {
                            composable(Routes.COURSES) {
                                DashboardScreen(
                                    uiState = uiState,
                                    onOpenLanguage = { navController.navigate(Routes.course(it)) },
                                    onOpenLesson = { navController.navigate(Routes.lesson(it)) },
                                    onOpenProfiles = { navigateTab(Routes.PROFILES) }
                                )
                            }

                            composable(Routes.PRACTICE) {
                                PracticeHubScreen(
                                    uiState = uiState,
                                    onSelectFilter = { viewModel.selectPracticeLanguage(it) },
                                    onOpenExercise = { navController.navigate(Routes.exercise(it)) },
                                    onStartQuiz = { navController.navigate(Routes.quiz(it)) }
                                )
                            }

                            composable(Routes.PROGRESS) {
                                ProgressScreen(uiState = uiState)
                            }

                            composable(Routes.PROFILES) {
                                ProfilesScreen(
                                    uiState = uiState,
                                    onSwitchProfile = { viewModel.switchProfile(it) },
                                    onCreateProfile = { name, color, goal ->
                                        viewModel.createProfile(name, color, goal)
                                    },
                                    onDeleteProfile = { viewModel.deleteProfile(it) },
                                    onToggleDarkMode = { viewModel.toggleDarkMode(it) },
                                    onResetProgress = { viewModel.resetActiveUserProgress() }
                                )
                            }

                            composable(
                                route = Routes.COURSE_DETAIL,
                                arguments = listOf(navArgument("langCode") { type = NavType.StringType })
                            ) { entry ->
                                val lang = LanguageId.fromCode(entry.arguments?.getString("langCode"))
                                CourseDetailScreen(
                                    languageId = lang,
                                    uiState = uiState,
                                    onBack = { navController.popBackStack() },
                                    onOpenLesson = { navController.navigate(Routes.lesson(it)) },
                                    onOpenExercise = { navController.navigate(Routes.exercise(it)) },
                                    onStartQuiz = { navController.navigate(Routes.quiz(it)) }
                                )
                            }

                            composable(
                                route = Routes.LESSON,
                                arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                            ) { entry ->
                                val lessonId = entry.arguments?.getString("lessonId").orEmpty()
                                val lesson = CurriculumCatalog.lessonById(lessonId)
                                if (lesson != null) {
                                    LessonReaderScreen(
                                        lesson = lesson,
                                        isCompleted = lesson.id in uiState.completedLessonIds,
                                        onBack = { navController.popBackStack() },
                                        onMarkCompleted = { viewModel.completeLesson(lesson) },
                                        onOpenLesson = { nextId ->
                                            navController.navigate(Routes.lesson(nextId)) {
                                                popUpTo(Routes.LESSON) { inclusive = true }
                                            }
                                        },
                                        onOpenExercise = { exId ->
                                            navController.navigate(Routes.exercise(exId))
                                        }
                                    )
                                }
                            }

                            composable(
                                route = Routes.EXERCISE,
                                arguments = listOf(navArgument("exerciseId") { type = NavType.StringType })
                            ) { entry ->
                                val exerciseId = entry.arguments?.getString("exerciseId").orEmpty()
                                val exercise = CurriculumCatalog.exerciseById(exerciseId)
                                if (exercise != null) {
                                    val saved = uiState.exerciseProgressMap[exercise.id]
                                    ExerciseLabScreen(
                                        exercise = exercise,
                                        savedCode = saved?.lastCode,
                                        alreadySolved = saved?.isSolved == true,
                                        onBack = { navController.popBackStack() },
                                        onSubmit = { code -> viewModel.submitExercise(exercise, code) }
                                    )
                                }
                            }

                            composable(
                                route = Routes.QUIZ,
                                arguments = listOf(navArgument("langCode") { type = NavType.StringType })
                            ) { entry ->
                                val lang = LanguageId.fromCode(entry.arguments?.getString("langCode"))
                                QuizScreen(
                                    languageId = lang,
                                    onBack = { navController.popBackStack() },
                                    onQuizCompleted = { score, total ->
                                        viewModel.recordQuizCompletion(lang, score, total)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
