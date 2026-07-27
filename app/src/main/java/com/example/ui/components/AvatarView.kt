package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AppSkinId

@Composable
fun AthleteAvatarView(
    gender: String,
    skinToneHex: String,
    hairStyle: String,
    hairColorHex: String,
    outfit: String,
    accessory: String,
    frame: String = "FRAME_GOLD",
    skin: AppSkinId,
    sizeDp: Dp = 100.dp
) {
    val parsedSkinColor = try {
        Color(android.graphics.Color.parseColor(skinToneHex))
    } catch (e: Exception) {
        Color(0xFFF0C8A0)
    }

    val parsedHairColor = try {
        Color(android.graphics.Color.parseColor(hairColorHex))
    } catch (e: Exception) {
        Color(0xFF2C1B18)
    }

    val frameBorderColor = when (frame) {
        "FRAME_GOLD" -> Color(0xFFFFD700)
        "FRAME_PLATINUM" -> Color(0xFFE2E8F0)
        "FRAME_NEON" -> skin.primaryColor
        else -> skin.primaryColor
    }

    val outfitColor = when (outfit) {
        "REGATA_NEON_PRO" -> Color(0xFF22C55E)
        "CORTA_VENTO_TACTICAL" -> Color(0xFF3B82F6)
        "MACAQUAO_TRIATHLON" -> Color(0xFFA855F7)
        else -> Color(0xFFEF4444) // REGATA_PADRAO
    }

    Box(
        modifier = Modifier
            .size(sizeDp)
            .clip(CircleShape)
            .background(Color(0xFF0F172A))
            .border(2.5.dp, frameBorderColor, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // 1. BACKGROUND GLOW
            drawCircle(
                color = skin.primaryColor.copy(alpha = 0.2f),
                radius = w * 0.45f,
                center = Offset(w / 2, h / 2)
            )

            // 2. TORSO / OUTFIT (REGATA / CORTA-VENTO / MACACÃO)
            val torsoTop = h * 0.62f
            drawPath(
                path = Path().apply {
                    moveTo(w * 0.15f, h)
                    lineTo(w * 0.3f, torsoTop)
                    lineTo(w * 0.7f, torsoTop)
                    lineTo(w * 0.85f, h)
                    close()
                },
                color = outfitColor
            )

            // Neck
            drawRect(
                color = parsedSkinColor,
                topLeft = Offset(w * 0.42f, h * 0.52f),
                size = Size(w * 0.16f, h * 0.12f)
            )

            // Outfit V-Neck or Zipper Accent
            if (outfit == "CORTA_VENTO_TACTICAL") {
                drawLine(
                    color = Color.White,
                    start = Offset(w * 0.5f, torsoTop),
                    end = Offset(w * 0.5f, h),
                    strokeWidth = w * 0.03f
                )
            } else if (outfit == "REGATA_NEON_PRO") {
                drawCircle(
                    color = Color.Yellow,
                    radius = w * 0.05f,
                    center = Offset(w * 0.5f, torsoTop + w * 0.08f)
                )
            }

            // 3. HEAD / FACE
            val headCenter = Offset(w * 0.5f, h * 0.38f)
            val headRadius = w * 0.22f
            drawCircle(
                color = parsedSkinColor,
                radius = headRadius,
                center = headCenter
            )

            // EARS
            drawCircle(color = parsedSkinColor, radius = w * 0.045f, center = Offset(w * 0.5f - headRadius, headCenter.y))
            drawCircle(color = parsedSkinColor, radius = w * 0.045f, center = Offset(w * 0.5f + headRadius, headCenter.y))

            // 4. EYES & EXPRESSION
            val eyeY = headCenter.y - w * 0.02f
            drawCircle(color = Color.Black, radius = w * 0.025f, center = Offset(w * 0.43f, eyeY))
            drawCircle(color = Color.Black, radius = w * 0.025f, center = Offset(w * 0.57f, eyeY))
            // Focused eyebrow
            drawLine(
                color = parsedHairColor,
                start = Offset(w * 0.38f, eyeY - w * 0.04f),
                end = Offset(w * 0.46f, eyeY - w * 0.03f),
                strokeWidth = w * 0.02f
            )
            drawLine(
                color = parsedHairColor,
                start = Offset(w * 0.62f, eyeY - w * 0.04f),
                end = Offset(w * 0.54f, eyeY - w * 0.03f),
                strokeWidth = w * 0.02f
            )

            // DETERMINED SMILE / MOUTH
            drawLine(
                color = Color(0xFF334155),
                start = Offset(w * 0.45f, headCenter.y + w * 0.1f),
                end = Offset(w * 0.55f, headCenter.y + w * 0.1f),
                strokeWidth = w * 0.025f
            )

            // 5. HAIR STYLE
            when (hairStyle) {
                "TOPETE_AERO" -> {
                    drawPath(
                        path = Path().apply {
                            moveTo(headCenter.x - headRadius, headCenter.y - w * 0.08f)
                            quadraticTo(headCenter.x, headCenter.y - headRadius * 1.5f, headCenter.x + headRadius, headCenter.y - w * 0.08f)
                            lineTo(headCenter.x, headCenter.y - headRadius * 0.5f)
                            close()
                        },
                        color = parsedHairColor
                    )
                }
                "RABO_CAVALO" -> {
                    drawCircle(color = parsedHairColor, radius = headRadius * 1.05f, center = Offset(headCenter.x, headCenter.y - w * 0.06f))
                    // ponytail extension
                    drawCircle(color = parsedHairColor, radius = w * 0.08f, center = Offset(headCenter.x + headRadius * 0.9f, headCenter.y + w * 0.1f))
                }
                "AFRO_POWER" -> {
                    drawCircle(color = parsedHairColor, radius = headRadius * 1.35f, center = Offset(headCenter.x, headCenter.y - w * 0.08f))
                }
                "COQUE_PISTA" -> {
                    drawCircle(color = parsedHairColor, radius = headRadius, center = Offset(headCenter.x, headCenter.y - w * 0.08f))
                    drawCircle(color = parsedHairColor, radius = w * 0.09f, center = Offset(headCenter.x, headCenter.y - headRadius * 1.2f))
                }
                "CURTO_ATLETA" -> {
                    drawArc(
                        color = parsedHairColor,
                        startAngle = 180f,
                        sweepAngle = 180f,
                        useCenter = true,
                        topLeft = Offset(headCenter.x - headRadius * 1.02f, headCenter.y - headRadius * 1.05f),
                        size = Size(headRadius * 2.04f, headRadius * 1.8f)
                    )
                }
                // CARECA_AERO renders no hair
            }

            // 6. ACCESSORIES
            when (accessory) {
                "VISEIRA_AERO" -> {
                    // Visor strap
                    drawRect(
                        color = skin.primaryColor,
                        topLeft = Offset(headCenter.x - headRadius * 1.05f, eyeY - w * 0.08f),
                        size = Size(headRadius * 2.1f, w * 0.06f)
                    )
                    // Visor shade projecting forward
                    drawPath(
                        path = Path().apply {
                            moveTo(headCenter.x - headRadius * 1.1f, eyeY - w * 0.02f)
                            lineTo(headCenter.x + headRadius * 1.1f, eyeY - w * 0.02f)
                            lineTo(headCenter.x + headRadius * 0.8f, eyeY - w * 0.08f)
                            lineTo(headCenter.x - headRadius * 0.8f, eyeY - w * 0.08f)
                            close()
                        },
                        color = skin.accentGlow
                    )
                }
                "OCULOS_CICLISMO_SPEED" -> {
                    // Speed sunglasses
                    drawRect(
                        color = Color(0xFF0F172A),
                        topLeft = Offset(headCenter.x - headRadius * 0.9f, eyeY - w * 0.04f),
                        size = Size(headRadius * 1.8f, w * 0.08f)
                    )
                    // Iridescent lens coat
                    drawRect(
                        color = Color(0xFF06B6D4).copy(alpha = 0.8f),
                        topLeft = Offset(headCenter.x - headRadius * 0.85f, eyeY - w * 0.03f),
                        size = Size(headRadius * 1.7f, w * 0.06f)
                    )
                }
                "HEADBAND_NEON" -> {
                    drawRect(
                        color = Color(0xFFEC4899),
                        topLeft = Offset(headCenter.x - headRadius * 1.02f, eyeY - w * 0.12f),
                        size = Size(headRadius * 2.04f, w * 0.07f)
                    )
                }
                "FONE_KINETIC" -> {
                    // Bone conduction headphones band
                    drawArc(
                        color = Color.White,
                        startAngle = 180f,
                        sweepAngle = 180f,
                        useCenter = false,
                        topLeft = Offset(headCenter.x - headRadius * 1.15f, eyeY - w * 0.15f),
                        size = Size(headRadius * 2.3f, headRadius * 2f),
                        style = Stroke(width = w * 0.03f)
                    )
                    drawCircle(color = Color.Cyan, radius = w * 0.04f, center = Offset(headCenter.x - headRadius, eyeY))
                    drawCircle(color = Color.Cyan, radius = w * 0.04f, center = Offset(headCenter.x + headRadius, eyeY))
                }
            }
        }
    }
}
