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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.UserProfileEntity
import com.example.ui.components.AthleteAvatarView
import com.example.ui.theme.AppSkinId

@Composable
fun ProfileAndGamificationScreen(
    profile: UserProfileEntity,
    activeSkin: AppSkinId,
    onOpenAvatarStudio: () -> Unit,
    onSelectSkin: (AppSkinId) -> Unit,
    onBuyFreeze: () -> Unit,
    onEquipTitle: (String) -> Unit,
    onUpdateGoals: (distance: String, currentRP: String, targetTime: String) -> Unit,
    onShowPactModal: () -> Unit
) {
    var editDistance by remember { mutableStateOf(profile.targetDistance) }
    var editRP by remember { mutableStateOf(profile.currentRP) }
    var editTargetTime by remember { mutableStateOf(profile.targetTime) }

    val titlesList = listOf(
        "Egoísta da Pista",
        "O Mestre do 1500m",
        "Mente Inquebrável",
        "Maratonista de Elite",
        "Especialista em Lactato"
    )

    val simulatedLeaderboard = listOf(
        Triple(1, "1. Carlos 'Vento de Tartan'", "5,420 XP (Diamante da Pista)"),
        Triple(2, "2. ${profile.name} (Você)", "${profile.xp} XP (Liga Ouro)"),
        Triple(3, "3. Rodrigo 'O Maratonista'", "1,890 XP (Liga Ouro)"),
        Triple(4, "4. Ana 'Cadência 180'", "1,250 XP (Liga Bronze)")
    )

    val badgesList = profile.unlockedBadges.split(",").filter { it.isNotBlank() }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        // SECTION 0: AVATAR CARD & STUDIO BUTTON
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = activeSkin.surfaceColor),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, activeSkin.borderColor)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "⚡ AVATAR DO ATLETA",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Black,
                            color = activeSkin.primaryColor
                        )

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFECFDF5))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "${profile.xp} XP",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = activeSkin.primaryColor
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    AthleteAvatarView(
                        gender = profile.avatarGender,
                        skinToneHex = profile.avatarSkinTone,
                        hairStyle = profile.avatarHairStyle,
                        hairColorHex = profile.avatarHairColor,
                        outfit = profile.equippedOutfit,
                        accessory = profile.equippedAccessory,
                        frame = profile.equippedAvatarFrame,
                        skin = activeSkin,
                        sizeDp = 110.dp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = profile.name,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        color = activeSkin.textPrimary
                    )

                    Text(
                        text = "🏷️ ${profile.equippedTitle}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = activeSkin.primaryColor
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Button(
                        onClick = onOpenAvatarStudio,
                        colors = ButtonDefaults.buttonColors(containerColor = activeSkin.primaryColor),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("open_avatar_studio_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Store, contentDescription = "Studio", tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("ESTÚDIO DE AVATAR & LOJA", color = Color.White, fontWeight = FontWeight.Black)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // SECTION: MEDALHAS E TROFÉUS DESBLOQUEADOS
        if (badgesList.isNotEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = activeSkin.surfaceColor),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, activeSkin.borderColor)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.MilitaryTech,
                                contentDescription = "Badges",
                                tint = activeSkin.primaryColor
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "🏅 MEDALHAS & TROFÉUS DESBLOQUEADOS",
                                fontWeight = FontWeight.Black,
                                fontSize = 14.sp,
                                color = activeSkin.textPrimary
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            badgesList.forEach { badge ->
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(Color(0xFFECFDF5))
                                        .border(1.dp, Color(0xFFA7F3D0), RoundedCornerShape(10.dp))
                                        .padding(10.dp)
                                ) {
                                    Text(
                                        text = badge,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = activeSkin.primaryColor
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        // SECTION 1: SISTEMA DE SKINS / TEMAS
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = activeSkin.surfaceColor),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, activeSkin.borderColor)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Palette,
                            contentDescription = "Themes",
                            tint = activeSkin.primaryColor
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "SELEÇÃO DE TEMA (SISTEMA DE SKINS)",
                            fontWeight = FontWeight.Black,
                            fontSize = 15.sp,
                            color = activeSkin.textPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    AppSkinId.values().forEach { skinOption ->
                        val isEquipped = skinOption == activeSkin

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .border(
                                    1.dp,
                                    if (isEquipped) skinOption.primaryColor else activeSkin.borderColor,
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable { onSelectSkin(skinOption) }
                                .testTag("select_skin_${skinOption.name}"),
                            color = if (isEquipped) Color(0xFFECFDF5) else Color(0xFFF8FAFC)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(text = skinOption.iconEmoji, fontSize = 24.sp)
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = skinOption.title,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp,
                                            color = activeSkin.textPrimary
                                        )
                                        Text(
                                            text = skinOption.description,
                                            fontSize = 11.sp,
                                            color = activeSkin.textSecondary,
                                            maxLines = 2
                                        )
                                    }
                                }

                                if (isEquipped) {
                                    Box(
                                        modifier = Modifier
                                            .size(24.dp)
                                            .clip(CircleShape)
                                            .background(skinOption.primaryColor),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Active",
                                            tint = Color.White,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // SECTION 2: METAS DE PERFORMANCE, RPs E OBJETIVOS
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = activeSkin.surfaceColor),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, activeSkin.borderColor)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.EmojiEvents,
                            contentDescription = "Goals",
                            tint = activeSkin.secondaryColor
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "METAS & OBJETIVOS DE PROVA",
                            fontWeight = FontWeight.Black,
                            fontSize = 15.sp,
                            color = activeSkin.textPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val distances = listOf("800m", "1500m", "5000m", "10k", "21k", "42k")
                        distances.forEach { dist ->
                            val isSel = dist == editDistance
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (isSel) activeSkin.secondaryColor else Color(0xFFF1F5F9))
                                    .clickable { editDistance = dist }
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                                    .testTag("target_distance_$dist")
                            ) {
                                Text(
                                    text = dist,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSel) Color.White else activeSkin.textPrimary
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = editRP,
                            onValueChange = { editRP = it },
                            label = { Text("RP Atual") },
                            modifier = Modifier.weight(1f).testTag("input_current_rp"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = activeSkin.secondaryColor,
                                unfocusedBorderColor = activeSkin.borderColor,
                                focusedLabelColor = activeSkin.secondaryColor,
                                unfocusedLabelColor = activeSkin.textSecondary,
                                focusedTextColor = activeSkin.textPrimary,
                                unfocusedTextColor = activeSkin.textPrimary
                            ),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = editTargetTime,
                            onValueChange = { editTargetTime = it },
                            label = { Text("Meta / Tempo Alvo") },
                            modifier = Modifier.weight(1f).testTag("input_target_time"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = activeSkin.secondaryColor,
                                unfocusedBorderColor = activeSkin.borderColor,
                                focusedLabelColor = activeSkin.secondaryColor,
                                unfocusedLabelColor = activeSkin.textSecondary,
                                focusedTextColor = activeSkin.textPrimary,
                                unfocusedTextColor = activeSkin.textPrimary
                            ),
                            singleLine = true
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { onUpdateGoals(editDistance, editRP, editTargetTime) },
                        colors = ButtonDefaults.buttonColors(containerColor = activeSkin.secondaryColor),
                        modifier = Modifier.fillMaxWidth().testTag("save_goals_button")
                    ) {
                        Text("SALVAR RITMO-ALVO", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // SECTION 3: GAMIFICAÇÃO, TÍTULOS E CONGELAMENTO DE STREAK
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = activeSkin.surfaceColor),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, activeSkin.borderColor)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Shield,
                                contentDescription = "Freeze Protection",
                                tint = Color(0xFF0284C7)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "🛡️ Congelamento de Streak",
                                fontWeight = FontWeight.Bold,
                                color = activeSkin.textPrimary,
                                fontSize = 15.sp
                            )
                        }

                        Text(
                            text = "Possui: ${profile.streakFreezeCount}",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0284C7),
                            fontSize = 13.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Protege sua ofensiva em dias de descanso ou imprevistos de treino.",
                        fontSize = 12.sp,
                        color = activeSkin.textSecondary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedButton(
                        onClick = onBuyFreeze,
                        modifier = Modifier.fillMaxWidth().testTag("buy_freeze_button"),
                        enabled = profile.xp >= 100
                    ) {
                        Text("Comprar Proteção (100 XP)", color = if (profile.xp >= 100) activeSkin.primaryColor else Color.Gray)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "🏷️ TÍTULOS EQUIPÁVEIS DO PERFIL",
                        fontWeight = FontWeight.Bold,
                        color = activeSkin.textPrimary,
                        fontSize = 13.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    titlesList.forEach { titleItem ->
                        val isEquipped = titleItem == profile.equippedTitle
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (isEquipped) Color(0xFFECFDF5) else Color(0xFFF8FAFC))
                                .border(1.dp, if (isEquipped) activeSkin.primaryColor else activeSkin.borderColor, RoundedCornerShape(10.dp))
                                .clickable { onEquipTitle(titleItem) }
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "🏷️ $titleItem", color = activeSkin.textPrimary, fontSize = 13.sp)
                            if (isEquipped) {
                                Text(text = "EQUIPADO", fontWeight = FontWeight.Bold, color = activeSkin.primaryColor, fontSize = 11.sp)
                            } else {
                                Text(text = "Equipar", color = activeSkin.textSecondary, fontSize = 11.sp)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // SECTION 4: LIGA / RANKING SEMANAL SIMULADO
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = activeSkin.surfaceColor),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, activeSkin.borderColor)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.WorkspacePremium,
                            contentDescription = "Leaderboard",
                            tint = activeSkin.primaryColor
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "🏆 LIGA DA PISTA (RANKING SEMANAL)",
                            fontWeight = FontWeight.Black,
                            fontSize = 15.sp,
                            color = activeSkin.textPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    simulatedLeaderboard.forEach { (rank, name, xpLabel) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (rank == 2) Color(0xFFECFDF5) else Color(0xFFF8FAFC))
                                .border(1.dp, if (rank == 2) activeSkin.primaryColor else activeSkin.borderColor, RoundedCornerShape(10.dp))
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = name, fontWeight = FontWeight.Bold, color = activeSkin.textPrimary, fontSize = 13.sp)
                            Text(text = xpLabel, fontSize = 12.sp, color = activeSkin.primaryColor, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // SECTION 5: PACTO DO ATLETA BUTTON
        item {
            OutlinedButton(
                onClick = onShowPactModal,
                modifier = Modifier.fillMaxWidth().testTag("open_pact_button"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("📜 Ler Código da Pista (Pacto do Atleta)", color = activeSkin.textPrimary)
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
