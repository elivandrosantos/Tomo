# Tomo

Tomo é um aplicativo de temporizador Pomodoro moderno e intuitivo para Android, desenvolvido com Kotlin e Jetpack Compose. Ele ajuda você a manter o foco e a produtividade utilizando a técnica Pomodoro.

## 🌟 Funcionalidades

- **Temporizador Pomodoro Completo**: Alternância fácil entre sessões de Foco, Pausa Curta e Pausa Longa.
- **Configurações Personalizáveis**: Ajuste as durações de cada sessão de acordo com a sua preferência.
- **Persistência de Dados**: Suas configurações de tempo são salvas automaticamente localmente utilizando o Jetpack DataStore.
- **Alertas de Conclusão**: Alertas visuais (Snackbar) e notificações sonoras do sistema ao final de cada ciclo do temporizador.
- **Design Moderno (Material Design 3)**: 
  - Suporte a Cores Dinâmicas (Dynamic Colors), adaptando-se ao tema do seu dispositivo.
  - Tela Edge-to-Edge para uma experiência mais imersiva e limpa.
  - Tema padrão vibrante em tons de vermelho (tomate).
  - Controles fluídos com barra de progresso circular, botões segmentados para troca fácil de intervalos e botões de play/pause/reset.
- **Ícone Adaptativo**: App icon customizado que suporta os padrões de design de ícones adaptativos do Android.

## 🛠️ Tecnologias Utilizadas

- **Linguagem**: [Kotlin](https://kotlinlang.org/)
- **UI Toolkit**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Design System**: [Material Design 3](https://developer.android.com/jetpack/compose/designsystems/material3)
- **Arquitetura**: Baseada no padrão MVVM (Model-View-ViewModel).
- **Gerenciamento de Estado**: Coroutines & StateFlow.
- **Persistência**: [Jetpack DataStore (Preferences)](https://developer.android.com/topic/libraries/architecture/datastore).

## 🚀 Como Executar o Projeto

1. Clone o repositório na sua máquina local.
2. Abra o projeto no **Android Studio**.
3. Aguarde o *Gradle* baixar todas as dependências e realizar o sincronismo do projeto.
4. Conecte o seu dispositivo Android fisicamente ou inicie um Emulador via AVD Manager.
5. Clique no botão de **Run** (Executar) na barra de ferramentas ou pressione `Shift + F10`.

## ⚙️ Estrutura do Código e Componentes

- `TimerViewModel`: Responsável pela lógica de contagem regressiva, controle de sessões e formatação de tempo, reativamente atualizando a IU através de `StateFlow`.
- `SettingsRepository`: Camada de dados responsável por salvar e ler de forma persistente os tempos customizados de foco e pausa usando o `DataStore`.
- `MainScreen`: Define a UI principal, exibindo em tempo real o contador, o gráfico de progresso (Circular Progress Indicator) e integrando as ações da interface.
- `SettingsDialog`: Componente de diálogo (`AlertDialog` do Material 3) para alteração customizada das metragens de tempo de cada tipo de sessão.
- `MainActivity`: Ponto de entrada que gerencia e injeta as dependências iniciais e estabelece as diretrizes de tema e `Edge-to-Edge`.

---
*Desenvolvido com o foco em entregar uma ferramenta útil e limpa para auxiliar na produtividade diária.*

## 📄 Licença

Este projeto está licenciado sob a licença MIT - veja o arquivo [LICENSE](LICENSE) para detalhes.





