package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {

    @Query("SELECT * FROM user_profiles ORDER BY createdAt ASC")
    fun observeAllProfiles(): Flow<List<UserProfileEntity>>

    @Query("SELECT * FROM user_profiles ORDER BY createdAt ASC")
    suspend fun getAllProfilesOnce(): List<UserProfileEntity>

    @Query("SELECT * FROM user_profiles WHERE isActive = 1 LIMIT 1")
    fun observeActiveProfile(): Flow<UserProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: UserProfileEntity): Long

    @Query("UPDATE user_profiles SET isActive = 0")
    suspend fun clearActiveFlags()

    @Query("UPDATE user_profiles SET isActive = 1 WHERE id = :profileId")
    suspend fun setActiveFlag(profileId: Long)

    @Transaction
    suspend fun switchActiveProfile(profileId: Long) {
        clearActiveFlags()
        setActiveFlag(profileId)
    }

    @Query("UPDATE user_profiles SET name = :name, initials = :initials, avatarColorIndex = :colorIndex, dailyGoalMinutes = :goalMinutes WHERE id = :profileId")
    suspend fun updateProfile(profileId: Long, name: String, initials: String, colorIndex: Int, goalMinutes: Int)

    @Query("DELETE FROM user_profiles WHERE id = :profileId")
    suspend fun deleteProfile(profileId: Long)

    // Progression cours
    @Query("SELECT * FROM lesson_progress WHERE userId = :userId")
    fun observeLessonProgress(userId: Long): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress")
    fun observeAllLessonProgress(): Flow<List<LessonProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLessonProgress(progress: LessonProgressEntity)

    @Query("DELETE FROM lesson_progress WHERE userId = :userId")
    suspend fun clearLessonProgress(userId: Long)

    // Progression exercices
    @Query("SELECT * FROM exercise_progress WHERE userId = :userId")
    fun observeExerciseProgress(userId: Long): Flow<List<ExerciseProgressEntity>>

    @Query("SELECT * FROM exercise_progress")
    fun observeAllExerciseProgress(): Flow<List<ExerciseProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertExerciseProgress(progress: ExerciseProgressEntity)

    @Query("DELETE FROM exercise_progress WHERE userId = :userId")
    suspend fun clearExerciseProgress(userId: Long)

    // Résultats quiz
    @Query("SELECT * FROM quiz_results WHERE userId = :userId ORDER BY completedAt DESC")
    fun observeQuizResults(userId: Long): Flow<List<QuizResultEntity>>

    @Query("SELECT * FROM quiz_results")
    fun observeAllQuizResults(): Flow<List<QuizResultEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizResult(result: QuizResultEntity)

    @Query("DELETE FROM quiz_results WHERE userId = :userId")
    suspend fun clearQuizResults(userId: Long)

    // Activité quotidienne (streak & graphique 7 jours)
    @Query("SELECT * FROM activity_logs WHERE userId = :userId ORDER BY epochDay DESC")
    fun observeActivityLogs(userId: Long): Flow<List<ActivityLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertActivityLog(log: ActivityLogEntity)

    @Query("DELETE FROM activity_logs WHERE userId = :userId")
    suspend fun clearActivityLogs(userId: Long)

    @Transaction
    suspend fun resetUserProgress(userId: Long) {
        clearLessonProgress(userId)
        clearExerciseProgress(userId)
        clearQuizResults(userId)
        clearActivityLogs(userId)
    }

    // Paramètres d'application
    @Query("SELECT * FROM app_settings WHERE id = 1 LIMIT 1")
    fun observeSettings(): Flow<AppSettingsEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSettings(settings: AppSettingsEntity)
}
