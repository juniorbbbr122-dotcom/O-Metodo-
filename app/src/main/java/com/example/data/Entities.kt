package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workout_logs")
data class WorkoutLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val sessionType: String, // "Tiro / Pista", "Rodagem Leve / Tático", "Longão / Teste de Prova", "Pré-Prova / Ansiedade"
    val distanceKm: Double,
    val durationMinutes: Double,
    val pacePerKm: String,
    val rpe: Int, // 1 to 10
    val trunfoUsedId: Int,
    val importedFromApp: String?, // "Strava", "Garmin", "Polar", "Amazfit", "FitBeing" or null
    val timestamp: Long = System.currentTimeMillis(),
    val notes: String = "",
    val proximityPercentage: Double = 95.0
)

@Entity(tableName = "daily_readiness")
data class DailyReadinessEntity(
    @PrimaryKey val date: String, // "YYYY-MM-DD"
    val energy: Int, // 1-5
    val focus: Int, // 1-5
    val sleepQuality: Int, // 1-5
    val hydration: Int, // 1-5
    val muscleRecovery: Int, // 1-5
    val readinessScore: Int, // 0-100%
    val recommendationText: String
)

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val name: String = "Atleta Inquebrável",
    val xp: Int = 450,
    val streakDays: Int = 5,
    val streakFreezeCount: Int = 1,
    val activeThemeId: String = "ATLETISMO", // "ATLETISMO", "ANIME", "FUTEBOL", "COSMOS", "RPG"
    val equippedTitle: String = "Egoísta da Pista",
    val equippedAvatarFrame: String = "FRAME_GOLD",
    val targetDistance: String = "10k",
    val currentRP: String = "42:30", // mm:ss or hh:mm:ss
    val targetTime: String = "39:50",
    val hasPledgedHonorCode: Boolean = true,
    val morningRitualDone: Boolean = false,
    val preRunRitualDone: Boolean = false,
    val recoveryRitualDone: Boolean = false,
    val lastRitualDate: String = "",
    // AVATAR & UNLOCKS
    val avatarGender: String = "MASCULINO",
    val avatarSkinTone: String = "#F0C8A0",
    val avatarHairStyle: String = "TOPETE_AERO",
    val avatarHairColor: String = "#2C1B18",
    val equippedOutfit: String = "REGATA_NEON_PRO",
    val equippedAccessory: String = "VISEIRA_AERO",
    val unlockedItems: String = "REGATA_PADRAO,REGATA_NEON_PRO,NENHUM,VISEIRA_AERO",
    val unlockedBadges: String = "🏅 Medalha: Mestre da Voz Interna,⚡ Selo: Resistência Extrema a Lactato"
)
