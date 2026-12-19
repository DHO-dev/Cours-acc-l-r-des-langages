package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.BadgeItem
import com.example.data.CodeSprintRepository
import com.example.data.CurriculumCatalog
import com.example.data.ExerciseItem
import com.example.data.LanguageId
import com.example.data.LessonContent
import com.example.data.local.ActivityLogEntity
import com.example.data.local.ExerciseProgressEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.QuizResultEntity
import com.example.data.local.UserProfileEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class LanguageStats(
    val languageId: LanguageId,
    val completedLessons: Int,
    val totalLessons: Int,
    val solvedExercises: Int,
    val totalExercises: Int,
    val bestQuizScorePercent: Int,
    val quizzesTaken: Int
) {
    val totalUnits: Int get() = totalLessons + totalExercises + 1
    val completedUnits: Int
        get() = completedLessons + solvedExercises + (if (bestQuizScorePercent >= 60) 1 else 0)
    val masteryFraction: Float
        get() = if (totalUnits == 0) 0f else (completedUnits.toFloat() / totalUnits.toFloat()).coerceIn(0f, 1f)
}

data class DailyActivityPoint(
    val label: String,
    val xp: Int
)

data class ProfileSummary(
    val profile: UserProfileEntity,
    val totalXp: Int,
    val lessonsDone: Int,
    val exercisesDone: Int,
    val quizzesTaken: Int
)

data class CodeSprintUiState(
    val isReady: Boolean = false,
    val darkModeEnabled: Boolean = true,
    val activeProfile: UserProfileEntity? = null,
    val profiles: List<ProfileSummary> = emptyList(),
    val completedLessonIds: Set<String> = emptySet(),
    val exerciseProgressMap: Map<String, ExerciseProgressEntity> = emptyMap(),
    val quizResults: List<QuizResultEntity> = emptyList(),
    val languageStats: List<LanguageStats> = emptyList(),
    val totalXp: Int = 0,
    val streakDays: Int = 0,
    val level: Int = 1,
    val levelProgressFraction: Float = 0f,
    val xpForNextLevel: Int = 200,
    val weeklyActivity: List<DailyActivityPoint> = emptyList(),
    val badges: List<BadgeItem> = emptyList(),
    val nextRecommendedLesson: LessonContent? = null,
    val selectedPracticeLanguage: LanguageId? = null
) {
    val totalCompletedLessons: Int get() = completedLessonIds.size
    val totalSolvedExercises: Int get() = exerciseProgressMap.values.count { it.isSolved }
    val globalMasteryFraction: Float
        get() {
            val total = CurriculumCatalog.allLessons.size + CurriculumCatalog.allExercises.size
            return if (total == 0) 0f else ((totalCompletedLessons + totalSolvedExercises).toFloat() / total).coerceIn(0f, 1f)
        }
}

