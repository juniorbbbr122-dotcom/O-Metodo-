package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.DailyReadinessEntity
import com.example.data.DefaultWeeklyChallenges
import com.example.data.MentalTrunfo
import com.example.data.MindsetRepository
import com.example.data.OfficialTrunfos
import com.example.data.UserProfileEntity
import com.example.data.WeeklyChallenge
import com.example.data.WorkoutLogEntity
import com.example.ui.theme.AppSkinId
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MindsetViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = MindsetRepository(AppDatabase.getDatabase(application))

    val userProfile: StateFlow<UserProfileEntity> = repository.userProfile
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserProfileEntity())

    val workoutLogs: StateFlow<List<WorkoutLogEntity>> = repository.workoutLogs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val todayReadiness: StateFlow<DailyReadinessEntity?> = repository.getReadinessForToday()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // Current Session Selector Choice
    private val _selectedSessionType = MutableStateFlow("Tiro / Pista (800m / 1500m / Tempo Run)")
    val selectedSessionType: StateFlow<String> = _selectedSessionType.asStateFlow()

    // Recommended Trunfos
    val recommendedTrunfos: StateFlow<List<MentalTrunfo>> = _selectedSessionType.combine(userProfile) { session, profile ->
        val targetCategory = when {
            session.contains("Tiro") || session.contains("Pista") -> "Tiro / Pista"
            session.contains("Rodagem") -> "Rodagem Leve / Tático"
            session.contains("Longão") -> "Longão / Teste de Prova"
            session.contains("Pré-Prova") || session.contains("Ansiedade") -> "Pré-Prova / Ansiedade"
            else -> "Rodagem Leve / Tático"
        }
        
        OfficialTrunfos.list.filter { trunfo ->
            trunfo.target.contains(targetCategory, ignoreCase = true) ||
            targetCategory.contains(trunfo.target, ignoreCase = true)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), OfficialTrunfos.list.take(3))

    // Active detail screen trunfo
    private val _activeTrunfo = MutableStateFlow<MentalTrunfo?>(OfficialTrunfos.list.first())
    val activeTrunfo: StateFlow<MentalTrunfo?> = _activeTrunfo.asStateFlow()

    // Weekly Challenges State
    private val _weeklyChallenges = MutableStateFlow(DefaultWeeklyChallenges.list)
    val weeklyChallenges: StateFlow<List<WeeklyChallenge>> = _weeklyChallenges.asStateFlow()

    // Modals state
    val showCelebrationModal = MutableStateFlow(false)
    val showChestRewardModal = MutableStateFlow(false)
    val showImportModalApp = MutableStateFlow<String?>(null)
    val showHonorCodeModal = MutableStateFlow(false)

    // Tab state (0: Dashboard, 1: Rituais & Prontidão, 2: Diário, 3: Perfil & Gamificação, 4: Biblioteca/PDFs, 5: Avatar Studio)
    val activeTab = MutableStateFlow(0)

    init {
        viewModelScope.launch {
            repository.ensureDefaultProfileCreated()
        }
    }

    fun selectSessionType(type: String) {
        _selectedSessionType.value = type
    }

    fun selectTrunfoDetail(trunfo: MentalTrunfo) {
        _activeTrunfo.value = trunfo
    }

    fun updateSkin(skin: AppSkinId) {
        viewModelScope.launch {
            val current = userProfile.value
            repository.updateProfile(current.copy(activeThemeId = skin.name))
        }
    }

    fun updateGoals(targetDistance: String, currentRP: String, targetTime: String) {
        viewModelScope.launch {
            val current = userProfile.value
            repository.updateProfile(
                current.copy(
                    targetDistance = targetDistance,
                    currentRP = currentRP,
                    targetTime = targetTime
                )
            )
        }
    }

    fun updateAvatar(
        gender: String,
        skinTone: String,
        hairStyle: String,
        hairColor: String,
        outfit: String,
        accessory: String,
        newXp: Int,
        unlockedItems: String
    ) {
        viewModelScope.launch {
            val current = userProfile.value
            repository.updateProfile(
                current.copy(
                    avatarGender = gender,
                    avatarSkinTone = skinTone,
                    avatarHairStyle = hairStyle,
                    avatarHairColor = hairColor,
                    equippedOutfit = outfit,
                    equippedAccessory = accessory,
                    xp = newXp,
                    unlockedItems = unlockedItems
                )
            )
        }
    }

    fun claimChallengeReward(challenge: WeeklyChallenge) {
        viewModelScope.launch {
            val current = userProfile.value
            val badges = current.unlockedBadges.split(",").toMutableList()
            if (!badges.contains(challenge.rewardBadge)) {
                badges.add(challenge.rewardBadge)
            }

            val unlocked = current.unlockedItems.split(",").toMutableList()
            challenge.rewardItemUnlock?.let { item ->
                if (!unlocked.contains(item)) {
                    unlocked.add(item)
                }
            }

            repository.updateProfile(
                current.copy(
                    xp = current.xp + challenge.rewardXp,
                    unlockedBadges = badges.joinToString(","),
                    unlockedItems = unlocked.joinToString(",")
                )
            )

            // Mark challenge reward as claimed
            _weeklyChallenges.value = _weeklyChallenges.value.map {
                if (it.id == challenge.id) it.copy(isRewardClaimed = true) else it
            }

            showChestRewardModal.value = true
        }
    }

    fun toggleRitual(ritualType: String) {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        viewModelScope.launch {
            val current = userProfile.value
            val isNewDay = current.lastRitualDate != today
            var morning = if (isNewDay) false else current.morningRitualDone
            var preRun = if (isNewDay) false else current.preRunRitualDone
            var recovery = if (isNewDay) false else current.recoveryRitualDone

            when (ritualType) {
                "MORNING" -> morning = !morning
                "PRERUN" -> preRun = !preRun
                "RECOVERY" -> recovery = !recovery
            }

            var xpGain = 0
            if (morning || preRun || recovery) xpGain = 15

            repository.updateProfile(
                current.copy(
                    morningRitualDone = morning,
                    preRunRitualDone = preRun,
                    recoveryRitualDone = recovery,
                    lastRitualDate = today,
                    xp = current.xp + xpGain
                )
            )

            // Increment Challenge #3 (Respiração Vagal) if preRun
            if (preRun) {
                _weeklyChallenges.value = _weeklyChallenges.value.map { ch ->
                    if (ch.targetTrunfoIds.contains(3)) {
                        val newCount = (ch.currentProgress + 1).coerceAtMost(ch.targetCount)
                        ch.copy(currentProgress = newCount, isCompleted = newCount >= ch.targetCount)
                    } else ch
                }
            }
        }
    }

    fun calculateAndSaveReadiness(
        energy: Int,
        focus: Int,
        sleep: Int,
        hydration: Int,
        muscle: Int
    ) {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val sum = energy + focus + sleep + hydration + muscle // max 25
        val percentage = (sum * 4) // 0-100%

        val advice = when {
            percentage >= 85 -> "Prontidão Total de Pico! Excelente dia para sessões de Tiro / Pista ou teste de ritmo."
            percentage >= 65 -> "Boa Prontidão. Sessão moderada recomendada com ancoragem do Trunfo #1 ou #7."
            else -> "Recuperação Ativa Necessária. Priorize rodagem leve com o Trunfo #3 (Regulagem de Flow)."
        }

        viewModelScope.launch {
            repository.saveReadiness(
                DailyReadinessEntity(
                    date = today,
                    energy = energy,
                    focus = focus,
                    sleepQuality = sleep,
                    hydration = hydration,
                    muscleRecovery = muscle,
                    readinessScore = percentage,
                    recommendationText = advice
                )
            )
        }
    }

    fun logWorkout(
        title: String,
        sessionType: String,
        distanceKm: Double,
        durationMinutes: Double,
        rpe: Int,
        trunfoId: Int,
        notes: String,
        importedFrom: String? = null
    ) {
        viewModelScope.launch {
            val paceVal = if (distanceKm > 0) {
                val totalSecs = (durationMinutes * 60).toInt()
                val secPerKm = (totalSecs / distanceKm).toInt()
                val mins = secPerKm / 60
                val secs = secPerKm % 60
                String.format(Locale.getDefault(), "%02d:%02d/km", mins, secs)
            } else "00:00/km"

            val proximity = calculateProximityPercentage(distanceKm, durationMinutes)

            val newWorkout = WorkoutLogEntity(
                title = title.ifBlank { "Treino Neurocognitivo" },
                sessionType = sessionType,
                distanceKm = distanceKm,
                durationMinutes = durationMinutes,
                pacePerKm = paceVal,
                rpe = rpe,
                trunfoUsedId = trunfoId,
                importedFromApp = importedFrom,
                notes = notes,
                proximityPercentage = proximity
            )

            repository.saveWorkout(newWorkout)

            // Update user profile: +50 XP, increase streak
            val current = userProfile.value
            repository.updateProfile(
                current.copy(
                    xp = current.xp + 50,
                    streakDays = current.streakDays + 1
                )
            )

            // Update matching weekly challenge progress
            _weeklyChallenges.value = _weeklyChallenges.value.map { ch ->
                if (ch.targetTrunfoIds.contains(trunfoId)) {
                    val newCount = (ch.currentProgress + 1).coerceAtMost(ch.targetCount)
                    ch.copy(currentProgress = newCount, isCompleted = newCount >= ch.targetCount)
                } else ch
            }

            showCelebrationModal.value = true
        }
    }

    fun buyStreakFreeze() {
        val current = userProfile.value
        if (current.xp >= 100) {
            viewModelScope.launch {
                repository.updateProfile(
                    current.copy(
                        xp = current.xp - 100,
                        streakFreezeCount = current.streakFreezeCount + 1
                    )
                )
            }
        }
    }

    fun equipTitle(title: String) {
        viewModelScope.launch {
            val current = userProfile.value
            repository.updateProfile(current.copy(equippedTitle = title))
        }
    }

    fun pledgeHonorCode() {
        viewModelScope.launch {
            val current = userProfile.value
            repository.updateProfile(current.copy(hasPledgedHonorCode = true))
            showHonorCodeModal.value = false
        }
    }

    private fun calculateProximityPercentage(distanceKm: Double, durationMinutes: Double): Double {
        val target = userProfile.value.targetTime
        val parts = target.split(":")
        val targetMins = if (parts.size == 2) {
            parts[0].toDoubleOrNull() ?: 40.0 + (parts[1].toDoubleOrNull() ?: 0.0) / 60.0
        } else 40.0

        val ratio = (targetMins / (durationMinutes.coerceAtLeast(1.0))) * 100.0
        return ratio.coerceIn(70.0, 100.0)
    }

    fun getTargetPacePerKm(): String {
        val profile = userProfile.value
        val parts = profile.targetTime.split(":")
        if (parts.size != 2) return "04:00/km"
        val mins = parts[0].toIntOrNull() ?: 40
        val secs = parts[1].toIntOrNull() ?: 0
        val totalSecs = mins * 60 + secs

        val dist = when (profile.targetDistance) {
            "800m" -> 0.8
            "1500m" -> 1.5
            "5000m" -> 5.0
            "10k" -> 10.0
            "21k" -> 21.097
            "42k" -> 42.195
            else -> 10.0
        }

        val secPerKm = (totalSecs / dist).toInt()
        val pMin = secPerKm / 60
        val pSec = secPerKm % 60
        return String.format(Locale.getDefault(), "%02d:%02d/km", pMin, pSec)
    }

    fun getLapSplit400m(): String {
        val profile = userProfile.value
        val parts = profile.targetTime.split(":")
        if (parts.size != 2) return "1m36s / 400m"
        val mins = parts[0].toIntOrNull() ?: 40
        val secs = parts[1].toIntOrNull() ?: 0
        val totalSecs = mins * 60 + secs

        val dist = when (profile.targetDistance) {
            "800m" -> 0.8
            "1500m" -> 1.5
            "5000m" -> 5.0
            "10k" -> 10.0
            "21k" -> 21.097
            "42k" -> 42.195
            else -> 10.0
        }

        val secPer400 = ((totalSecs / dist) * 0.4).toInt()
        val pMin = secPer400 / 60
        val pSec = secPer400 % 60
        return if (pMin > 0) "${pMin}m${pSec}s / 400m" else "${pSec}s / 400m"
    }
}
