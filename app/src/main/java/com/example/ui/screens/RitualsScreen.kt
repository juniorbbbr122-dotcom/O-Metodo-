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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Nightlight
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.data.DailyReadinessEntity
import com.example.data.UserProfileEntity
import com.example.ui.theme.AppSkinId

@Composable
fun RitualsScreen(
    profile: UserProfileEntity,
    todayReadiness: DailyReadinessEntity?,
    skin: AppSkinId,
    onSaveReadiness: (energy: Int, focus: Int, sleep: Int, hydration: Int, muscle: Int) -> Unit,
    onToggleRitual: (String) -> Unit
) {
    var activeSubTab by remember { mutableIntStateOf(0) } // 0: Rituais, 1: Radar de Prontidão

    // Sliders for Radar
    var energySlider by remember { mutableFloatStateOf(todayReadiness?.energy?.toFloat() ?: 4f) }
    var focusSlider by remember { mutableFloatStateOf(todayReadiness?.focus?.toFloat() ?: 4f) }
    var sleepSlider by remember { mutableFloatStateOf(todayReadiness?.sleepQuality?.toFloat() ?: 4f) }
    var hydrationSlider by remember { mutableFloatStateOf(todayReadiness?.hydration?.toFloat() ?: 4f) }
    var muscleSlider by remember { mutableFloatStateOf(todayReadiness?.muscleRecovery?.toFloat() ?: 3f) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        // TOP SUB-NAVIGATION
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                val tabs = listOf("⚡ Rituais Diários", "🔋 Radar de Prontidão")
                tabs.forEachIndexed { index, tabTitle ->
                    val isSelected = activeSubTab == index
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 4.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isSelected) skin.primaryColor else skin.surfaceColor)
                            .border(1.dp, if (isSelected) skin.primaryColor else skin.borderColor, RoundedCornerShape(12.dp))
                            .clickable { activeSubTab = index }
                            .padding(vertical = 10.dp)
                            .testTag("rituals_subtab_$index"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = tabTitle,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = if (isSelected) Color.White else skin.textPrimary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        if (activeSubTab == 0) {
            // RITUAIS DIÁRIOS
            item {
                Text(
                    text = "RITUAIS DE DISCIPLINA SEVERA",
                    fontWeight = FontWeight.Black,
                    fontSize = 15.sp,
                    color = skin.textPrimary
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            // 🌅 RITUAL MATINAL
            item {
                RitualCard(
                    title = "🌅 RITUAL MATINAL",
                    description = "Ativação mental, hidratação (500ml) e definição da meta do dia.",
                    isDone = profile.morningRitualDone,
                    skin = skin,
                    onToggle = { onToggleRitual("MORNING") },
                    testTag = "toggle_morning_ritual"
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            // ⚡ RITUAL PRÉ-CORRIDA
            item {
                RitualCard(
                    title = "⚡ RITUAL PRÉ-CORRIDA",
                    description = "Ativação do Trunfo Mental, aquecimento guiado e teste de prontidão.",
                    isDone = profile.preRunRitualDone,
                    skin = skin,
                    onToggle = { onToggleRitual("PRERUN") },
                    testTag = "toggle_prerun_ritual"
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            // 🌙 RITUAL DE RECUPERAÇÃO
            item {
                RitualCard(
                    title = "🌙 RITUAL DE RECUPERAÇÃO",
                    description = "Diário pós-treino, registro de RPE, sono reparador e leitura técnica.",
                    isDone = profile.recoveryRitualDone,
                    skin = skin,
                    onToggle = { onToggleRitual("RECOVERY") },
                    testTag = "toggle_recovery_ritual"
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
        } else {
            // RADAR DE RECUPERAÇÃO E PRONTIDÃO
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "🔋 RADAR DE PRONTIDÃO",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Black,
                                    color = skin.textPrimary
                                )
                                Text(
                                    text = "Avaliação física e neurocognitiva diária",
                                    fontSize = 12.sp,
                                    color = skin.textSecondary
                                )
                            }

                            val score = ((energySlider + focusSlider + sleepSlider + hydrationSlider + muscleSlider) * 4).toInt()
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Color(0xFFECFDF5))
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = "$score%",
                                    fontWeight = FontWeight.Black,
                                    color = skin.primaryColor,
                                    fontSize = 16.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Slider 1: Energia
                        MetricSliderItem("🔋 Energia", energySlider, skin) { energySlider = it }
                        // Slider 2: Foco / Prontidão Mental
                        MetricSliderItem("🧠 Foco / Prontidão Mental", focusSlider, skin) { focusSlider = it }
                        // Slider 3: Qualidade do Sono
                        MetricSliderItem("😴 Qualidade do Sono", sleepSlider, skin) { sleepSlider = it }
                        // Slider 4: Hidratação
                        MetricSliderItem("💧 Hidratação", hydrationSlider, skin) { hydrationSlider = it }
                        // Slider 5: Recuperação Muscular
                        MetricSliderItem("🦵 Recuperação Muscular", muscleSlider, skin) { muscleSlider = it }

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = {
                                onSaveReadiness(
                                    energySlider.toInt(),
                                    focusSlider.toInt(),
                                    sleepSlider.toInt(),
                                    hydrationSlider.toInt(),
                                    muscleSlider.toInt()
                                )
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = skin.primaryColor),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("save_readiness_button"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("CALCULAR ÍNDICE DE PRONTIDÃO", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun RitualCard(
    title: String,
    description: String,
    isDone: Boolean,
    skin: AppSkinId,
    onToggle: () -> Unit,
    testTag: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggle() }
            .testTag(testTag),
        colors = CardDefaults.cardColors(
            containerColor = if (isDone) Color(0xFFECFDF5) else skin.surfaceColor
        ),
        shape = RoundedCornerShape(12.dp),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (isDone) skin.primaryColor else skin.borderColor
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    color = if (isDone) skin.primaryColor else skin.textPrimary,
                    fontSize = 15.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    fontSize = 12.sp,
                    color = skin.textSecondary
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(if (isDone) skin.primaryColor else Color(0xFFF1F5F9)),
                contentAlignment = Alignment.Center
            ) {
                if (isDone) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Done",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun MetricSliderItem(
    label: String,
    value: Float,
    skin: AppSkinId,
    onValueChange: (Float) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, fontSize = 13.sp, color = skin.textPrimary, fontWeight = FontWeight.SemiBold)
            Text(text = "${value.toInt()}/5", fontSize = 13.sp, color = skin.primaryColor, fontWeight = FontWeight.Bold)
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = 1f..5f,
            steps = 3,
            colors = SliderDefaults.colors(
                thumbColor = skin.primaryColor,
                activeTrackColor = skin.primaryColor,
                inactiveTrackColor = skin.borderColor
            )
        )
    }
}
