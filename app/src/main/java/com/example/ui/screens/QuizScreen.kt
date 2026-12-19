package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CurriculumCatalog
import com.example.data.LanguageId
import com.example.ui.components.CircularMasteryRing
import com.example.ui.components.CodeBlockCard
import com.example.ui.theme.CoralError
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.JetBrainsMonoFontFamily

@Composable
fun QuizScreen(
    languageId: LanguageId,
    onBack: () -> Unit,
    onQuizCompleted: (score: Int, total: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val questions = remember(languageId) { CurriculumCatalog.quizzesFor(languageId) }
    val accent = Color(languageId.accentHex)

    var currentIndex by remember(languageId) { mutableIntStateOf(0) }
    var selectedOption by remember(languageId, currentIndex) { mutableStateOf<Int?>(null) }
    var score by remember(languageId) { mutableIntStateOf(0) }
    var finished by remember(languageId) { mutableStateOf(false) }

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
                IconButton(onClick = onBack, modifier = Modifier.testTag("quiz_back_button")) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Quitter le quiz",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
                Text(
                    text = if (finished) "Résultat du quiz" else "Quiz ${languageId.displayName}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = if (finished) "${score}/${questions.size}" else "${currentIndex + 1}/${questions.size}",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 12.sp,
                    color = accent,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(end = 14.dp)
                )
            }

            if (!finished) {
                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / questions.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp),
                    color = accent,
                    trackColor = MaterialTheme.colorScheme.outlineVariant,
                    strokeCap = StrokeCap.Round
                )

                val q = questions[currentIndex]
                val hasAnswered = selectedOption != null
                val isCorrect = selectedOption == q.correctIndex

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = q.prompt,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    if (q.codeSnippet != null) {
                        CodeBlockCard(code = q.codeSnippet, languageId = languageId)
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        q.options.forEachIndexed { idx, option ->
                            val isSelected = selectedOption == idx
                            val isRightOption = idx == q.correctIndex

                            val borderColor = when {
                                !hasAnswered -> MaterialTheme.colorScheme.outlineVariant
                                isRightOption -> EmeraldAccent
                                isSelected && !isRightOption -> CoralError
                                else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                            }
                            val bgColor = when {
                                !hasAnswered -> MaterialTheme.colorScheme.surface
                                isRightOption -> EmeraldAccent.copy(alpha = 0.14f)
                                isSelected && !isRightOption -> CoralError.copy(alpha = 0.14f)
                                else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
                            }

                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable(enabled = !hasAnswered) {
                                        selectedOption = idx
                                        if (idx == q.correctIndex) score++
                                    }
                                    .testTag("quiz_option_$idx"),
                                shape = RoundedCornerShape(16.dp),
                                color = bgColor,
                                border = BorderStroke(1.2.dp, borderColor)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = option,
                                        style = MaterialTheme.typography.bodyLarge.copy(
                                            fontWeight = if (isSelected || (hasAnswered && isRightOption)) {
                                                FontWeight.SemiBold
                                            } else {
                                                FontWeight.Normal
                                            }
                                        ),
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (hasAnswered && isRightOption) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = "Bonne réponse",
                                            tint = EmeraldAccent,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    } else if (hasAnswered && isSelected) {
                                        Icon(
                                            imageVector = Icons.Rounded.Close,
                                            contentDescription = "Mauvaise réponse",
                                            tint = CoralError,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    AnimatedVisibility(visible = hasAnswered) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            color = if (isCorrect) EmeraldAccent.copy(alpha = 0.12f) else accent.copy(alpha = 0.12f),
                            border = BorderStroke(
                                1.dp,
                                if (isCorrect) EmeraldAccent.copy(alpha = 0.4f) else accent.copy(alpha = 0.4f)
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = if (isCorrect) "Exact ! +${q.xpReward} XP" else "Explication",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (isCorrect) EmeraldAccent else accent
                                )
                                Text(
                                    text = q.explanation,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                // Bouton suivant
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
                                if (currentIndex < questions.lastIndex) {
                                    currentIndex++
                                } else {
                                    finished = true
                                    onQuizCompleted(score, questions.size)
                                }
                            },
                            enabled = hasAnswered,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("quiz_next_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = accent,
                                contentColor = Color(0xFF07111F)
                            )
                        ) {
                            Text(
                                text = if (currentIndex < questions.lastIndex) "Question suivante" else "Voir le résultat"
                            )
                            Spacer(Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            } else {
                // Écran de synthèse finale
                val pct = if (questions.isEmpty()) 0 else (score * 100) / questions.size
                val xpEarned = score * 25 + if (score == questions.size) 40 else 0
                val ringColor = if (pct >= 60) EmeraldAccent else accent

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.EmojiEvents,
                        contentDescription = null,
                        tint = ringColor,
                        modifier = Modifier.size(44.dp)
                    )
                    Spacer(Modifier.height(16.dp))
                    CircularMasteryRing(
                        progress = pct / 100f,
                        accentColor = ringColor,
                        size = 132.dp,
                        strokeWidth = 10.dp,
                        label = "$pct%"
                    )
                    Spacer(Modifier.height(20.dp))
                    Text(
                        text = when {
                            pct == 100 -> "Score parfait !"
                            pct >= 80 -> "Excellente maîtrise"
                            pct >= 60 -> "Très bon travail"
                            else -> "Continuez l'entraînement"
                        },
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "$score bonnes réponses sur ${questions.size} • +$xpEarned XP ajoutés à votre profil",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(28.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                currentIndex = 0
                                selectedOption = null
                                score = 0
                                finished = false
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("quiz_retry_button"),
                            shape = RoundedCornerShape(14.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text("Rejouer")
                        }
                        Button(
                            onClick = onBack,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("quiz_finish_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = accent,
                                contentColor = Color(0xFF07111F)
                            )
                        ) {
                            Text("Terminer")
                        }
                    }
                }
            }
        }
    }
}
