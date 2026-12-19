package com.example.data

enum class LanguageId(
    val code: String,
    val displayName: String,
    val shortBadge: String,
    val accentHex: Long,
    val tagline: String,
    val level: String,
    val estimatedMinutes: Int,
    val description: String,
    val syntaxChips: List<String>
) {
    C(
        code = "c",
        displayName = "Langage C",
        shortBadge = "C",
        accentHex = 0xFF60A5FA,
        tagline = "Système, mémoire et performance",
        level = "Complet",
        estimatedMinutes = 75,
        description = "Maîtrisez la base de l'informatique moderne : compilation, types, boucles, chaînes, pointeurs, malloc/free, structs et fichiers.",
        syntaxChips = listOf(";", "{", "}", "(", ")", "*", "&", "%d", "==", "->")
    ),
    PYTHON(
        code = "python",
        displayName = "Python",
        shortBadge = "PY",
        accentHex = 0xFFFBBF24,
        tagline = "Clarté, data et automatisation",
        level = "Complet",
        estimatedMinutes = 70,
        description = "Écrivez du code concis et professionnel : types, boucles pythoniques, structures de données, compréhensions, POO, dataclasses et JSON.",
        syntaxChips = listOf(":", "(", ")", "[", "]", "=", "==", "in", "def", "return")
    ),
    PHP(
        code = "php",
        displayName = "PHP",
        shortBadge = "PHP",
        accentHex = 0xFFA78BFA,
        tagline = "Serveur web, API et back-end",
        level = "Complet",
        estimatedMinutes = 70,
        description = "Développez des back-ends PHP 8 sécurisés : typage strict, match(), tableaux, fonctions, formulaires, sessions, API JSON, PDO et XSS.",
        syntaxChips = listOf("$", ";", "=>", "->", ".", "<?php", "[", "]", "==", "echo")
    ),
    JAVA(
        code = "java",
        displayName = "Java",
        shortBadge = "JV",
        accentHex = 0xFFFB923C,
        tagline = "Architecture orientée objet robuste",
        level = "Complet",
        estimatedMinutes = 78,
        description = "Apprenez Java moderne : JVM, POO, interfaces, records, enums, Optional, collections, API Stream, fichiers NIO et multithreading.",
        syntaxChips = listOf(";", "{", "}", "(", ")", "new", ".", "public", "static", "==")
    ),
    JAVASCRIPT(
        code = "javascript",
        displayName = "JavaScript",
        shortBadge = "JS",
        accentHex = 0xFFEAB308,
        tagline = "Web interactif et asynchrone",
        level = "Complet",
        estimatedMinutes = 69,
        description = "Dominez ES6+ et le web moderne : const/let, closures, déstructuration, ?./??, map/filter/reduce, DOM, localStorage et async/await.",
        syntaxChips = listOf("=>", "{", "}", "(", ")", "const", "===", "`", ";", ".")
    );

    companion object {
        fun fromCode(code: String?): LanguageId =
            entries.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: PYTHON
    }
}

data class LessonSection(
    val heading: String,
    val body: String,
    val codeSnippet: String? = null,
    val codeOutput: String? = null,
    val tip: String? = null
)

data class LessonContent(
    val id: String,
    val languageId: LanguageId,
    val orderIndex: Int,
    val title: String,
    val summary: String,
    val durationMinutes: Int,
    val sections: List<LessonSection>,
    val keyTakeaways: List<String>,
    val xpReward: Int = 50
)

data class ExerciseItem(
    val id: String,
    val languageId: LanguageId,
    val lessonId: String,
    val orderIndex: Int,
    val title: String,
    val difficulty: String,
    val prompt: String,
    val contextCodeBefore: String,
    val contextCodeAfter: String,
    val starterInput: String,
    val blankPlaceholder: String,
    val hint: String,
    val acceptedAnswers: List<String>,
    val solutionCode: String,
    val expectedOutput: String,
    val explanation: String,
    val xpReward: Int = 75
)

data class QuizQuestion(
    val id: String,
    val languageId: LanguageId,
    val prompt: String,
    val codeSnippet: String? = null,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val xpReward: Int = 25
)

data class BadgeItem(
    val id: String,
    val title: String,
    val description: String,
    val unlocked: Boolean,
    val iconName: String
)