class CodeSprintViewModel(
    private val repository: CodeSprintRepository
) : ViewModel() {

    private val _selectedPracticeLanguage = MutableStateFlow<LanguageId?>(null)

    init {
        viewModelScope.launch {
            repository.ensureDefaultData()
        }
    }

    private val baseFlow = combine(
        repository.profiles,
        repository.activeProfile,
        repository.darkModeEnabled,
        _selectedPracticeLanguage
    ) { profiles, active, dark, practiceLang ->
        Quad(profiles, active, dark, practiceLang)
    }

    private val progressFlow = combine(
        repository.allLessonsProgress,
        repository.allExercisesProgress,
        repository.allQuizResults
    ) { lessons, exercises, quizzes ->
        Triple(lessons, exercises, quizzes)
    }

    val uiState: StateFlow<CodeSprintUiState> = combine(
        baseFlow,
        progressFlow
    ) { (profiles, active, dark, practiceLang), (allLessons, allExercises, allQuizzes) ->
        val activeUser = active ?: profiles.firstOrNull()
        val userId = activeUser?.id

        val userLessons = allLessons.filter { it.userId == userId }
        val userExercises = allExercises.filter { it.userId == userId }
        val userQuizzes = allQuizzes.filter { it.userId == userId }.sortedByDescending { it.completedAt }

        val completedLessonIds = userLessons.map { it.lessonId }.toSet()
        val exerciseMap = userExercises.associateBy { it.exerciseId }

        val langStats = CurriculumCatalog.languages.map { lang ->
            val lessonsTotal = CurriculumCatalog.lessonsFor(lang).size
            val lessonsDone = userLessons.count { it.languageCode == lang.code }
            val exTotal = CurriculumCatalog.exercisesFor(lang).size
            val exDone = userExercises.count { it.languageCode == lang.code && it.isSolved }
            val langQuizzes = userQuizzes.filter { it.languageCode == lang.code }
            val bestPct = langQuizzes.maxOfOrNull { q ->
                if (q.totalQuestions > 0) (q.score * 100) / q.totalQuestions else 0
            } ?: 0
            LanguageStats(
                languageId = lang,
                completedLessons = lessonsDone,
                totalLessons = lessonsTotal,
                solvedExercises = exDone,
                totalExercises = exTotal,
                bestQuizScorePercent = bestPct,
                quizzesTaken = langQuizzes.size
            )
        }

        val totalXp = userLessons.sumOf { it.xpEarned } +
            userExercises.filter { it.isSolved }.sumOf { it.xpEarned } +
            userQuizzes.sumOf { it.xpEarned }

        val xpPerLevel = 250
        val level = (totalXp / xpPerLevel) + 1
        val levelXp = totalXp % xpPerLevel
        val levelFraction = (levelXp.toFloat() / xpPerLevel).coerceIn(0f, 1f)

        val timestamps = buildList {
            addAll(userLessons.map { it.completedAt })
            addAll(userExercises.mapNotNull { it.solvedAt })
            addAll(userQuizzes.map { it.completedAt })
        }
        val streak = computeStreakDays(timestamps)
        val weekly = buildWeeklyActivity(userLessons, userExercises, userQuizzes)

        val badges = buildBadges(
            completedLessons = completedLessonIds.size,
            solvedExercises = exerciseMap.values.count { it.isSolved },
            quizzes = userQuizzes,
            langStats = langStats,
            streakDays = streak
        )

        val nextLesson = CurriculumCatalog.allLessons.firstOrNull { it.id !in completedLessonIds }
            ?: CurriculumCatalog.allLessons.firstOrNull()

        val summaries = profiles.map { profile ->
            val pLessons = allLessons.filter { it.userId == profile.id }
            val pExercises = allExercises.filter { it.userId == profile.id && it.isSolved }
            val pQuizzes = allQuizzes.filter { it.userId == profile.id }
            val pXp = pLessons.sumOf { it.xpEarned } +
                pExercises.sumOf { it.xpEarned } +
                pQuizzes.sumOf { it.xpEarned }
            ProfileSummary(
                profile = profile,
                totalXp = pXp,
                lessonsDone = pLessons.size,
                exercisesDone = pExercises.size,
                quizzesTaken = pQuizzes.size
            )
        }

        CodeSprintUiState(
            isReady = activeUser != null,
            darkModeEnabled = dark,
            activeProfile = activeUser,
            profiles = summaries,
            completedLessonIds = completedLessonIds,
            exerciseProgressMap = exerciseMap,
            quizResults = userQuizzes,
            languageStats = langStats,
            totalXp = totalXp,
            streakDays = streak,
            level = level,
            levelProgressFraction = levelFraction,
            xpForNextLevel = xpPerLevel - levelXp,
            weeklyActivity = weekly,
            badges = badges,
            nextRecommendedLesson = nextLesson,
            selectedPracticeLanguage = practiceLang
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CodeSprintUiState()
    )

    fun selectPracticeLanguage(languageId: LanguageId?) {
        _selectedPracticeLanguage.value = languageId
    }

    fun toggleDarkMode(enabled: Boolean) {
        viewModelScope.launch { repository.setDarkMode(enabled) }
    }

    fun completeLesson(lesson: LessonContent) {
        val state = uiState.value
        val userId = state.activeProfile?.id ?: return
        val alreadyDone = lesson.id in state.completedLessonIds
        viewModelScope.launch {
            repository.markLessonCompleted(userId, lesson, alreadyDone)
        }
    }

    fun submitExercise(exercise: ExerciseItem, code: String): Boolean {
        val isCorrect = CurriculumCatalog.evaluateExercise(exercise, code)
        val state = uiState.value
        val userId = state.activeProfile?.id ?: return isCorrect
        val prev = state.exerciseProgressMap[exercise.id]
        viewModelScope.launch {
            repository.saveExerciseAttempt(
                userId = userId,
                exercise = exercise,
                submittedCode = code,
                isSolved = isCorrect,
                previousAttempts = prev?.attempts ?: 0,
                alreadySolved = prev?.isSolved == true
            )
        }
        return isCorrect
    }

    fun recordQuizCompletion(languageId: LanguageId, score: Int, total: Int) {
        val userId = uiState.value.activeProfile?.id ?: return
        val xp = score * 25 + if (score == total && total > 0) 40 else 0
        viewModelScope.launch {
            repository.saveQuizResult(userId, languageId, score, total, xp)
        }
    }

    fun createProfile(name: String, colorIndex: Int, dailyGoalMinutes: Int) {
        viewModelScope.launch {
            repository.createProfile(name, colorIndex, dailyGoalMinutes)
        }
    }

    fun updateProfile(profileId: Long, name: String, colorIndex: Int, dailyGoalMinutes: Int) {
        viewModelScope.launch {
            repository.updateProfile(profileId, name, colorIndex, dailyGoalMinutes)
        }
    }

    fun switchProfile(profileId: Long) {
        viewModelScope.launch {
            repository.switchProfile(profileId)
        }
    }

    fun deleteProfile(profileId: Long) {
        viewModelScope.launch {
            repository.deleteProfile(profileId)
        }
    }

    fun resetActiveUserProgress() {
        val userId = uiState.value.activeProfile?.id ?: return
        viewModelScope.launch {
            repository.resetProgress(userId)
        }
    }

    private fun computeStreakDays(timestamps: List<Long>): Int {
        if (timestamps.isEmpty()) return 0
        val activeDays = timestamps.map { it / 86_400_000L }.toSet()
        val today = CodeSprintRepository.currentEpochDay()
        var cursor = if (today in activeDays) today else today - 1
        if (cursor !in activeDays) return 0
        var count = 0
        while (cursor in activeDays) {
            count++
            cursor--
        }
        return count
    }

    private fun buildWeeklyActivity(
        lessons: List<LessonProgressEntity>,
        exercises: List<ExerciseProgressEntity>,
        quizzes: List<QuizResultEntity>
    ): List<DailyActivityPoint> {
        val today = CodeSprintRepository.currentEpochDay()
        val labels = listOf("J-6", "J-5", "J-4", "J-3", "J-2", "Hier", "Auj")
        val xpByDay = mutableMapOf<Long, Int>()
        lessons.forEach { l ->
            val d = l.completedAt / 86_400_000L
            xpByDay[d] = (xpByDay[d] ?: 0) + l.xpEarned
        }
        exercises.filter { it.isSolved && it.solvedAt != null }.forEach { e ->
            val d = e.solvedAt!! / 86_400_000L
            xpByDay[d] = (xpByDay[d] ?: 0) + e.xpEarned
        }
        quizzes.forEach { q ->
            val d = q.completedAt / 86_400_000L
            xpByDay[d] = (xpByDay[d] ?: 0) + q.xpEarned
        }
        return (6 downTo 0).mapIndexed { index, offset ->
            val day = today - offset
            DailyActivityPoint(label = labels[index], xp = xpByDay[day] ?: 0)
        }
    }

    private fun buildBadges(
        completedLessons: Int,
        solvedExercises: Int,
        quizzes: List<QuizResultEntity>,
        langStats: List<LanguageStats>,
        streakDays: Int
    ): List<BadgeItem> {
        val hasPerfectQuiz = quizzes.any { it.totalQuestions > 0 && it.score == it.totalQuestions }
        val touchedLanguages = langStats.count { it.completedLessons > 0 || it.solvedExercises > 0 || it.quizzesTaken > 0 }
        return listOf(
            BadgeItem("first_lesson", "Premier pas", "Terminer 1 leçon", completedLessons >= 1, "rocket"),
            BadgeItem("coder_3", "Praticien", "Réussir 3 exercices", solvedExercises >= 3, "code"),
            BadgeItem("perfect_quiz", "Sans faute", "Score 100% à un quiz", hasPerfectQuiz, "star"),
            BadgeItem("polyglot", "Polyglotte", "Explorer 3 langages", touchedLanguages >= 3, "layers"),
            BadgeItem("streak_3", "Régulier", "Série de 3 jours", streakDays >= 3, "flame"),
            BadgeItem("master_10", "Sprinteur", "Terminer 10 leçons", completedLessons >= 10, "trophy")
        )
    }

    private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

    class Factory(private val repository: CodeSprintRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return CodeSprintViewModel(repository) as T
        }
    }
}
