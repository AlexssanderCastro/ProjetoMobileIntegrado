<div align="center">

# 📱 Projeto Mobile Integrado

### An ecosystem of three native Android apps built in Kotlin · *Um ecossistema de três apps Android nativos em Kotlin*

![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-MVVM%20%2B%20Compose-2E7D32)
![Room](https://img.shields.io/badge/Persistence-Room-00796B)
![minSdk](https://img.shields.io/badge/minSdk-24-1B5E20)
![Apps](https://img.shields.io/badge/Apps-3-F9A825)

**Projeto Integrado de Desenvolvimento Mobile** — three apps · one shared visual identity · one team

🇬🇧 [English](#-english) · 🇧🇷 [Português](#-português)

</div>

---

## 🇬🇧 English

### 🌎 Overview
This repository hosts a **collaborative ecosystem of three Android applications** written in **Kotlin**.
Each member of the team leads one app — owning its architecture, implementation and the translation of
the design into code — while the three apps share **one unified visual identity** (the same palette,
typography and component patterns) so the portfolio feels like a single product family.

Every app is an **independent Android Studio project** living in its own subfolder, with its own detailed
`README.md`. This document is the **umbrella guide** that ties them together.

### 🧩 The three apps

| # | App | Scope | Key technologies | Module |
|---|-----|-------|------------------|--------|
| 01 | 💰 **Personal Finance** | Dynamic monthly spending control with a budget cap | Jetpack Compose · mutable lists · input validation · reactive balance & visual alerts | [`financas-pessoais/`](financas-pessoais/README.md) |
| 02 | 🎓 **Academic Management** | Student routine: events, exams, assignments and lectures | MVVM · StateFlow · **Room** · Navigation · favorites & category filters | [`Gestao/`](Gestao/README.md) |
| 03 | 📚 **Study Cycle & Reviews** | Study diary with a review schedule and local reminders | MVVM · **Room** · **AlarmManager** · DatePicker/TimePicker · local notifications | [`CicloEstudos/`](CicloEstudos/README.md) |

> 👉 Open each module's `README.md` for screen-by-screen details.

### 🎨 Shared visual identity
All three apps consume a centralized Material 3 theme (`ui/theme/Color.kt`), so **no screen hardcodes
colors**. **Green** is the primary color and **teal** the secondary; **yellow** is reserved for warnings
and **red** for errors / negative items — with full **light and dark** variants.

| Role | Hex | | Role | Hex |
|------|-----|---|------|-----|
| Primary Green | `#2E7D32` | | Background (light) | `#F6F8F6` |
| Dark Green | `#1B5E20` | | Surface (light) | `#FFFFFF` |
| Light Green | `#A5D6A7` | | Warning Yellow | `#F9A825` |
| Secondary Teal | `#00796B` | | Danger Red | `#C62828` |

### 🏗️ Architecture & conventions
- **Jetpack Compose + Material 3** for a fully declarative UI across all apps.
- **MVVM** in the data-driven apps (02 & 03): `ViewModel` exposing an immutable `UiState` via
  `StateFlow`, collected with `collectAsStateWithLifecycle()`. App 01 uses a `ViewModel` with reactive
  Compose state (`mutableStateListOf` / `derivedStateOf`).
- **Room** for local persistence where data is stored (Apps 02 & 03), processed by **KSP**.
- **Calculations and validation live in the ViewModel/Repository — never in the UI.**
- Mandatory **field validation** (empty / invalid formats) with inline error messages.
- Code organized in **clear modules/packages**, one project per app.

### 🗂️ Repository structure
```
ProjetoMobileIntegrado/
├─ financas-pessoais/   # App 01 — Personal Finance      (com.equipe.financas)
├─ Gestao/              # App 02 — Academic Management    (com.atividadeum.appgestaoacademica)
└─ CicloEstudos/        # App 03 — Study Cycle & Reviews  (com.example.cicloestudos)
```
Each folder is a **standalone Gradle project** (its own `settings.gradle.kts` and `gradlew`).

### ▶️ How to run
> Open **each app individually** — point Android Studio at the **module folder**, not the repository root.

1. Install **Android Studio** (2025 / Narwhal or newer) with **JDK 21** (bundled) and the **API 36** SDK platform.
2. `File → Open` and select the desired module folder (`financas-pessoais`, `Gestao` or `CicloEstudos`).
3. Wait for the **Gradle Sync** to download dependencies.
4. Pick an emulator or device with **API 24+** and press **Run ▶**.
5. For App 03, grant the **notification** permission on first launch (Android 13+).

**Command line** (from inside a module folder):
```bash
./gradlew :app:assembleDebug   # build the debug APK
./gradlew :app:installDebug    # install on a connected device/emulator
```
> **AGP 9 note:** these projects use AGP 9 with **bundled Kotlin**, so `gradle.properties` sets
> `android.disallowKotlinSourceSets=false` (required for KSP/Room). Toolchain: Kotlin **2.2.10** ·
> Compose BOM **2026.02.01** · Gradle **9.x** · minSdk **24** / target **36** · Java **11**.

### 👥 Team & contributions
Each app has a **lead developer**, and every member committed under **their own GitHub account** in the
respective module — the history reflects individual authorship.

| App | Lead developer | GitHub |
|-----|----------------|--------|
| 01 · Personal Finance | **Pablo** | [@PabloVLS](https://github.com/PabloVLS) |
| 02 · Academic Management | **Lucas** | [@LucasLubiL](https://github.com/LucasLubiL) |
| 03 · Study Cycle & Reviews | **Alexssander** | [@AlexssanderCastro](https://github.com/AlexssanderCastro) |

### 🔗 Deliverables
- 📦 **Source code & this README** — in this repository.

🎨 **Figma prototypes** (unified visual identity):

| App | Prototype |
|-----|-----------|
| 01 · 💰 Personal Finance | [Open in Figma »](https://www.figma.com/board/rMDOBViBAYdsg5gMPYEkr6/html.to.design-%E2%80%94-by-%E2%80%B9div%E2%80%BARIOTS-%E2%80%94-Import-websites-to-Figma-designs--web-html-css---Community-?node-id=1-100&t=6pcbspq3XKXozSnh-1) |
| 02 · 🎓 Academic Management | [Open in Figma »](https://www.figma.com/proto/px01DEFIFQl85yzplTeOG5/Sem-t%C3%ADtulo?node-id=5-194&t=Y8DkxCL3eWBzRTps-1) |
| 03 · 📚 Study Cycle & Reviews | [Open in Figma »](https://www.figma.com/proto/dJK9bMCCQ58IoFbVbLdgrS/Prot%C3%B3tipoAppGerenciaEstudos?node-id=1-2&p=f&t=9jUWCPqu3JS9xavn-1&scaling=min-zoom&content-scaling=fixed&page-id=0%3A1) |

---

## 🇧🇷 Português

### 🌎 Visão geral
Este repositório reúne um **ecossistema colaborativo de três aplicativos Android** escritos em **Kotlin**.
Cada integrante da equipe é **líder de um app** — responsável pela arquitetura, implementação e
transposição do design para o código — e os três compartilham **uma identidade visual unificada** (mesma
paleta, tipografia e padrões de componentes), de modo que o portfólio pareça uma única família de produtos.

Cada app é um **projeto Android Studio independente**, em sua própria subpasta, com um `README.md`
detalhado. Este documento é o **guia geral** que conecta todos eles.

### 🧩 Os três aplicativos

| # | App | Escopo | Tecnologias-chave | Módulo |
|---|-----|--------|-------------------|--------|
| 01 | 💰 **Finanças Pessoais** | Controle dinâmico de gastos mensais com teto orçamentário | Jetpack Compose · listas mutáveis · validação de inputs · saldo reativo e alertas visuais | [`financas-pessoais/`](financas-pessoais/README.md) |
| 02 | 🎓 **Gestão Acadêmica** | Rotina estudantil: eventos, provas, trabalhos e palestras | MVVM · StateFlow · **Room** · Navigation · favoritos e filtros por categoria | [`Gestao/`](Gestao/README.md) |
| 03 | 📚 **Ciclo de Estudos** | Diário de estudos com cronograma de revisões e lembretes locais | MVVM · **Room** · **AlarmManager** · DatePicker/TimePicker · notificações locais | [`CicloEstudos/`](CicloEstudos/README.md) |

> 👉 Abra o `README.md` de cada módulo para os detalhes tela a tela.

### 🎨 Identidade visual compartilhada
Os três apps consomem um tema Material 3 centralizado (`ui/theme/Color.kt`), então **nenhuma tela fixa
cores no código**. O **verde** é a cor primária e o **teal** a secundária; o **amarelo** é reservado para
alertas e o **vermelho** para erros / itens negativos — com variações completas para **tema claro e escuro**.

| Papel | Hex | | Papel | Hex |
|-------|-----|---|-------|-----|
| Verde primário | `#2E7D32` | | Fundo (claro) | `#F6F8F6` |
| Verde escuro | `#1B5E20` | | Superfície (claro) | `#FFFFFF` |
| Verde claro | `#A5D6A7` | | Amarelo alerta | `#F9A825` |
| Teal secundário | `#00796B` | | Vermelho erro | `#C62828` |

### 🏗️ Arquitetura e padrões
- **Jetpack Compose + Material 3** para uma UI totalmente declarativa em todos os apps.
- **MVVM** nos apps orientados a dados (02 e 03): `ViewModel` expondo um `UiState` imutável via
  `StateFlow`, coletado com `collectAsStateWithLifecycle()`. O App 01 usa `ViewModel` com estado reativo
  do Compose (`mutableStateListOf` / `derivedStateOf`).
- **Room** para persistência local onde há armazenamento (Apps 02 e 03), processado por **KSP**.
- **Cálculos e validação ficam no ViewModel/Repository — nunca na UI.**
- **Validação de campos** obrigatória (vazios / formatos inválidos) com mensagens de erro no próprio campo.
- Código organizado em **módulos/pacotes claros**, um projeto por app.

### 🗂️ Estrutura do repositório
```
ProjetoMobileIntegrado/
├─ financas-pessoais/   # App 01 — Finanças Pessoais     (com.equipe.financas)
├─ Gestao/              # App 02 — Gestão Acadêmica       (com.atividadeum.appgestaoacademica)
└─ CicloEstudos/        # App 03 — Ciclo de Estudos       (com.example.cicloestudos)
```
Cada pasta é um **projeto Gradle independente** (com seu próprio `settings.gradle.kts` e `gradlew`).

### ▶️ Como executar
> Abra **cada app individualmente** — aponte o Android Studio para a **pasta do módulo**, não para a raiz do repositório.

1. Instale o **Android Studio** (2025 / Narwhal ou mais recente) com **JDK 21** (incluso) e a plataforma SDK **API 36**.
2. `File → Open` e selecione a pasta do módulo desejado (`financas-pessoais`, `Gestao` ou `CicloEstudos`).
3. Aguarde o **Gradle Sync** baixar as dependências.
4. Selecione um emulador ou dispositivo com **API 24+** e clique em **Run ▶**.
5. No App 03, conceda a permissão de **notificações** no primeiro uso (Android 13+).

**Linha de comando** (dentro da pasta de um módulo):
```bash
./gradlew :app:assembleDebug   # gera o APK de debug
./gradlew :app:installDebug    # instala em um dispositivo/emulador conectado
```
> **Nota AGP 9:** os projetos usam AGP 9 com **Kotlin embutido**, então o `gradle.properties` define
> `android.disallowKotlinSourceSets=false` (necessário para KSP/Room). Toolchain: Kotlin **2.2.10** ·
> Compose BOM **2026.02.01** · Gradle **9.x** · minSdk **24** / target **36** · Java **11**.

### 👥 Equipe e contribuições
Cada app tem um **líder de desenvolvimento**, e cada integrante fez commits na **própria conta do GitHub**
no respectivo módulo — o histórico reflete a autoria individual.

| App | Líder de desenvolvimento | GitHub |
|-----|--------------------------|--------|
| 01 · Finanças Pessoais | **Pablo** | [@PabloVLS](https://github.com/PabloVLS) |
| 02 · Gestão Acadêmica | **Lucas** | [@LucasLubiL](https://github.com/LucasLubiL) |
| 03 · Ciclo de Estudos | **Alexssander** | [@AlexssanderCastro](https://github.com/AlexssanderCastro) |

### 🔗 Entregáveis
- 📦 **Código-fonte e este README** — neste repositório.

🎨 **Protótipos no Figma** (identidade visual unificada):

| App | Protótipo |
|-----|-----------|
| 01 · 💰 Finanças Pessoais | [Abrir no Figma »](https://www.figma.com/board/rMDOBViBAYdsg5gMPYEkr6/html.to.design-%E2%80%94-by-%E2%80%B9div%E2%80%BARIOTS-%E2%80%94-Import-websites-to-Figma-designs--web-html-css---Community-?node-id=1-100&t=6pcbspq3XKXozSnh-1) |
| 02 · 🎓 Gestão Acadêmica | [Abrir no Figma »](https://www.figma.com/proto/px01DEFIFQl85yzplTeOG5/Sem-t%C3%ADtulo?node-id=5-194&t=Y8DkxCL3eWBzRTps-1) |
| 03 · 📚 Ciclo de Estudos | [Abrir no Figma »](https://www.figma.com/proto/dJK9bMCCQ58IoFbVbLdgrS/Prot%C3%B3tipoAppGerenciaEstudos?node-id=1-2&p=f&t=9jUWCPqu3JS9xavn-1&scaling=min-zoom&content-scaling=fixed&page-id=0%3A1) |

---

<div align="center">
<sub>Kotlin · Jetpack Compose · Material 3 · MVVM · Room · AlarmManager · Navigation Compose · KSP</sub><br/>
<sub><b>Projeto Integrado de Desenvolvimento Mobile</b> — Finanças Pessoais · Gestão Acadêmica · Ciclo de Estudos</sub>
</div>
