# Project Plan

Adicionar timer personalizado, corrigir ícone de configurações cortado e reativar cores dinâmicas no app Tomo.

## Project Brief

# Atualização do Tomo: Configurações e UI

O objetivo é aprimorar o app Tomo com personalização e correções de layout.

## Requisitos
- **Cores Dinâmicas**: Reativar `dynamicColor = true` para que o app siga o tema do sistema.
- **Configurações de Timer**: Permitir que o usuário configure durações personalizadas (Foco, Pausa Curta, Pausa Longa).
- **Correção de UI**: Corrigir o ícone de engrenagem (configurações) que está sendo cortado e torná-lo funcional (abrir diálogo de configuração).
- **Persistência**: Salvar as durações personalizadas usando DataStore.

## Tech Stack
- Jetpack Compose (Material 3)
- DataStore (para persistência das configurações)
- ViewModel & StateFlow

## Implementation Steps
**Total Duration:** 7m 26s

### Task_1_Setup_Theme_And_Core_Logic: Configure the Material 3 theme with a vibrant tomato-red color scheme, enable Edge-to-Edge display, and implement the TimerViewModel to handle the Pomodoro logic (Focus, Short Break, Long Break) using StateFlow and Coroutines.
- **Status:** COMPLETED
- **Updates:** I have successfully configured the Material 3 theme with a vibrant tomato-red color scheme, enabled Edge-to-Edge display, and implemented the `TimerViewModel` with the core Pomodoro logic.

### Task_2_Implement_Main_UI_Components: Create the Jetpack Compose UI including the Segmented Button for interval switching, the central countdown timer text, the circular progress bar, and playback controls (Play/Pause, Reset).
- **Status:** COMPLETED
- **Updates:** I have successfully implemented the main timer screen UI for the Tomo application.

### Task_3_Alerts_And_Assets: Implement completion alerts (Snackbar and system notification sound) and create an adaptive app icon matching the Tomo aesthetic.
- **Status:** COMPLETED
- **Updates:** I have successfully implemented the session completion alerts and created a custom adaptive app icon for the Tomo application.

### Task_4_Run_And_Verify: Perform a final execution of the app to verify stability, feature completeness, and UI fidelity.
- **Status:** COMPLETED
- **Updates:** I have successfully verified the Tomo application. The application is stable, functionally complete, and strictly adheres to the Material 3 design requirements and the provided UI design.

### Task_5_Implement_Settings_And_Persistence: Implement custom timer durations for Focus and Breaks using DataStore for persistence. Fix the gear icon layout issue and implement a settings dialog to allow users to customize these intervals.
- **Status:** COMPLETED
- **Updates:** I have successfully implemented the custom timer settings and persistence for the Tomo application.

### Key Actions Taken:
- **Persistence with DataStore**:
    - Created `SettingsRepository.kt` which uses `DataStore<Preferences>` to persist focus and break durations across app restarts.
- **ViewModel Update**:
    - Enhanced `TimerViewModel` to integrate with `SettingsRepository`. It now loads and reactively updates durations when settings change.
    - Implemented a `ViewModelProvider.Factory` to handle dependency injection of the repository.
- **Settings Dialog**:
    - Created `SettingsDialog.kt`, a Material 3 `AlertDialog` that allows users to input custom numeric values for Focus, Short Break, and Long Break durations.
- **UI Improvements & Fixes**:
    - **Gear Icon**: Fixed the layout issue in `MainScreen.kt` by replacing the manual `Row` with a proper Material 3 `TopAppBar`. This ensures the settings icon is correctly positioned, accessible, and not clipped by system bars.
    - **Cores Dinâmicas**: Updated `MainActivity.kt` to enable `dynamicColor = true`, ensuring the app adapts to the system theme while retaining its core aesthetic.
- **Clean Implementation**:
    - Removed all remaining boilerplate "Greeting" code from `MainActivity.kt` and properly structured the `setContent` block to provide the necessary dependencies to the UI.

### Summary of Changes:
- **New Files**: `SettingsRepository.kt`, `SettingsDialog.kt`.
- **Modified Files**: `TimerViewModel.kt`, `MainScreen.kt`, `MainActivity.kt`.
- **Functionality**: Users can now customize their productivity intervals, and these choices are saved automatically.

The Tomo app is now functionally complete, following Material 3 guidelines and providing a robust user experience with persistent customization.
- **Acceptance Criteria:**
  - Custom durations are correctly saved and loaded via DataStore
  - Settings dialog is functional and opens via the gear icon
  - Gear icon is fully visible and not clipped
  - Timer durations in the UI update when changed in settings
- **Duration:** 7m 26s

### Task_6_Dynamic_Colors_And_Final_Verify: Re-enable Dynamic Color support in the theme and perform a final run and verify of the updated application.
- **Status:** IN_PROGRESS
- **Acceptance Criteria:**
  - Dynamic colors are active in the Material 3 theme
  - App does not crash
  - Build pass
  - All existing tests pass
  - The implemented UI must match the design provided in /home/elivandro/AndroidStudioProjects/Tomo/input_images/tomo_ui_design.jpg
- **StartTime:** 2026-03-24 20:32:40 BRT

