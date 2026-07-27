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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.UserProfileEntity
import com.example.ui.components.AthleteAvatarView
import com.example.ui.theme.AppSkinId

@Composable
fun AvatarCustomizerScreen(
    userProfile: UserProfileEntity,
    skin: AppSkinId,
    onSaveAvatar: (
        gender: String,
        skinTone: String,
        hairStyle: String,
        hairColor: String,
        outfit: String,
        accessory: String,
        newXp: Int,
        newUnlockedItems: String
    ) -> Unit,
    onBack: () -> Unit
) {
    var selectedGender by remember { mutableStateOf(userProfile.avatarGender) }
    var selectedSkinTone by remember { mutableStateOf(userProfile.avatarSkinTone) }
    var selectedHairStyle by remember { mutableStateOf(userProfile.avatarHairStyle) }
    var selectedHairColor by remember { mutableStateOf(userProfile.avatarHairColor) }
    var selectedOutfit by remember { mutableStateOf(userProfile.equippedOutfit) }
    var selectedAccessory by remember { mutableStateOf(userProfile.equippedAccessory) }
    var currentXp by remember { mutableIntStateOf(userProfile.xp) }
    var unlockedItemsList by remember { mutableStateOf(userProfile.unlockedItems.split(",").toSet()) }

    var activeSubTab by remember { mutableIntStateOf(0) } // 0: Corpo & Cabelo, 1: Traje de Pista, 2: Acessórios & Loja

    val skinTones = listOf(
        Pair("Claro", "#FFDFC4"),
        Pair("Dourado", "#F0C8A0"),
        Pair("Moreno", "#D19C74"),
        Pair("Bronze", "#A56A44"),
        Pair("Escuro", "#704225"),
        Pair("Ébano", "#3B2219")
    )

    val hairStyles = listOf(
        Pair("Topete Aero", "TOPETE_AERO"),
        Pair("Curto Atleta", "CURTO_ATLETA"),
        Pair("Rabo Cavalo", "RABO_CAVALO"),
        Pair("Afro Power", "AFRO_POWER"),
        Pair("Coque Pista", "COQUE_PISTA"),
        Pair("Careca Aero", "CARECA_AERO")
    )

    val hairColors = listOf(
        Pair("Preto Tático", "#2C1B18"),
        Pair("Loiro Ouro", "#E2B553"),
        Pair("Castanho", "#A52A2A"),
        Pair("Grisalho", "#808080"),
        Pair("Cyan Neon", "#38BDF8"),
        Pair("Roxo Tático", "#A855F7")
    )

    val outfits = listOf(
        Triple("Regata Padrão", "REGATA_PADRAO", 0),
        Triple("Regata Pro Neon", "REGATA_NEON_PRO", 100),
        Triple("Corta-Vento Tático", "CORTA_VENTO_TACTICAL", 150),
        Triple("Macacão Triatlo Elite", "MACAQUAO_TRIATHLON", 200)
    )

    val accessories = listOf(
        Triple("Nenhum", "NENHUM", 0),
        Triple("Viseira Aero Speed", "VISEIRA_AERO", 100),
        Triple("Óculos Ciclismo Speed", "OCULOS_CICLISMO_SPEED", 150),
        Triple("Headband Neon Atleta", "HEADBAND_NEON", 80),
        Triple("Fone Bone Conduction", "FONE_KINETIC", 200)
    )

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
                    modifier = Modifier.testTag("avatar_customizer_back")
                ) {
                    Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Voltar", tint = skin.textPrimary)
                }
                Text(
                    text = "ESTÚDIO DE AVATAR & LOJA",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Black,
                    color = skin.textPrimary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
        }

        // AVATAR PREVIEW CARD & XP BAR
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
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
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFECFDF5))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "👤 PERFIL VISUAL",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = skin.primaryColor
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFFECFDF5))
                                .border(1.dp, Color(0xFFA7F3D0), RoundedCornerShape(12.dp))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "⚡ $currentXp XP Disponível",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Black,
                                color = skin.primaryColor
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    AthleteAvatarView(
                        gender = selectedGender,
                        skinToneHex = selectedSkinTone,
                        hairStyle = selectedHairStyle,
                        hairColorHex = selectedHairColor,
                        outfit = selectedOutfit,
                        accessory = selectedAccessory,
                        frame = userProfile.equippedAvatarFrame,
                        skin = skin,
                        sizeDp = 130.dp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = userProfile.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = skin.textPrimary
                    )

                    Text(
                        text = "Título Equipado: ${userProfile.equippedTitle}",
                        fontSize = 12.sp,
                        color = skin.primaryColor
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            onSaveAvatar(
                                selectedGender,
                                selectedSkinTone,
                                selectedHairStyle,
                                selectedHairColor,
                                selectedOutfit,
                                selectedAccessory,
                                currentXp,
                                unlockedItemsList.joinToString(",")
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = skin.primaryColor),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("save_avatar_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Check, contentDescription = "Salvar", tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "SALVAR E EQUIPAR AVATAR", color = Color.White, fontWeight = FontWeight.Black)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // TABS FOR CUSTOMIZATION CATEGORIES
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                val tabs = listOf("🧬 Biotipo & Cabelo", "🎽 Traje de Corrida", "🕶️ Acessórios & Loja")
                tabs.forEachIndexed { index, title ->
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
                            .testTag("avatar_tab_$index"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = title,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else skin.textPrimary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // TAB CONTENT
        item {
            when (activeSubTab) {
                0 -> {
                    // BIOTIPO, PELE & CABELO
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, skin.borderColor)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            // GÊNERO
                            Text(text = " GÊNERO DO ATLETA", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = skin.primaryColor)
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf("MASCULINO", "FEMININO", "ANDRÓGENO").forEach { gen ->
                                    val isSel = selectedGender == gen
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(if (isSel) skin.primaryColor else Color(0xFFF1F5F9))
                                            .border(1.dp, if (isSel) skin.primaryColor else skin.borderColor, RoundedCornerShape(8.dp))
                                            .clickable { selectedGender = gen }
                                            .padding(vertical = 8.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = gen,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSel) Color.White else skin.textPrimary
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            // TOM DE PELE
                            Text(text = "🎨 TOM DE PELE", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = skin.primaryColor)
                            Spacer(modifier = Modifier.height(8.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                items(skinTones) { (label, hex) ->
                                    val parsed = try { Color(android.graphics.Color.parseColor(hex)) } catch (e: Exception) { Color.Gray }
                                    val isSel = selectedSkinTone == hex
                                    Box(
                                        modifier = Modifier
                                            .size(44.dp)
                                            .clip(CircleShape)
                                            .background(parsed)
                                            .border(
                                                width = if (isSel) 3.dp else 1.dp,
                                                color = if (isSel) skin.primaryColor else skin.borderColor,
                                                shape = CircleShape
                                            )
                                            .clickable { selectedSkinTone = hex },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (isSel) {
                                            Icon(imageVector = Icons.Default.Check, contentDescription = "Sel", tint = Color.White, modifier = Modifier.size(20.dp))
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            // ESTILO DE CABELO
                            Text(text = "✂️ ESTILO DE CABELO", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = skin.primaryColor)
                            Spacer(modifier = Modifier.height(8.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(hairStyles) { (label, code) ->
                                    val isSel = selectedHairStyle == code
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(if (isSel) skin.primaryColor else Color(0xFFF1F5F9))
                                            .border(1.dp, if (isSel) skin.primaryColor else skin.borderColor, RoundedCornerShape(10.dp))
                                            .clickable { selectedHairStyle = code }
                                            .padding(horizontal = 12.dp, vertical = 8.dp)
                                    ) {
                                        Text(text = label, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = if (isSel) Color.White else skin.textPrimary)
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            // COR DE CABELO
                            Text(text = "💈 COR DE CABELO", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = skin.primaryColor)
                            Spacer(modifier = Modifier.height(8.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                items(hairColors) { (label, hex) ->
                                    val parsed = try { Color(android.graphics.Color.parseColor(hex)) } catch (e: Exception) { Color.Gray }
                                    val isSel = selectedHairColor == hex
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                            .background(parsed)
                                            .border(
                                                width = if (isSel) 3.dp else 1.dp,
                                                color = if (isSel) skin.primaryColor else skin.borderColor,
                                                shape = CircleShape
                                            )
                                            .clickable { selectedHairColor = hex },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (isSel) {
                                            Icon(imageVector = Icons.Default.Check, contentDescription = "Sel", tint = Color.White, modifier = Modifier.size(18.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                1 -> {
                    // OUT FITS (TRAJES)
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        outfits.forEach { (title, code, costXp) ->
                            val isUnlocked = unlockedItemsList.contains(code) || costXp == 0
                            val isEquipped = selectedOutfit == code

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                                shape = RoundedCornerShape(12.dp),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isEquipped) skin.primaryColor else skin.borderColor
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                            .background(if (isEquipped) Color(0xFFECFDF5) else Color(0xFFF1F5F9)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(text = "🎽", fontSize = 18.sp)
                                    }

                                    Spacer(modifier = Modifier.width(12.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = title, fontWeight = FontWeight.Bold, color = skin.textPrimary, fontSize = 14.sp)
                                        Text(
                                            text = if (isUnlocked) "Disponível no Armário" else "Custa $costXp XP",
                                            fontSize = 11.sp,
                                            color = if (isUnlocked) skin.primaryColor else skin.textSecondary
                                        )
                                    }

                                    if (isUnlocked) {
                                        Button(
                                            onClick = { selectedOutfit = code },
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = if (isEquipped) skin.primaryColor else Color(0xFFF1F5F9)
                                            ),
                                            shape = RoundedCornerShape(10.dp)
                                        ) {
                                            Text(
                                                text = if (isEquipped) "EQUIPADO" else "EQUIPAR",
                                                color = if (isEquipped) Color.White else skin.textPrimary,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    } else {
                                        Button(
                                            onClick = {
                                                if (currentXp >= costXp) {
                                                    currentXp -= costXp
                                                    unlockedItemsList = unlockedItemsList + code
                                                    selectedOutfit = code
                                                }
                                            },
                                            enabled = currentXp >= costXp,
                                            colors = ButtonDefaults.buttonColors(containerColor = skin.primaryColor),
                                            shape = RoundedCornerShape(10.dp)
                                        ) {
                                            Icon(imageVector = Icons.Default.Lock, contentDescription = "Buy", tint = Color.White, modifier = Modifier.size(14.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(text = "COMPRAR ($costXp XP)", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                else -> {
                    // ACCESSORIES (LOJA)
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        accessories.forEach { (title, code, costXp) ->
                            val isUnlocked = unlockedItemsList.contains(code) || costXp == 0
                            val isEquipped = selectedAccessory == code

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = skin.surfaceColor),
                                shape = RoundedCornerShape(12.dp),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isEquipped) skin.primaryColor else skin.borderColor
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                            .background(if (isEquipped) Color(0xFFECFDF5) else Color(0xFFF1F5F9)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(text = "🕶️", fontSize = 18.sp)
                                    }

                                    Spacer(modifier = Modifier.width(12.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = title, fontWeight = FontWeight.Bold, color = skin.textPrimary, fontSize = 14.sp)
                                        Text(
                                            text = if (isUnlocked) "Desbloqueado" else "Recompensa $costXp XP",
                                            fontSize = 11.sp,
                                            color = if (isUnlocked) skin.primaryColor else skin.textSecondary
                                        )
                                    }

                                    if (isUnlocked) {
                                        Button(
                                            onClick = { selectedAccessory = code },
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = if (isEquipped) skin.primaryColor else Color(0xFFF1F5F9)
                                            ),
                                            shape = RoundedCornerShape(10.dp)
                                        ) {
                                            Text(
                                                text = if (isEquipped) "EQUIPADO" else "EQUIPAR",
                                                color = if (isEquipped) Color.White else skin.textPrimary,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    } else {
                                        Button(
                                            onClick = {
                                                if (currentXp >= costXp) {
                                                    currentXp -= costXp
                                                    unlockedItemsList = unlockedItemsList + code
                                                    selectedAccessory = code
                                                }
                                            },
                                            enabled = currentXp >= costXp,
                                            colors = ButtonDefaults.buttonColors(containerColor = skin.primaryColor),
                                            shape = RoundedCornerShape(10.dp)
                                        ) {
                                            Icon(imageVector = Icons.Default.Lock, contentDescription = "Buy", tint = Color.White, modifier = Modifier.size(14.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(text = "DESBLOQUEAR ($costXp XP)", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))
        }
    }
}
