package com.example.ui.theme

import androidx.compose.ui.graphics.Color

enum class AppSkinId(
    val title: String,
    val iconEmoji: String,
    val description: String,
    val primaryColor: Color,
    val secondaryColor: Color,
    val backgroundColor: Color,
    val surfaceColor: Color,
    val accentGlow: Color,
    val termSession: String,
    val termZone: String,
    val termStreak: String,
    val textPrimary: Color = Color(0xFF0F172A),
    val textSecondary: Color = Color(0xFF64748B),
    val borderColor: Color = Color(0xFFE2E8F0)
) {
    ATLETISMO(
        title = "Minimalista de Alta Performance",
        iconEmoji = "🏃‍♂️",
        description = "Estética Clean Off-White #F8FAFC, Cards #FFFFFF, Verde Menta #059669 e tipografia Grafite #0F172A.",
        primaryColor = Color(0xFF059669), // Sporty Mint Green
        secondaryColor = Color(0xFF0284C7), // Slate Sky Blue
        backgroundColor = Color(0xFFF8FAFC), // Off-white clean background
        surfaceColor = Color(0xFFFFFFFF), // Pure white cards
        accentGlow = Color(0xFF10B981), // Soft Mint
        termSession = "Sessão Tática",
        termZone = "Estado de Flow",
        termStreak = "Dias Consecutivos",
        textPrimary = Color(0xFF0F172A),
        textSecondary = Color(0xFF64748B),
        borderColor = Color(0xFFE2E8F0)
    ),
    ANIME(
        title = "Blue Slate Minimalista",
        iconEmoji = "⚡",
        description = "Estética minimalista Azul Slate com alto contraste, fundo suave #F8FAFC e accent #2563EB.",
        primaryColor = Color(0xFF2563EB),
        secondaryColor = Color(0xFF0284C7),
        backgroundColor = Color(0xFFF8FAFC),
        surfaceColor = Color(0xFFFFFFFF),
        accentGlow = Color(0xFF3B82F6),
        termSession = "Despertar do Ego",
        termZone = "Modo Zone",
        termStreak = "Chamas do Ego",
        textPrimary = Color(0xFF0F172A),
        textSecondary = Color(0xFF64748B),
        borderColor = Color(0xFFE2E8F0)
    ),
    FUTEBOL(
        title = "Verde Arena Clean",
        iconEmoji = "⚽",
        description = "Estilo esportivo clean, tom de gramado refinado #16A34A e cards brancos #FFFFFF.",
        primaryColor = Color(0xFF16A34A),
        secondaryColor = Color(0xFFD97706),
        backgroundColor = Color(0xFFF8FAFC),
        surfaceColor = Color(0xFFFFFFFF),
        accentGlow = Color(0xFF22C55E),
        termSession = "Partida Tática",
        termZone = "Ritmo de Arena",
        termStreak = "Invicto na Pista",
        textPrimary = Color(0xFF0F172A),
        textSecondary = Color(0xFF64748B),
        borderColor = Color(0xFFE2E8F0)
    ),
    COSMOS(
        title = "Grafite Chumbo Slate (Dark Minimal)",
        iconEmoji = "🌌",
        description = "Modo Escuro Minimalista em tom Grafite Chumbo #0F172A com cards #1E293B sem azul saturado.",
        primaryColor = Color(0xFF8B5CF6),
        secondaryColor = Color(0xFF06B6D4),
        backgroundColor = Color(0xFF0F172A), // Dark Slate Minimal
        surfaceColor = Color(0xFF1E293B),
        accentGlow = Color(0xFFA78BFA),
        termSession = "Salto Quântico",
        termZone = "Foco Estelar",
        termStreak = "Órbita Ativa",
        textPrimary = Color(0xFFF8FAFC),
        textSecondary = Color(0xFF94A3B8),
        borderColor = Color(0xFF334155)
    ),
    RPG(
        title = "Âmbar Sand Clean",
        iconEmoji = "🗡️",
        description = "Estética leve tom areia quente #FAFAF9 com detalhes em Âmbar #D97706 e cards brancos.",
        primaryColor = Color(0xFFD97706),
        secondaryColor = Color(0xFFDC2626),
        backgroundColor = Color(0xFFFAFAF9),
        surfaceColor = Color(0xFFFFFFFF),
        accentGlow = Color(0xFFF59E0B),
        termSession = "Missão de Pista",
        termZone = "Aura de Batalha",
        termStreak = "Escudo de Ofensiva",
        textPrimary = Color(0xFF0F172A),
        textSecondary = Color(0xFF64748B),
        borderColor = Color(0xFFE7E5E4)
    );

    companion object {
        fun fromId(id: String): AppSkinId {
            return values().firstOrNull { it.name.equals(id, ignoreCase = true) } ?: ATLETISMO
        }
    }
}
