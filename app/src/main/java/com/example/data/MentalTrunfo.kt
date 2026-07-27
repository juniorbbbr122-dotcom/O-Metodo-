package com.example.data

data class MentalTrunfo(
    val id: Int,
    val title: String,
    val description: String,
    val target: String,
    val isUnlocked: Boolean = true,
    val scienceFoundation: String, // 🧬 A CIÊNCIA DO GATILHO (Fisiologia & Neurologia)
    val executionMode: String,     // ⚡ MODO DE EXECUÇÃO NA PISTA / PROVA
    val tacticalMantra: String,    // 🎙️ A VOZ DE COMANDO (Mantra Tático)
    val fatalError: String         // ⚠️ O ERRO FATAL (O que NÃO fazer)
)

object OfficialTrunfos {
    val list = listOf(
        MentalTrunfo(
            id = 1,
            title = "#1 - O Filtro do Êxito",
            description = "Modulação da amígdala e priming dopaminérgico no aquecimento tático",
            target = "Rodagem Leve / Tático",
            isUnlocked = true,
            scienceFoundation = "O Priming cognitivo evoca circuitos de recompensa dopaminérgicos via córtex pré-frontal dorsolateral. Ao resgatar memórias de superação metabólica prévia durante o trote, ocorre a inibição da hiperatividade da amígdala, reduzindo os níveis de cortisol pré-prova e diminuindo a Percepção Subjetiva de Esforço (RPE) basal nos primeiros quilômetros.",
            executionMode = "Durante os 10 minutos finais do aquecimento em trote regenerativo, feche os olhos por 30 segundos durante a caminhada de pausa. Recupere com precisão sensorial o momento de maior dor dominada na sua última prova. Fixe a sensação das pernas firmes cruzando a linha.",
            tacticalMantra = "MINHA MEMÓRIA É MEU SHIELD. MEU CORPO JÁ DOMINOU ESTE RITMO.",
            fatalError = "Permitir ruminação cognitiva sobre treinos abortados ou focar no aquecimento ostensivo de adversários, disparando descarga adrenérgica prematura."
        ),
        MentalTrunfo(
            id = 2,
            title = "#2 - Ancoragem e Neuromapeamento de Ritmo",
            description = "Simulação motor-sensorial e pré-ativação de motoneurônios para Pacing exato",
            target = "Tiro / Pista",
            isUnlocked = true,
            scienceFoundation = "Visualização motora ativadora das áreas pré-motora e suplementar motora do cérebro. Dispara descargas corticospinais sub-lineares que pré-ativam as unidades motoras de contração rápida (Tipo IIa e IIx), ajustando o recrutamento biomecânico para a frequência de passada e cadência exatas (180+ ptm) antes de tocar no tartan.",
            executionMode = "3 minutos antes do primeiro tiro de 400m ou 1000m, posicione-se na linha de partida. Visualize mentalmente em tempo real a transição da primeira curva: o balanço dos braços em 90º, a respiração cadenciada 2x2 e o tempo de contato com o solo mínimo.",
            tacticalMantra = "TRILHO MENTAL TRAÇADO. EXECUÇÃO MECÂNICA EM MODO PILOTO.",
            fatalError = "Fantasiar uma corrida sem sofrimento biomecânico. A visualização eficiente deve focar na dor da acidose sendo controlada com postura impecável."
        ),
        MentalTrunfo(
            id = 3,
            title = "#3 - Respiração Vagal 4-7-8 (Regulagem de Flow)",
            description = "Modulação do sistema parasimpático para contenção de taquicardia pré-prova",
            target = "Pré-Prova / Ansiedade",
            isUnlocked = true,
            scienceFoundation = "Ativação do eferente vagal cardíaco. A expiração prolongada ativa os barorreceptores carotídeos, aumentando a Variabilidade da Frequência Cardíaca (VFC) e promovendo varredura de catecolaminas em excesso. Isso previne o esgotamento prematuro do glicogênio hepático motivado por pânico pré-largada.",
            executionMode = "No curral de largada ou 5 minutos antes da chamada dos 1500m/10k: posicione as costas eretas, exale todo o ar. Inspire pelo nariz em 4s, segure o ar comprimido no diafragma por 7s e exale ruidosamente pela boca em 8s. Repita por 4 a 6 ciclos completos.",
            tacticalMantra = "PULSO SOB CONTROLE. ADRENALINA É COMBUSTÍVEL, NÃO PÂNICO.",
            fatalError = "Realizar hiperventilação acelerada por ansiedade, provocando alcalose respiratória (redução excessiva de CO2) e tontura pré-prova."
        ),
        MentalTrunfo(
            id = 4,
            title = "#4 - O Diálogo Interno Inquebrável (Self-Talk Tático)",
            description = "Reenquadramento atencional de 2ª pessoa e inibição da fadiga central",
            target = "Tiro / Pista",
            isUnlocked = true,
            scienceFoundation = "Atuação no Córtex Cingulado Anterior. Mudar a autoconversa de 1ª pessoa ('não aguento mais') para instruções imperativas em 2ª pessoa ('Você mantém a cadência agora!') reduz a ativação da insula anterior, atenuando a percepção de esforço (RPE) sem alteração no consumo de oxigênio (VO2).",
            executionMode = "Nos últimos 200 metros da série de tiros de pista ou no km 8 dos 10k, quando o acúmulo de íons de hidrogênio travar as pernas, ordene verbalmente em voz baixa comandos biomecânicos diretos: 'Puxa o joelho!', 'Solta os ombros!', 'Você domina essa reta!'.",
            tacticalMantra = "TRONCO ERETO, PASSADA LEVE! VOCÊ É INQUEBRÁVEL NA RETA!",
            fatalError = "Usar frases com negações como 'Não desacelere' ou 'Não quebre'. O cérebro processa o conceito 'desacelerar/quebrar', acelerando a inibição motora."
        ),
        MentalTrunfo(
            id = 5,
            title = "#5 - Neutralização do Governador Central (Tolerância à Acidose)",
            description = "Dissociação da nocicepção de acúmulo de íons H+ para expansão de limite",
            target = "Tiro / Pista",
            isUnlocked = true,
            scienceFoundation = "Modelo do Governador Central de Timothy Noakes. A queimação muscular intensa no LTA2 (Limiar Anaeróbico 2) é um sinal de proteção preventivo do cérebro, não uma falha física iminente. A reinterpretação afetiva da acidose metabólica permite estender o tempo até a exaustão em até 15%.",
            executionMode = "Ao sentir a ardência de lactato nos quadríceps nos 300m finais do tiro: esboce um leve sorriso tático (ativação do nervo facial diminui o estresse). Interprete a ardência não como dano, mas como a prova biológica de que você está expandindo seu VO2máx.",
            tacticalMantra = "A ACIDOSE É APENAS INFORMAÇÃO. MINHAS PERNAS CONTINUAM.",
            fatalError = "Confundir desconforto metabólico natural do tiro de pista com lesão estrutural e abortar a repetição antes da linha final."
        ),
        MentalTrunfo(
            id = 6,
            title = "#6 - Mente de Pelotão e Foco Associativo Externo",
            description = "Sincronização biométrica e redução do custo metabólico atencional",
            target = "Longão / Teste de Prova",
            isUnlocked = true,
            scienceFoundation = "Facilitação Social e Redução do Custo Atencional do Pacing. Correr em vácuo tático (drafting) atrás de outro atleta reduz o arrasto aerodinâmico em 8% e transfere a responsabilidade neurológica do Pacing, reduzindo a atividade do córtex pré-frontal e economizando glicogênio.",
            executionMode = "Em provas longas (21k / 42k) ou longões de rodagem, fixe o olhar na escápula do corredor à sua frente. Sincronize o ritmo de pisada e respiração. Abandone a checagem contínua do GPS e deixe o grupo puxar o ritmo até o quilômetro de ataque planejado.",
            tacticalMantra = "VÁCUO PERFEITO. ECONOMIA DE GLICOGÊNIO ATÉ O ATAQUE.",
            fatalError = "Gastar energia física e mental tentando liderar o grupo nos quilômetros iniciais por vaidade ou empolgação."
        ),
        MentalTrunfo(
            id = 7,
            title = "#7 - Âncora Proprioceptiva de Cadência (180 PTM)",
            description = "Biofeedback biomecânico para preservação da economia de corrida sob fadiga",
            target = "Longão / Teste de Prova",
            isUnlocked = true,
            scienceFoundation = "Redução do oscilamento vertical e pico de força de impacto no solo. Com o avanço do tempo de prova, a fadiga neuromuscular reduz a cadência e aumenta a passada excessiva (overstriding). Forçar a cadência para 180 ptm preserva a elasticidade do tendão de Aquiles e diminui o RPE.",
            executionMode = "A cada 2km em provas de fundo ou longões, faça um varredura corporal de 10 segundos: toque levemente o polegar no indicador em ritmo rápido, sincronizando a remada de braços curta e o toque dos pés logo abaixo do centro de massa.",
            tacticalMantra = "CADÊNCIA RÁPIDA, PISADA LEVE, OMBROS RELAXADOS.",
            fatalError = "Aumentar a amplitude da passada projetando o calcanhar à frente ao cansar, gerando frenagem biomecânica e sobrecarga no joelho."
        ),
        MentalTrunfo(
            id = 8,
            title = "#8 - Blindagem de Locus Interno",
            description = "Desconexão de fatores incontroláveis e foco exclusivo em processo",
            target = "Pré-Prova / Ansiedade",
            isUnlocked = true,
            scienceFoundation = "Redução da Carga Cognitiva via Locus de Controle Interno. Preocupações com clima, vento, altimetria ou adversários sobrecarregam a memória de trabalho. Redirecionar o foco para métricas sob controle direto (frequência de hidratação, postura, mantra) mantém o estado neurocognitivo ótimo.",
            executionMode = "Se o dia da prova apresentar vento forte ou chuva: declare mentalmente 'O clima é o mesmo para todos, mas minha preparação mental é superior'. Concentre-se 100% no bloco de 1km atual e na ingestão exata de carboidratos.",
            tacticalMantra = "CONTROLO APENAS MINHA MENTE E MINHA PASSADA.",
            fatalError = "Checar obsessivamente a previsão do tempo ou murmurar reclamações no aquecimento, drenando energia mental crítica."
        ),
        MentalTrunfo(
            id = 9,
            title = "#9 - Fragmentação Tática (Chunking Cognitivo)",
            description = "Divisão de distâncias épicas em módulos neurocomputacionais acessíveis",
            target = "Longão / Teste de Prova",
            isUnlocked = true,
            scienceFoundation = "Segmentação de metas e economia de dopamina. O cérebro humano avalia o esforço total acumulado; visualizar 42km causa inibição central prévia. Dividir a prova em 8 blocos de 5km mantém o sistema de recompensa ativo a cada conclusão parcial.",
            executionMode = "Ao alinhar para uma maratona ou meia-maratona, ignore os 42km/21km totais no pórtico. Mentalize apenas o módulo atual (Ex: 'Estou correndo um treino leve de 5km'). Ao atingir o km 5, celebre internamente e resete o cronômetro mental para os próximos 5km.",
            tacticalMantra = "APENAS ESTE BLOCO. NADA EXISTE ALÉM DESTE KM.",
            fatalError = "No km 7 de uma maratona, pensar: 'Ainda faltam 35km de sofrimento', disparando pânico e sensação de impotência."
        ),
        MentalTrunfo(
            id = 10,
            title = "#10 - O Ritual do Gatilho Motor de Partida",
            description = "Ancoragem cinestésica para disparo imediato do estado de prontidão simpática",
            target = "Pré-Prova / Ansiedade",
            isUnlocked = true,
            scienceFoundation = "Condicionamento pavloviano e ancoragem PNL (Programação Neurolinguística). Associar um gesto físico específico com o estado de prontidão tática cria um reflexo neuroendócrino imediato, liberando noradrenalina e aumentando o foco visual estreito (tunnel vision positiva).",
            executionMode = "A exatamente 30 segundos da largada ou da buzina do tiro de pista: ajuste o relógio, dê duas batidas firmes no peitoral com a mão direita, pule duas vezes no lugar ativando as panturrilhas e verbalize a palavra de ordem.",
            tacticalMantra = "MODO DE GUERRA ATIVADO. HORA DA VERDADE!",
            fatalError = "Entrar na linha de partida de forma passiva, olhando para os lados ou conversando sobre assuntos aleatórios, perdendo o pico de foco inicial."
        )
    )
}
