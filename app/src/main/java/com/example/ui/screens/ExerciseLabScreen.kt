package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ExerciseItem
import com.example.ui.components.SyntaxHighlighter
import com.example.ui.theme.AmberTertiary
import com.example.ui.theme.CodeBorder
import com.example.ui.theme.CodeCanvasBg
import com.example.ui.theme.CodeHeaderBg
import com.example.ui.theme.CodeString
import com.example.ui.theme.CodeTextDefault
import com.example.ui.theme.CoralError
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.JetBrainsMonoFontFamily

@Composable
fun ExerciseLabScreen(
    exercise: ExerciseItem,
    savedCode: String?,
    alreadySolved: Boolean,
    onBack: () -> Unit,
    onSubmit: (String) -> Boolean,
    modifier: Modifier = Modifier
) {
    val accent = Color(exercise.languageId.accentHex)
    var codeInput by remember(exercise.id) {
        mutableStateOf(savedCode?.takeIf { it.isNotBlank() } ?: exercise.starterInput)
    }
    var validationState by remember(exercise.id) {
        mutableStateOf<Boolean?>(if (alreadySolved) true else null)
    }
    var showHint by remember(exercise.id) { mutableStateOf(false) }
    var showSolution by remember(exercise.id) { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
        ) {
            // Barre supérieure
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("exercise_back_button")) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Retour",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
                Text(
                    text = "${exercise.languageId.shortBadge} • Atelier",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 12.sp,
                    color = accent,
                    fontWeight = FontWeight.SemiBold
                )
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = if (validationState == true) EmeraldAccent.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Text(
                        text = if (validationState == true) "Validé" else "+${exercise.xpReward} XP",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        color = if (validationState == true) EmeraldAccent else accent,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Enoncé
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = accent.copy(alpha = 0.16f)
                        ) {
                            Text(
                                text = exercise.difficulty,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.sp,
                                color = accent,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Text(
                            text = exercise.languageId.displayName,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = exercise.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = exercise.prompt,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Éditeur interactif sombre
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = CodeCanvasBg,
                    border = BorderStroke(
                        1.dp,
                        when (validationState) {
                            true -> EmeraldAccent.copy(alpha = 0.7f)
                            false -> CoralError.copy(alpha = 0.7f)
                            null -> CodeBorder
                        }
                    )
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(CodeHeaderBg)
                                .padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "exercice.${exercise.languageId.fileExtension}",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 12.sp,
                                color = accent
                            )
                            Text(
                                text = "Vérification hors ligne",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.sp,
                                color = Color(0xFF94A3B8)
                            )
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            if (exercise.contextCodeBefore.isNotBlank()) {
                                Text(
                                    text = SyntaxHighlighter.highlight(
                                        exercise.contextCodeBefore.trimEnd('\n'),
                                        exercise.languageId
                                    ),
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 13.sp,
                                    lineHeight = 20.sp
                                )
                            }

                            OutlinedTextField(
                                value = codeInput,
                                onValueChange = {
                                    codeInput = it
                                    if (validationState == false) validationState = null
                                },
                                placeholder = {
                                    Text(
                                        text = exercise.blankPlaceholder,
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 13.sp,
                                        color = Color(0xFF475569)
                                    )
                                },
                                textStyle = MaterialTheme.typography.bodyLarge.copy(
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 13.sp,
                                    color = CodeTextDefault
                                ),
                                singleLine = false,
                                maxLines = 4,
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = Color(0xFF0E1729),
                                    unfocusedContainerColor = Color(0xFF0E1729),
                                    focusedBorderColor = accent,
                                    unfocusedBorderColor = CodeBorder,
                                    cursorColor = accent
                                ),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("exercise_code_input")
                            )

                            if (exercise.contextCodeAfter.isNotBlank()) {
                                Text(
                                    text = SyntaxHighlighter.highlight(
                                        exercise.contextCodeAfter.trimStart('\n'),
                                        exercise.languageId
                                    ),
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 13.sp,
                                    lineHeight = 20.sp
                                )
                            }
                        }

                        // Barre de raccourcis symboles de code
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(CodeHeaderBg)
                                .horizontalScroll(rememberScrollState())
                                .padding(horizontal = 10.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            exercise.languageId.syntaxChips.forEach { token ->
                                Surface(
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable { codeInput += token },
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(0xFF192640),
                                    border = BorderStroke(1.dp, CodeBorder)
                                ) {
                                    Text(
                                        text = token,
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 12.sp,
                                        color = CodeTextDefault,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Boutons Indice & Solution
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { showHint = !showHint },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("exercise_hint_button"),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, AmberTertiary.copy(alpha = 0.5f))
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lightbulb,
                            contentDescription = null,
                            tint = AmberTertiary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text("Indice", color = AmberTertiary)
                    }
                    OutlinedButton(
                        onClick = {
                            showSolution = !showSolution
                            if (showSolution) codeInput = exercise.solutionCode
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("exercise_solution_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Visibility,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text("Solution")
                    }
                }

                AnimatedVisibility(visible = showHint) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = AmberTertiary.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, AmberTertiary.copy(alpha = 0.35f))
                    ) {
                        Text(
                            text = "Indice : ${exercise.hint}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }

                // Résultat de vérification
                AnimatedVisibility(visible = validationState != null) {
                    val isOk = validationState == true
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = if (isOk) EmeraldAccent.copy(alpha = 0.12f) else CoralError.copy(alpha = 0.12f),
                        border = BorderStroke(
                            1.dp,
                            if (isOk) EmeraldAccent.copy(alpha = 0.45f) else CoralError.copy(alpha = 0.45f)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = if (isOk) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                                    contentDescription = null,
                                    tint = if (isOk) EmeraldAccent else CoralError,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = if (isOk) "Bravo ! Exercice réussi" else "Pas tout à fait — vérifiez la syntaxe",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (isOk) EmeraldAccent else CoralError
                                )
                            }
                            if (isOk) {
                                Text(
                                    text = "Sortie attendue : ${exercise.expectedOutput}",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 12.sp,
                                    color = CodeString
                                )
                                Text(
                                    text = exercise.explanation,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            } else {
                                Text(
                                    text = "Comparez attentivement les opérateurs, guillemets et points-virgules, ou affichez l'indice.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))
            }

            // Bouton Exécuter / Vérifier
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Button(
                        onClick = {
                            validationState = onSubmit(codeInput)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("exercise_verify_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (validationState == true) EmeraldAccent else accent,
                            contentColor = Color(0xFF07111F)
                        ),
                        contentPadding = PaddingValues(horizontal = 16.dp)
                    ) {
                        Icon(
                            imageVector = if (validationState == true) Icons.Rounded.CheckCircle else Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = if (validationState == true) "Revérifier la solution" else "Vérifier mon code",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}
