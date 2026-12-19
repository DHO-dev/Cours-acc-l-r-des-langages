package com.example.data

import com.example.data.local.ActivityLogEntity
import com.example.data.local.AppDao
import com.example.data.local.AppSettingsEntity
import com.example.data.local.ExerciseProgressEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.QuizResultEntity
import com.example.data.local.UserProfileEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CodeSprintRepository(private val dao: AppDao) {

    val profiles: Flow<List<UserProfileEntity>> = dao.observeAllProfiles()
    val activeProfile: Flow<UserProfileEntity?> = dao.observeActiveProfile()
    val allLessonsProgress: Flow<List<LessonProgressEntity>> = dao.observeAllLessonProgress()
    val allExercisesProgress: Flow<List<ExerciseProgressEntity>> = dao.observeAllExerciseProgress()
    val allQuizResults: Flow<List<QuizResultEntity>> = dao.observeAllQuizResults()

    val darkModeEnabled: Flow<Boolean> = dao.observeSettings().map { it?.darkModeEnabled ?: true }

    fun observeLessonsForUser(userId: Long): Flow<List<LessonProgressEntity>> =
        dao.observeLessonProgress(userId)

    fun observeExercisesForUser(userId: Long): Flow<List<ExerciseProgressEntity>> =
        dao.observeExerciseProgress(userId)

    fun observeQuizzesForUser(userId: Long): Flow<List<QuizResultEntity>> =
        dao.observeQuizResults(userId)

    fun observeActivityForUser(userId: Long): Flow<List<ActivityLogEntity>> =
        dao.observeActivityLogs(userId)

    suspend fun ensureDefaultData() {
        val existing = dao.getAllProfilesOnce()
        if (existing.isEmpty()) {
            dao.insertProfile(
                UserProfileEntity(
                    name = "Alex",
                    initials = "AL",
                    avatarColorIndex = 0,
                    dailyGoalMinutes = 20,
                    isActive = true
                )
            )
            dao.upsertSettings(AppSettingsEntity(id = 1, darkModeEnabled = true))
        } else if (existing.none { it.isActive }) {
            dao.switchActiveProfile(existing.first().id)
        }
    }

    suspend fun createProfile(name: String, colorIndex: Int, dailyGoalMinutes: Int): Long {
        val trimmed = name.trim().ifEmpty { "Apprenant" }
        val initials = buildInitials(trimmed)
        val id = dao.insertProfile(
            UserProfileEntity(
                name = trimmed,
                initials = initials,
                avatarColorIndex = colorIndex,
                dailyGoalMinutes = dailyGoalMinutes,
                isActive = false
            )
        )
        dao.switchActiveProfile(id)
        return id
    }

    suspend fun updateProfile(profileId: Long, name: String, colorIndex: Int, dailyGoalMinutes: Int) {
        val trimmed = name.trim().ifEmpty { "Apprenant" }
        dao.updateProfile(profileId, trimmed, buildInitials(trimmed), colorIndex, dailyGoalMinutes)
    }

    suspend fun switchProfile(profileId: Long) {
        dao.switchActiveProfile(profileId)
    }

    suspend fun deleteProfile(profileId: Long) {
        val all = dao.getAllProfilesOnce()
        if (all.size <= 1) return
        val wasActive = all.firstOrNull { it.id == profileId }?.isActive == true
        dao.deleteProfile(profileId)
        if (wasActive) {
            val remaining = all.firstOrNull { it.id != profileId }
            if (remaining != null) {
                dao.switchActiveProfile(remaining.id)
            }
        }
    }

    suspend fun resetProgress(userId: Long) {
        dao.resetUserProgress(userId)
    }

    suspend fun setDarkMode(enabled: Boolean) {
        dao.upsertSettings(AppSettingsEntity(id = 1, darkModeEnabled = enabled))
    }

    suspend fun markLessonCompleted(userId: Long, lesson: LessonContent, alreadyCompleted: Boolean) {
        dao.upsertLessonProgress(
            LessonProgressEntity(
                userId = userId,
                lessonId = lesson.id,
                languageCode = lesson.languageId.code,
                completedAt = System.currentTimeMillis(),
                xpEarned = lesson.xpReward
            )
        )
        if (!alreadyCompleted) {
            logActivity(userId, lesson.xpReward)
        }
    }

    suspend fun saveExerciseAttempt(
        userId: Long,
        exercise: ExerciseItem,
        submittedCode: String,
        isSolved: Boolean,
        previousAttempts: Int,
        alreadySolved: Boolean
    ) {
        val earnedXp = if (isSolved) exercise.xpReward else 0
        dao.upsertExerciseProgress(
            ExerciseProgressEntity(
                userId = userId,
                exerciseId = exercise.id,
                languageCode = exercise.languageId.code,
                lastCode = submittedCode,
                isSolved = isSolved || alreadySolved,
                attempts = previousAttempts + 1,
                solvedAt = if (isSolved || alreadySolved) System.currentTimeMillis() else null,
                xpEarned = if (isSolved || alreadySolved) exercise.xpReward else 0
            )
        )
        if (isSolved && !alreadySolved) {
            logActivity(userId, earnedXp)
        }
    }

    suspend fun saveQuizResult(
        userId: Long,
        languageId: LanguageId,
        score: Int,
        totalQuestions: Int,
        xpEarned: Int
    ) {
        dao.insertQuizResult(
            QuizResultEntity(
                userId = userId,
                languageCode = languageId.code,
                score = score,
                totalQuestions = totalQuestions,
                completedAt = System.currentTimeMillis(),
                xpEarned = xpEarned
            )
        )
        if (xpEarned > 0) {
            logActivity(userId, xpEarned)
        }
    }

    private suspend fun logActivity(userId: Long, xp: Int) {
        val day = currentEpochDay()
        dao.insertActivityLog(
            ActivityLogEntity(
                userId = userId,
                epochDay = day,
                xpEarned = xp
            )
        )
    }

    private fun buildInitials(name: String): String {
        val parts = name.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        return when {
            parts.size >= 2 -> "${parts[0].first().uppercaseChar()}${parts[1].first().uppercaseChar()}"
            parts.isNotEmpty() -> parts[0].take(2).uppercase()
            else -> "CS"
        }
    }

    companion object {
        fun currentEpochDay(): Long = System.currentTimeMillis() / 86_400_000L
    }
}
