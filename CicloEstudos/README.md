<div align="center">

# 📚 Ciclo de Estudos

### Study diary with a review schedule and local notifications
**App 03** of the *Projeto Integrado de Desenvolvimento Mobile*

![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-MVVM-2E7D32)
![Room](https://img.shields.io/badge/Room-Persistence-00796B)
![Notifications](https://img.shields.io/badge/AlarmManager-Local%20Notifications-00695C)
![minSdk](https://img.shields.io/badge/minSdk-24-1B5E20)

🇬🇧 [English](#-english) · 🇧🇷 [Português](#-português) · 🎨 open [`design.html`](design.html) for the visual showcase

</div>

---

## 🇬🇧 English

### Overview
**Ciclo de Estudos** is an Android app to organize your study routine: register the subjects and topics
you studied, keep a history of the content you read, and build a **review schedule** that fires
**local notifications** at the exact time — even with the app closed. It is App 03 of a three‑app
ecosystem that shares the same visual identity (green/teal palette, typography and components).

> 🎨 Open [`design.html`](design.html) in any browser to see a full visual mockup of every screen.

### ✨ Features
- **Subjects & topics** — register each study with its content read (optional).
- **Review schedule** (home) — list ordered by the next review, with a status badge
  (Today / Late / Scheduled / Done) and filters (All / Pending / Done).
- **Study history** — every study ordered by study date.
- **Local notifications** — fired at the exact review time via `AlarmManager`, surviving app close,
  reinstall and device reboot (alarms are re‑registered on app start and on boot).
- **Mark as reviewed, edit and delete** (with a confirmation dialog).
- **Material 3 DatePicker & TimePicker** to schedule date and time (24‑hour).

### 🏗️ Tech stack & architecture
| Layer | Choice |
|------|--------|
| UI | Jetpack Compose · Material 3 · Navigation Compose |
| Pattern | **MVVM** — `ViewModel` + `StateFlow` collected with `collectAsStateWithLifecycle` |
| Persistence | **Room** (`Entity` · `Dao` · `Database`) via KSP |
| Notifications | **AlarmManager** (`setExactAndAllowWhileIdle`) + `BroadcastReceiver` + `NotificationManager` |
| DI | Manual container exposed by the `Application` (no Hilt) |
| Toolchain | Kotlin 2.2.10 · AGP 9.2.1 · Compose BOM 2026.02.01 · minSdk 24 / target 36 / Java 11 |

#### Package structure (`com.example.cicloestudos`)
```
data/
 ├─ model/        StatusRevisao, FiltroRevisao, EstudoUiModel, calcularStatus()
 ├─ local/        EstudoEntity, EstudoDao, AppDatabase
 └─ repository/   EstudoRepository, EstudoRepositoryImpl
notification/     NotificationHelper, RevisaoScheduler, AlarmRevisaoScheduler,
                  RevisaoAlarmReceiver, BootReceiver
di/               AppContainer (manual DI)
ui/
 ├─ screens/      RevisoesScreen, HistoricoScreen, CadastroEstudoScreen
 ├─ components/   EstudoCard, StatusChip, AppTopBar, AppBottomBar, EstadoVazio, Seletores…
 ├─ navigation/   Rotas, CicloEstudosNavHost
 └─ theme/        Color.kt, Type.kt, Shape.kt, Theme.kt
viewmodel/        EstudosViewModel, CadastroViewModel, AppViewModelProvider
util/             DateUtils
MainActivity.kt   +  CicloEstudosApp (Application)
```

### ✅ Validation
- Subject and topic **cannot be empty** (error shown in the field).
- The review **must be after** the study date.
- With notifications on, the review **must be in the future** (24‑hour: `20` = 8 PM).
- The **Save** button stays disabled while the form is invalid.

### ▶️ How to run
1. Open the `CicloEstudos/` folder in **Android Studio** (compatible with AGP 9.2.1 / Kotlin 2.2.10).
2. Wait for the **Gradle Sync** to download the dependencies (Room/KSP, Navigation, etc.).
   > The project sets `android.disallowKotlinSourceSets=false` in `gradle.properties` — required so KSP/Room works with AGP 9's built‑in Kotlin.
3. Pick an emulator or device with **API 24+** (`minSdk = 24`).
4. Press **Run ▶** on the `app` module.
5. On first launch, grant the **notification** permission (Android 13+).

> 💡 To test a notification quickly: create a review for a time a few minutes ahead, in **24‑hour**
> format, using the **device clock** as reference (the alarm fires by the device clock). If exact
> alarms are blocked, allow **Settings → Apps → Ciclo de Estudos → Alarms & reminders**.

---

## 🇧🇷 Português

### Visão geral
O **Ciclo de Estudos** é um app Android para organizar a rotina de estudos: cadastrar disciplinas e
tópicos estudados, manter um histórico dos conteúdos lidos e montar um **cronograma de revisões** que
dispara **notificações locais** no horário exato — mesmo com o app fechado. É o App 03 de um
ecossistema de três apps que compartilham a mesma identidade visual (paleta verde/teal, tipografia e
componentes).

> 🎨 Abra o [`design.html`](design.html) em qualquer navegador para ver o mockup visual de todas as telas.

### ✨ Funcionalidades
- **Disciplinas e tópicos** — cadastro de cada estudo com o conteúdo lido (opcional).
- **Cronograma de revisões** (tela inicial) — lista ordenada pela próxima revisão, com selo de status
  (Hoje / Atrasada / Agendada / Concluída) e filtros (Todas / Pendentes / Concluídas).
- **Histórico de estudos** — todos os registros ordenados pela data de estudo.
- **Notificações locais** — disparadas no horário exato via `AlarmManager`, sobrevivendo a fechar o
  app, reinstalar e reiniciar o celular (os alarmes são re‑registrados ao abrir o app e no boot).
- **Marcar como revisado, editar e excluir** (com diálogo de confirmação).
- **DatePicker e TimePicker** do Material 3 para agendar data e hora (formato 24h).

### 🏗️ Stack tecnológico e arquitetura
| Camada | Escolha |
|------|--------|
| UI | Jetpack Compose · Material 3 · Navigation Compose |
| Padrão | **MVVM** — `ViewModel` + `StateFlow` coletado com `collectAsStateWithLifecycle` |
| Persistência | **Room** (`Entity` · `Dao` · `Database`) via KSP |
| Notificações | **AlarmManager** (`setExactAndAllowWhileIdle`) + `BroadcastReceiver` + `NotificationManager` |
| Injeção | Container manual exposto pela `Application` (sem Hilt) |
| Toolchain | Kotlin 2.2.10 · AGP 9.2.1 · Compose BOM 2026.02.01 · minSdk 24 / target 36 / Java 11 |

#### Estrutura de pacotes (`com.example.cicloestudos`)
```
data/
 ├─ model/        StatusRevisao, FiltroRevisao, EstudoUiModel, calcularStatus()
 ├─ local/        EstudoEntity, EstudoDao, AppDatabase
 └─ repository/   EstudoRepository, EstudoRepositoryImpl
notification/     NotificationHelper, RevisaoScheduler, AlarmRevisaoScheduler,
                  RevisaoAlarmReceiver, BootReceiver
di/               AppContainer (DI manual)
ui/
 ├─ screens/      RevisoesScreen, HistoricoScreen, CadastroEstudoScreen
 ├─ components/   EstudoCard, StatusChip, AppTopBar, AppBottomBar, EstadoVazio, Seletores…
 ├─ navigation/   Rotas, CicloEstudosNavHost
 └─ theme/        Color.kt, Type.kt, Shape.kt, Theme.kt
viewmodel/        EstudosViewModel, CadastroViewModel, AppViewModelProvider
util/             DateUtils
MainActivity.kt   +  CicloEstudosApp (Application)
```

### ✅ Validação
- Disciplina e tópico **não podem ser vazios** (erro exibido no próprio campo).
- A revisão **deve ser posterior** à data do estudo.
- Com a notificação ligada, a revisão **deve ser no futuro** (formato 24h: `20` = 8 da noite).
- O botão **Salvar** fica desabilitado enquanto o formulário for inválido.

### ▶️ Como executar
1. Abra a pasta `CicloEstudos/` no **Android Studio** (compatível com AGP 9.2.1 / Kotlin 2.2.10).
2. Aguarde o **Gradle Sync** baixar as dependências (Room/KSP, Navigation, etc.).
   > O projeto define `android.disallowKotlinSourceSets=false` no `gradle.properties` — necessário para
   > o KSP/Room funcionar com o Kotlin embutido do AGP 9.
3. Selecione um emulador ou dispositivo com **API 24+** (`minSdk = 24`).
4. Clique em **Run ▶** no módulo `app`.
5. No primeiro uso, conceda a permissão de **notificações** (Android 13+).

> 💡 Para testar a notificação rápido: cadastre uma revisão para alguns minutos à frente, em formato
> **24h**, usando o **relógio do celular** como referência (o alarme dispara pelo relógio do aparelho).
> Se o alarme exato estiver bloqueado, libere em **Configurações → Apps → Ciclo de Estudos →
> Alarmes e lembretes**.

---

<div align="center">
<sub>Kotlin · Jetpack Compose · Material 3 · MVVM · Room · AlarmManager · Navigation Compose</sub>
</div>
