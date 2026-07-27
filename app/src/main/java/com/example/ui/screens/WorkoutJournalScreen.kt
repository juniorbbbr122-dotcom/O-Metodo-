package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.MentalTrunfo
import com.example.data.OfficialTrunfos
import com.example.data.WorkoutLogEntity
import com.example.ui.theme.AppSkinId

@Composable
fun WorkoutJournalScreen(
    workoutLogs: List<WorkoutLogEntity>,
    skin: AppSkinId,
    onLogWorkout: (
        title: String,
        sessionType: String,
        distanceKm: Double,
        durationMinutes: Double,
        rpe: Int,
        trunfoId: Int,
        notes: String,
        importedFrom: String?
    ) -> Unit,
    onOpenAppNotice: (String) -> Unit
) {
    var titleInput by remember { mutableStateOf("") }
    var distanceInput by remember { mutableStateOf("10.0") }
    var durationInput by remember { mutableStateOf("42.5") }
    var rpeSlider by remember { mutableFloatStateOf(7f) }
    var selectedTrunfoId by remember { mutableIntStateOf(1) }
    var notesInput by remember { mutableStateOf("") }
    var selectedSessionType by remember { mutableStateOf("Tiro / Pista") }

    val appButtons = listOf(
        Pair("Strava", Color(0xFFFC4C02)),
        Pair("Garmin", Color(0xFF007CC3)),
        Pair("Polar", Color(0xFFE31B23)),
        Pair("Amazfit", Color(0xFF00A859)),
        Pair("FitBeing", Color(0xFF8B5CF6))
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        // SECTION 1: IMPORTAR TREINO DE UM APP
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Sync,
                            contentDescription = "Sync",
                            tint = skin.primaryColor,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Importar treino de um app",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = skin.textPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(appButtons) { (appName, appColor) ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(appColor.copy(alpha = 0.12f))
                                    .border(1.dp, appColor.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                                    .clickable { onOpenAppNotice(appName) }
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                                    .testTag("import_app_button_$appName")
                            ) {
                                Text(
                                    text = "📲 $appName",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = appColor
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // SECTION 2: FORMULARIO DE NOVO TREINO
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add",
                            tint = skin.primaryColor
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "REGISTRAR NOVO TREINO",
                            fontWeight = FontWeight.Black,
                            fontSize = 16.sp,
                            color = skin.textPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = titleInput,
                        onValueChange = { titleInput = it },
                        label = { Text("Título do Treino (ex: 10x400m na Pista)") },
                        modifier = Modifier.fillMaxWidth().testTag("workout_title_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = skin.primaryColor,
                            unfocusedBorderColor = skin.borderColor,
                            focusedLabelColor = skin.primaryColor,
                            unfocusedLabelColor = skin.textSecondary,
                            focusedTextColor = skin.textPrimary,
                            unfocusedTextColor = skin.textPrimary
                        ),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = distanceInput,
                            onValueChange = { distanceInput = it },
                            label = { Text("Distância (km)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f).testTag("workout_distance_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = skin.primaryColor,
                                unfocusedBorderColor = skin.borderColor,
                                focusedLabelColor = skin.primaryColor,
                                unfocusedLabelColor = skin.textSecondary,
                                focusedTextColor = skin.textPrimary,
                                unfocusedTextColor = skin.textPrimary
                            ),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = durationInput,
                            onValueChange = { durationInput = it },
                            label = { Text("Duração (min)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f).testTag("workout_duration_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = skin.primaryColor,
                                unfocusedBorderColor = skin.borderColor,
                                focusedLabelColor = skin.primaryColor,
                                unfocusedLabelColor = skin.textSecondary,
                                focusedTextColor = skin.textPrimary,
                                unfocusedTextColor = skin.textPrimary
                            ),
                            singleLine = true
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // RPE Slider
                    Text(
                        text = "Percepção de Esforço (RPE 1-10): ${rpeSlider.toInt()}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = skin.primaryColor
                    )
                    Slider(
                        value = rpeSlider,
                        onValueChange = { rpeSlider = it },
                        valueRange = 1f..10f,
                        steps = 8,
                        colors = SliderDefaults.colors(
                            thumbColor = skin.primaryColor,
                            activeTrackColor = skin.primaryColor,
                            inactiveTrackColor = skin.borderColor
                        )
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Trunfo selector
                    Text(text = "Trunfo Mental Aplicado:", fontSize = 12.sp, color = skin.textSecondary)
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(OfficialTrunfos.list) { t ->
                            val isSelected = t.id == selectedTrunfoId
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (isSelected) skin.primaryColor else Color(0xFFF1F5F9))
                                    .clickable { selectedTrunfoId = t.id }
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = "#${t.id}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) Color.White else skin.textPrimary
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            val dist = distanceInput.toDoubleOrNull() ?: 10.0
                            val dur = durationInput.toDoubleOrNull() ?: 42.0
                            onLogWorkout(
                                titleInput,
                                selectedSessionType,
                                dist,
                                dur,
                                rpeSlider.toInt(),
                                selectedTrunfoId,
                                notesInput,
                                null
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = skin.primaryColor),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("submit_workout_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("CONCLUIR TREINO (+50 XP)", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // SECTION 3: HISTORICO & COMPARATIVO DE PROXIMIDADE DA META
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.History,
                    contentDescription = "History",
                    tint = skin.primaryColor
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "HISTÓRICO & COMPARATIVO DE PERFORMANCE",
                    fontWeight = FontWeight.Black,
                    fontSize = 15.sp,
                    color = skin.textPrimary
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        if (workoutLogs.isEmpty()) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                    border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Nenhum treino registrado ainda. Preencha o formulário acima para ganhar +50 XP!",
                        fontSize = 13.sp,
                        color = skin.textSecondary,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        } else {
            items(workoutLogs) { log ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                    border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = log.title,
                                fontWeight = FontWeight.Bold,
                                color = skin.textPrimary,
                                fontSize = 15.sp
                            )
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color(0xFFECFDF5))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "${log.proximityPercentage.toInt()}% da Meta",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = skin.primaryColor
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Distância: ${log.distanceKm} km", fontSize = 12.sp, color = skin.textSecondary)
                            Text("Pace: ${log.pacePerKm}", fontSize = 12.sp, color = skin.primaryColor, fontWeight = FontWeight.Bold)
                            Text("RPE: ${log.rpe}/10", fontSize = 12.sp, color = skin.textSecondary)
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Trunfo #${log.trunfoUsedId} Aplicado",
                            fontSize = 11.sp,
                            color = skin.secondaryColor
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
