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
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Sports
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.data.MentalTrunfo
import com.example.ui.components.AudioActivationPlayer
import com.example.ui.theme.AppSkinId

@Composable
fun TrunfoDetailScreen(
    trunfo: MentalTrunfo,
    skin: AppSkinId,
    targetPace: String,
    onBack: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        // TOP BACK BAR
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("trunfo_detail_back_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Voltar",
                        tint = skin.textPrimary
                    )
                }
                Text(
                    text = "Método Mental #${trunfo.id}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = skin.textPrimary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
        }

        // HEADER TRUNFO CARD
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFECFDF5))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "🎯 ${trunfo.target}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = skin.primaryColor
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = trunfo.title,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black,
                        color = skin.textPrimary
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = trunfo.description,
                        fontSize = 14.sp,
                        color = skin.textSecondary
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFECFDF5))
                            .border(1.dp, Color(0xFFA7F3D0), RoundedCornerShape(10.dp))
                            .padding(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Speed,
                            contentDescription = "Pace Anchor",
                            tint = skin.primaryColor,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Ritmo de Ancoragem no Aquecimento: $targetPace",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = skin.primaryColor
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // 60s AUDIO PLAYER SIMULATION
        item {
            AudioActivationPlayer(
                trunfoTitle = trunfo.title,
                skin = skin
            )

            Spacer(modifier = Modifier.height(20.dp))
        }

        // SECTION HEADER
        item {
            Text(
                text = "📚 ESTRUTURA NEUROCOGNITIVA TÁTICA",
                fontWeight = FontWeight.Black,
                fontSize = 15.sp,
                color = skin.textPrimary
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        // 4 MANDATORY STRUCTURAL BLOCKS
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                // BLOCK 1: 🧬 A CIÊNCIA DO GATILHO (Fisiologia & Neurologia)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Biotech,
                                contentDescription = "Ciência",
                                tint = skin.primaryColor,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "🧬 A CIÊNCIA DO GATILHO (Fisiologia & Neurologia)",
                                fontWeight = FontWeight.Black,
                                fontSize = 13.sp,
                                color = skin.primaryColor
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = trunfo.scienceFoundation,
                            fontSize = 13.sp,
                            color = skin.textPrimary,
                            lineHeight = 19.sp
                        )
                    }
                }

                // BLOCK 2: ⚡ MODO DE EXECUÇÃO NA PISTA / PROVA
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.FlashOn,
                                contentDescription = "Execução",
                                tint = skin.secondaryColor,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "⚡ MODO DE EXECUÇÃO NA PISTA / PROVA",
                                fontWeight = FontWeight.Black,
                                fontSize = 13.sp,
                                color = skin.secondaryColor
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = trunfo.executionMode,
                            fontSize = 13.sp,
                            color = skin.textPrimary,
                            lineHeight = 19.sp
                        )
                    }
                }

                // BLOCK 3: 🎙️ A VOZ DE COMANDO (Mantra Tático)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFECFDF5)),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFA7F3D0))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Mic,
                                contentDescription = "Mantra",
                                tint = skin.primaryColor,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "🎙️ A VOZ DE COMANDO (Mantra Tático)",
                                fontWeight = FontWeight.Black,
                                fontSize = 13.sp,
                                color = skin.primaryColor
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color.White)
                                .border(1.dp, Color(0xFFA7F3D0), RoundedCornerShape(10.dp))
                                .padding(12.dp)
                        ) {
                            Text(
                                text = "\"${trunfo.tacticalMantra}\"",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = skin.textPrimary,
                                lineHeight = 20.sp
                            )
                        }
                    }
                }

                // BLOCK 4: ⚠️ O ERRO FATAL (O que NÃO fazer)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF2F2)),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFECACA))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.ErrorOutline,
                                contentDescription = "Erro Fatal",
                                tint = Color(0xFFDC2626),
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "⚠️ O ERRO FATAL (O que NÃO fazer)",
                                fontWeight = FontWeight.Black,
                                fontSize = 13.sp,
                                color = Color(0xFFDC2626)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = trunfo.fatalError,
                            fontSize = 13.sp,
                            color = Color(0xFF991B1B),
                            lineHeight = 19.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))
        }
    }
}
