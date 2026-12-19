package com.example.data

object CurriculumCatalog {

    val languages: List<LanguageId> = LanguageId.entries

    val allLessons: List<LessonContent> =
        CurriculumC.lessons +
            CurriculumPython.lessons +
            CurriculumPhp.lessons +
            CurriculumJava.lessons +
            CurriculumJavaScript.lessons +
            CurriculumMerise.lessons +
            CurriculumSda.lessons

    val allExercises: List<ExerciseItem> =
        CurriculumC.exercises +
            CurriculumPython.exercises +
            CurriculumPhp.exercises +
            CurriculumJava.exercises +
            CurriculumJavaScript.exercises +
            CurriculumMerise.exercises +
            CurriculumSda.exercises

    val allQuizzes: List<QuizQuestion> =
        CurriculumC.quizzes +
            CurriculumPython.quizzes +
            CurriculumPhp.quizzes +
            CurriculumJava.quizzes +
            CurriculumJavaScript.quizzes +
            CurriculumMerise.quizzes +
            CurriculumSda.quizzes

    fun lessonsFor(languageId: LanguageId): List<LessonContent> =
        allLessons.filter { it.languageId == languageId }.sortedBy { it.orderIndex }

    fun lessonById(id: String): LessonContent? =
        allLessons.firstOrNull { it.id == id }

    fun exercisesFor(languageId: LanguageId): List<ExerciseItem> =
        allExercises.filter { it.languageId == languageId }.sortedBy { it.orderIndex }

    fun exerciseById(id: String): ExerciseItem? =
        allExercises.firstOrNull { it.id == id }

    fun quizzesFor(languageId: LanguageId): List<QuizQuestion> =
        allQuizzes.filter { it.languageId == languageId }

    fun evaluateExercise(exercise: ExerciseItem, userInput: String): Boolean {
        val normalizedUser = normalizeCode(userInput)
        if (normalizedUser.isEmpty()) return false
        return exercise.acceptedAnswers.any { accepted ->
            normalizeCode(accepted) == normalizedUser
        }
    }

    private fun normalizeCode(raw: String): String {
        return raw.trim()
            .replace("\r\n", "\n")
            .replace(Regex("\\s+"), " ")
            .replace(" ;", ";")
            .replace("( ", "(")
            .replace(" )", ")")
            .replace("[ ", "[")
            .replace(" ]", "]")
    }
}
