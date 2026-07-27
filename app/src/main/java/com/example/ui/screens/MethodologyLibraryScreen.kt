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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.MenuBook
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.MentalTrunfo
import com.example.data.OfficialTrunfos
import com.example.ui.theme.AppSkinId

@Composable
fun MethodologyLibraryScreen(
    skin: AppSkinId,
    onTrunfoClick: (MentalTrunfo) -> Unit
) {
    val tacticalGuides = listOf(
        Triple("🏃‍♂️ 800m & 1500m (Meio-Fundo Rápidos)", "Foco em Tolerância à Acidose (Trunfo #5) e Diálogo Interno (Trunfo #4). Mantenha a cadência de braços nos últimos 200m.", "Guias de Pista"),
        Triple("⚡ 5000m & 10k (Fundo & Limiar)", "Sessão de Limiar Lactato. Use a Ancoragem de Ritmo (Trunfo #2) e Mente de Pelotão (Trunfo #6) nos km intermediários.", "Guias de Prova"),
        Triple("🏅 21k & 42k (Meia & Maratona)", "Economia de Glicogênio e Presença em Blocos Curtos (Trunfo #9). Blindagem de Expectativa (Trunfo #8) para não quebrar no km 30.", "Guias Longão")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        // TOP HEADER
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = "Library",
                            tint = skin.primaryColor,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "BIBLIOTECA DA METODOLOGIA",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Black,
                                color = skin.textPrimary
                            )
                            Text(
                                text = "Manual oficial dos 10 Trunfos Mentais & Guias Táticos",
                                style = MaterialTheme.typography.bodySmall,
                                color = skin.textSecondary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { /* simulated PDF download */ },
                        colors = ButtonDefaults.buttonColors(containerColor = skin.primaryColor),
                        modifier = Modifier.fillMaxWidth().testTag("download_pdf_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Download, contentDescription = "PDF", tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("BAIXAR MANUAL COMPLETO EM PDF", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // GUIAS TÁTICOS POR DISTÂNCIA
        item {
            Text(
                text = "🎯 GUIAS TÁTICOS POR PROVA (800M A 42K)",
                fontWeight = FontWeight.Black,
                fontSize = 15.sp,
                color = skin.textPrimary
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        items(tacticalGuides) { (title, desc, cat) ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),
                colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color(0xFFECFDF5))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(text = cat, fontSize = 10.sp, color = skin.primaryColor, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(text = title, fontWeight = FontWeight.Bold, color = skin.textPrimary, fontSize = 15.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = desc, fontSize = 12.sp, color = skin.textSecondary)
                }
            }
        }

        // MANUAL DOS 10 TRUNFOS MENTAIS
        item {
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "📖 MANUAL COMPLETO DOS 10 TRUNFOS MENTAIS",
                fontWeight = FontWeight.Black,
                fontSize = 15.sp,
                color = skin.textPrimary
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        items(OfficialTrunfos.list) { trunfo ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
                    .clickable { onTrunfoClick(trunfo) }
                    .testTag("library_trunfo_${trunfo.id}"),
                colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFECFDF5)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "#${trunfo.id}", fontWeight = FontWeight.Black, color = skin.primaryColor, fontSize = 14.sp)
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = trunfo.title, fontWeight = FontWeight.Bold, color = skin.textPrimary, fontSize = 14.sp)
                        Text(text = "Meta: ${trunfo.target}", fontSize = 11.sp, color = skin.primaryColor)
                    }

                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = "Details",
                        tint = skin.textSecondary
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
