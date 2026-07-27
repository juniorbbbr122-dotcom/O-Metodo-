package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.DailyReadinessEntity
import com.example.data.MentalTrunfo
import com.example.data.UserProfileEntity
import com.example.data.WeeklyChallenge
import com.example.ui.components.WeeklyChallengesSection
import com.example.ui.theme.AppSkinId

@Composable
fun DashboardScreen(
    profile: UserProfileEntity,
    readiness: DailyReadinessEntity?,
    selectedSession: String,
    recommendedTrunfos: List<MentalTrunfo>,
    weeklyChallenges: List<WeeklyChallenge>,
    skin: AppSkinId,
    targetPace: String,
    lapSplit: String,
    onSelectSession: (String) -> Unit,
    onTrunfoClick: (MentalTrunfo) -> Unit,
    onClaimChallengeReward: (WeeklyChallenge) -> Unit,
    onGoToRituals: () -> Unit
) {
    val sessionOptions = listOf(
        "Tiro / Pista (800m / 1500m / Tempo Run)",
        "Rodagem Leve / Tático",
        "Longão / Teste de Prova (21k / 42k)",
        "Pré-Prova / Ansiedade"
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        // CLEAN MINIMALIST HEADER BANNER CARD
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
                    .clip(RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
            ) {
                Box {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_running_1785165129172),
                        contentDescription = "Mindset da Corrida",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop,
                        alpha = 0.25f
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        skin.surfaceColor.copy(alpha = 0.95f),
                                        skin.surfaceColor.copy(alpha = 0.7f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(18.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color(0xFFECFDF5))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = skin.termZone.uppercase(),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = skin.primaryColor
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "PREPARAÇÃO NEUROCOGNITIVA",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            color = skin.textPrimary
                        )

                        Text(
                            text = "Ancoragem tática para controle de ritmo e acidose",
                            fontSize = 12.sp,
                            color = skin.textSecondary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // SESSION SELECTOR (Qual é a sua sessão de treino hoje?)
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = skin.surfaceColor,
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.DirectionsRun,
                            contentDescription = "Session",
                            tint = skin.primaryColor,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Qual é a sua sessão de treino hoje?",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = skin.textPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(sessionOptions) { option ->
                            val isSelected = option == selectedSession
                            val label = option.split("(").first().trim()

                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        if (isSelected) skin.primaryColor else Color(0xFFF1F5F9)
                                    )
                                    .border(
                                        1.dp,
                                        if (isSelected) skin.primaryColor else skin.borderColor,
                                        RoundedCornerShape(10.dp)
                                    )
                                    .clickable { onSelectSession(option) }
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                                    .testTag("session_option_${label.replace(" ", "_")}")
                            ) {
                                Text(
                                    text = label,
                                    fontSize = 12.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSelected) Color.White else skin.textPrimary
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // ANCORAGEM MENTAL DE RITMO NO AQUECIMENTO
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Speed,
                                contentDescription = "Target Pace",
                                tint = skin.primaryColor,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "ANCORAGEM DE RITMO-ALVO",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = skin.primaryColor
                            )
                        }
                        Text(
                            text = "Meta: ${profile.targetDistance} em ${profile.targetTime}",
                            fontSize = 11.sp,
                            color = skin.textSecondary
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Ritmo-Alvo (Pace)", fontSize = 11.sp, color = skin.textSecondary)
                            Text(targetPace, fontSize = 22.sp, fontWeight = FontWeight.Black, color = skin.textPrimary)
                        }
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(36.dp)
                                .background(skin.borderColor)
                        )
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Parcial por Volta", fontSize = 11.sp, color = skin.textSecondary)
                            Text(lapSplit, fontSize = 22.sp, fontWeight = FontWeight.Black, color = skin.primaryColor)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // RECOMMENDED TRUNFOS HEADER
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Psychology,
                        contentDescription = "Trunfos",
                        tint = skin.primaryColor,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "TRUNFOS MENTAIS RECOMENDADOS",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Black,
                        color = skin.textPrimary
                    )
                }
                Text(
                    text = "${recommendedTrunfos.size} Sugeridos",
                    fontSize = 11.sp,
                    color = skin.primaryColor,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
        }

        // RECOMMENDED TRUNFOS CARDS LIST
        items(recommendedTrunfos) { trunfo ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
                    .clickable { onTrunfoClick(trunfo) }
                    .testTag("trunfo_card_${trunfo.id}"),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFECFDF5)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "#${trunfo.id}",
                            fontWeight = FontWeight.Black,
                            color = skin.primaryColor,
                            fontSize = 15.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = trunfo.title,
                            fontWeight = FontWeight.Bold,
                            color = skin.textPrimary,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = trunfo.description,
                            fontSize = 12.sp,
                            color = skin.textSecondary,
                            maxLines = 2
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color(0xFFECFDF5))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "🎯 ${trunfo.target}",
                                fontSize = 10.sp,
                                color = skin.primaryColor,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = "Open",
                        tint = skin.textSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }

        // WEEKLY CHALLENGES CARD
        item {
            Spacer(modifier = Modifier.height(6.dp))

            WeeklyChallengesSection(
                challenges = weeklyChallenges,
                skin = skin,
                onClaimReward = onClaimChallengeReward
            )

            Spacer(modifier = Modifier.height(16.dp))
        }

        // RADAR DE PRONTIDÃO QUICK CARD
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onGoToRituals() },
                colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFECFDF5)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Bolt,
                                contentDescription = "Readiness",
                                tint = skin.primaryColor
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Radar de Prontidão Tática",
                                fontWeight = FontWeight.Bold,
                                color = skin.textPrimary,
                                fontSize = 14.sp
                            )
                            Text(
                                text = if (readiness != null) "Prontidão de Hoje: ${readiness.readinessScore}%" else "Toque para calcular seu índice diário",
                                fontSize = 12.sp,
                                color = skin.primaryColor,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Button(
                        onClick = onGoToRituals,
                        colors = ButtonDefaults.buttonColors(containerColor = skin.primaryColor),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("Métricas", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
