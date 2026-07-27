package com.example.data

data class WeeklyChallenge(
    val id: String,
    val title: String,
    val description: String,
    val targetTrunfoIds: List<Int>,
    val targetCount: Int,
    val currentProgress: Int,
    val rewardXp: Int,
    val rewardBadge: String,
    val rewardItemUnlock: String? = null,
    val isCompleted: Boolean = false,
    val isRewardClaimed: Boolean = false
)

object DefaultWeeklyChallenges {
    val list = listOf(
        WeeklyChallenge(
            id = "challenge_1",
            title = "Aço Cognitivo na Pista",
            description = "Pratique o Trunfo #4 (O Diálogo Interno Inquebrável) por 3 treinos esta semana.",
            targetTrunfoIds = listOf(4),
            targetCount = 3,
            currentProgress = 1,
            rewardXp = 200,
            rewardBadge = "🏅 Medalha: Mestre da Voz Interna",
            rewardItemUnlock = "OCULOS_CICLISMO_SPEED"
        ),
        WeeklyChallenge(
            id = "challenge_2",
            title = "Domínio da Acidose Metabólica",
            description = "Complete 2 sessões ativando a Neutralização do Governador Central (Trunfo #5).",
            targetTrunfoIds = listOf(5),
            targetCount = 2,
            currentProgress = 1,
            rewardXp = 250,
            rewardBadge = "⚡ Selo: Resistência Extrema a Lactato",
            rewardItemUnlock = "MACAQUAO_TRIATHLON"
        ),
        WeeklyChallenge(
            id = "challenge_3",
            title = "Ritual da Calmaria Pré-Largada",
            description = "Execute a Respiração Vagal 4-7-8 (Trunfo #3) antes de 2 treinos ou provas.",
            targetTrunfoIds = listOf(3),
            targetCount = 2,
            currentProgress = 0,
            rewardXp = 150,
            rewardBadge = "🧘 Troféu: Mente em Estado de Flow",
            rewardItemUnlock = "HEADBAND_NEON"
        ),
        WeeklyChallenge(
            id = "challenge_4",
            title = "O Maestro da Cadência 180 PTM",
            description = "Aplique a Âncora Proprioceptiva de Cadência (Trunfo #7) em 1 longão.",
            targetTrunfoIds = listOf(7),
            targetCount = 1,
            currentProgress = 0,
            rewardXp = 300,
            rewardBadge = "⏱️ Emblema: Relógio Humano 180 PTM",
            rewardItemUnlock = "CORTA_VENTO_TACTICAL"
        )
    )
}
