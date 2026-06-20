# App 01 — Gestão de Finanças Pessoais 💰

Aplicativo Android para **controle dinâmico de gastos mensais e teto orçamentário**, desenvolvido em **Kotlin com Jetpack Compose**.

Este módulo faz parte do **Projeto Integrado de Desenvolvimento Mobile** (ecossistema de 3 apps do trio). Aqui está o **App 01**, sob responsabilidade do líder de desenvolvimento deste subprojeto.

---

## 📲 Funcionalidades

- **Cadastro de despesas** (nome e valor) com **validação de campos**:
  - nome não pode ficar vazio;
  - valor precisa ser um número válido e maior que zero;
  - aceita os formatos `150,00` (brasileiro) e `150.00`.
- **Cálculo automático do total consumido** em tempo real.
- **Saldo restante** atualizado instantaneamente (`teto − total`).
- **Teto orçamentário editável** pelo usuário (botão "Editar teto").
- **Alertas visuais** que mudam de cor conforme o consumo do orçamento:
  - 🟢 **Verde** — gastos sob controle (abaixo de 80%);
  - 🟡 **Amarelo** — atenção (entre 80% e 100%);
  - 🔴 **Vermelho** — orçamento estourado (acima de 100%, saldo negativo).
- **Barra de progresso** do orçamento e **lista rolável** de despesas, com opção de **excluir** uma despesa ou **limpar tudo**.

---

## 🏗️ Arquitetura e Tecnologias

| Item | Detalhe |
|------|---------|
| Linguagem | Kotlin |
| UI | Jetpack Compose (Material 3) |
| Padrão | UI declarativa + `ViewModel` (separação entre estado/regra de negócio e interface) |
| Estado | `mutableStateListOf` (lista mutável observável) e `derivedStateOf` (cálculos reativos) |
| Validação | Centralizada no `FinancasViewModel`, retornando mensagens por campo |

### Organização do código (`app/src/main/java/com/equipe/financas/`)

```
MainActivity.kt              → Activity única; aplica o tema e carrega a tela
model/
  Despesa.kt                 → Modelo de dados (id, nome, valor)
ui/
  FinancasViewModel.kt       → Regra de negócio: lista, cálculos e validação
  FinancasScreen.kt          → Tela em Compose (formulário, resumo, lista)
  theme/                     → Paleta, tipografia e tema (identidade visual)
```

> **Conceitos da disciplina atendidos:** Jetpack Compose, manipulação de listas
> estáticas/mutáveis, validação de inputs, cálculo de totais e exibição reativa do saldo.

---

## ▶️ Como executar (passo a passo)

### Pré-requisitos
- **Android Studio** (versão Narwhal / 2025 ou mais recente).
- **JDK 21** (já incluso no Android Studio — JBR).
- **Android SDK** com a **plataforma API 36** instalada.

### Passos
1. **Clone / abra o projeto**
   - No Android Studio: `File > Open` e selecione a pasta deste módulo (`Gestão Finanças Pessoais`).
2. **Configure o SDK** (se necessário)
   - O arquivo `local.properties` aponta para o SDK. Se o caminho na sua máquina for diferente, ajuste a linha:
     ```
     sdk.dir=C:\\Users\\SEU_USUARIO\\AppData\\Local\\Android\\Sdk
     ```
3. **Sincronize o Gradle**
   - O Android Studio fará o *Gradle Sync* automaticamente. Aguarde o download das dependências.
4. **Rode o app**
   - Selecione um **emulador** (API 24+) ou um **dispositivo físico** e clique em **Run ▶ (Shift+F10)**.

### Build pela linha de comando (opcional)
```bash
# Gerar o APK de debug
./gradlew assembleDebug

# Instalar em um dispositivo/emulador conectado
./gradlew installDebug
```
O APK é gerado em `app/build/outputs/apk/debug/app-debug.apk`.

> ⚠️ **Observação sobre o caminho:** a pasta contém acentos ("Gestão Finanças").
> Isso já está tratado com `android.overridePathCheck=true` no `gradle.properties`.
> Se ocorrer qualquer erro de build no Windows relacionado ao caminho, mova o
> projeto para uma pasta **sem acentos e sem espaços** (ex.: `C:\dev\financas`).

---

## ⚙️ Versões utilizadas

- Android Gradle Plugin **9.0.0**
- Gradle **9.4.1**
- Kotlin **2.2.10** (suporte embutido do AGP 9) + Compose Compiler **2.2.10**
- Compose BOM **2026.02.01**
- `compileSdk` / `targetSdk` **36** · `minSdk` **24**
