package com.example.ui.components

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import com.example.data.LanguageId
import com.example.ui.theme.CodeComment
import com.example.ui.theme.CodeKeyword
import com.example.ui.theme.CodeNumber
import com.example.ui.theme.CodeString
import com.example.ui.theme.CodeTextDefault
import com.example.ui.theme.CodeType
import com.example.ui.theme.CodeVariable

object SyntaxHighlighter {

    private val cKeywords = setOf(
        "int", "float", "double", "char", "void", "const", "return", "if", "else",
        "for", "while", "do", "switch", "case", "break", "continue", "default",
        "typedef", "struct", "enum", "sizeof", "unsigned", "long", "NULL",
        "malloc", "calloc", "realloc", "free", "fopen", "fclose"
    )

    private val sqlKeywords = setOf(
        "SELECT", "FROM", "WHERE", "JOIN", "INNER", "LEFT", "RIGHT", "CROSS", "ON",
        "GROUP", "BY", "HAVING", "ORDER", "ASC", "DESC", "AS", "COUNT", "SUM", "AVG",
        "MIN", "MAX", "CREATE", "TABLE", "VIEW", "INDEX", "ALTER", "DROP", "PRIMARY",
        "KEY", "FOREIGN", "REFERENCES", "UNIQUE", "NOT", "NULL", "CHECK", "DEFAULT",
        "CONSTRAINT", "AUTO_INCREMENT", "DELETE", "CASCADE", "RESTRICT", "INSERT",
        "INTO", "VALUES", "UPDATE", "SET", "BEGIN", "COMMIT", "ROLLBACK", "AND", "OR",
        "IS", "CURRENT_DATE"
    )

    private val commonKeywords = mapOf(
        LanguageId.C to cKeywords,
        LanguageId.SDA to cKeywords,
        LanguageId.PYTHON to setOf(
            "def", "class", "return", "if", "elif", "else", "for", "while", "in", "and",
            "or", "not", "True", "False", "None", "import", "from", "self", "super",
            "print", "len", "range", "try", "except", "finally", "with", "as", "match",
            "case", "lambda", "pass"
        ),
        LanguageId.PHP to setOf(
            "echo", "function", "return", "if", "else", "foreach", "for", "while", "as",
            "class", "public", "private", "readonly", "new", "match", "default", "fn",
            "float", "int", "string", "bool", "void", "declare", "require_once",
            "array_filter", "array_map", "array_reduce", "count", "true", "false"
        ),
        LanguageId.JAVA to setOf(
            "public", "private", "protected", "static", "void", "class", "interface",
            "implements", "extends", "record", "enum", "final", "return", "if", "else",
            "switch", "case", "default", "for", "try", "catch", "throw", "new", "import",
            "boolean", "int", "double", "var", "true", "false", "null", "super", "this"
        ),
        LanguageId.JAVASCRIPT to setOf(
            "const", "let", "var", "function", "return", "if", "else", "for", "of",
            "async", "await", "try", "catch", "finally", "throw", "true", "false",
            "null", "undefined", "new", "typeof", "console", "Promise", "fetch",
            "document", "localStorage", "JSON", "Object", "Number"
        ),
        LanguageId.MERISE to sqlKeywords
    )

    private val commonTypes = setOf(
        "String", "StringBuilder", "List", "ArrayList", "Map", "HashMap", "Set", "HashSet",
        "Integer", "System", "Objects", "Optional", "Path", "Files", "ExecutorService",
        "Executors", "Future", "IOException", "NumberFormatException", "IllegalArgumentException",
        "Joueur", "Apprenant", "Niveau", "FILE", "Compte", "Etudiant", "Notifiable",
        "EmailNotifier", "Employe", "Dev", "Cours", "Utilisateur", "Langage", "LangageWeb",
        "PDO", "Math", "Error",
        // Types SDA (C)
        "Noeud", "DNoeud", "NoeudAbr", "Pile", "File", "Arete", "Graphe", "size_t",
        // Types SQL (Merise)
        "INT", "VARCHAR", "DATE", "DECIMAL", "BOOLEAN", "TEXT", "BIGINT", "CHAR"
    )

    private val tokenRegex = Regex(
        """(//[^\n]*|--[^\n]*|#include[^\n]*|\#[^\n]*)|("(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*'|`(?:\\.|[^`\\])*`)|(\$\w+)|(\b\d+(?:\.\d+)?f?\b)|(\b[A-Za-z_][A-Za-z0-9_]*\b)"""
    )

    fun highlight(code: String, languageId: LanguageId): AnnotatedString {
        val keywords = commonKeywords[languageId].orEmpty()
        val isSql = languageId == LanguageId.MERISE
        return buildAnnotatedString {
            append(code)
            addStyle(SpanStyle(color = CodeTextDefault), 0, code.length)

            for (match in tokenRegex.findAll(code)) {
                val range = match.range
                val comment = match.groups[1]
                val string = match.groups[2]
                val variable = match.groups[3]
                val number = match.groups[4]
                val word = match.groups[5]

                when {
                    comment != null -> {
                        val color = if (comment.value.startsWith("#include")) CodeKeyword else CodeComment
                        addStyle(SpanStyle(color = color), range.first, range.last + 1)
                    }
                    string != null -> {
                        addStyle(SpanStyle(color = CodeString), range.first, range.last + 1)
                    }
                    variable != null && languageId == LanguageId.PHP -> {
                        addStyle(SpanStyle(color = CodeVariable), range.first, range.last + 1)
                    }
                    number != null -> {
                        addStyle(SpanStyle(color = CodeNumber), range.first, range.last + 1)
                    }
                    word != null -> {
                        val token = if (isSql) word.value.uppercase() else word.value
                        when {
                            token in keywords -> addStyle(
                                SpanStyle(color = CodeKeyword, fontWeight = FontWeight.Medium),
                                range.first,
                                range.last + 1
                            )
                            token in commonTypes -> addStyle(
                                SpanStyle(color = CodeType),
                                range.first,
                                range.last + 1
                            )
                        }
                    }
                }
            }
        }
    }
}
