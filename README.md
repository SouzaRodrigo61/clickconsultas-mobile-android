# ClickConsultas Mobile Android

<div align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" alt="ClickConsultas Logo" width="120"/>
  
  [![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-purple.svg)](https://kotlinlang.org)
  [![Jetpack Compose](https://img.shields.io/badge/Compose-2024.09.00-blue.svg)](https://developer.android.com/jetpack/compose)
  [![Orbit MVI](https://img.shields.io/badge/Orbit%20MVI-6.0.0-red.svg)](https://github.com/orbit-mvi/orbit-mvi)
  [![Android](https://img.shields.io/badge/Android-28+-lightgrey.svg)](https://developer.android.com)
  [![Koin](https://img.shields.io/badge/Koin-3.5.3-green.svg)](https://insert-koin.io)
</div>

## 📱 Sobre o Projeto

O **ClickConsultas Mobile Android** é um aplicativo nativo desenvolvido em Kotlin com Jetpack Compose que permite aos usuários encontrar, agendar e gerenciar consultas médicas. O app oferece uma plataforma completa para conectar pacientes com profissionais de saúde, facilitando o processo de agendamento e acompanhamento de compromissos médicos.

## ✨ Funcionalidades Principais

### 🔐 Autenticação e Cadastro
- **Tela de Boas-vindas** - Introdução ao app
- **Login** - Acesso para usuários cadastrados
- **Cadastro completo** - Processo de registro com validação de identidade
- **Recuperação de senha** - Fluxo de redefinição de credenciais
- **Verificação de identidade** - Validação de CPF e dados pessoais

### 🏠 Tela Principal (Home)
- **Dashboard personalizado** - Visão geral dos compromissos
- **Especialidades médicas** - Lista de categorias disponíveis
- **Localização** - Seleção de cidade/estado
- **Notificações** - Sistema de alertas para consultas

### 🔍 Busca e Agendamento
- **Busca por especialidade** - Filtros por área médica
- **Busca por problemas de saúde** - Categorização por sintomas
- **Busca por localidade** - Encontre médicos próximos
- **Perfil do médico** - Informações detalhadas dos profissionais
- **Seleção de data e horário** - Calendário interativo
- **Múltiplos endereços** - Diferentes locais de atendimento

### 📅 Gestão de Compromissos
- **Lista de compromissos** - Próximas consultas agendadas
- **Histórico de consultas** - Compromissos concluídos
- **Resumo de consulta** - Detalhes do agendamento
- **Solicitação de alteração** - Remarcação de horários

### 👤 Perfil do Usuário
- **Dados pessoais** - Nome, telefone, email, CPF
- **Informações demográficas** - Gênero, data de nascimento, cidade
- **Configurações da conta** - Gerenciamento de perfil

### 💳 Pagamento
- **Formas de pagamento** - Múltiplas opções disponíveis
- **Convênios médicos** - Integração com planos de saúde
- **Termos e condições** - Aceitação de políticas

## 🏗️ Arquitetura

### Tecnologias Principais
- **Jetpack Compose**: Framework declarativo do Google para construção de interfaces
- **Orbit MVI**: Biblioteca para implementação do padrão MVI com fluxo de dados unidirecional
- **Kotlin**: Lógica de negócio implementada em Kotlin puro
- **Koin**: Biblioteca de injeção de dependências
- **Room**: Persistência local de dados
- **Retrofit**: Cliente HTTP para APIs REST

### Estrutura do Projeto
```
clickconsultas-mobile-android/
├── app/                           # Aplicação principal
│   ├── src/main/java/io/clickconsultas/clickconsultasmobileandroid/
│   │   ├── core/                  # Módulo compartilhado
│   │   │   ├── di/               # Injeção de dependências
│   │   │   ├── network/          # Configuração de rede
│   │   │   ├── database/         # Configuração do banco
│   │   │   └── utils/            # Utilitários
│   │   ├── features/             # Features do app
│   │   │   ├── auth/             # Autenticação
│   │   │   ├── home/             # Tela principal
│   │   │   ├── search/           # Busca de médicos
│   │   │   ├── booking/          # Agendamento
│   │   │   ├── appointments/     # Compromissos
│   │   │   ├── profile/          # Perfil do usuário
│   │   │   └── payment/          # Pagamento
│   │   ├── navigation/           # Navegação centralizada
│   │   └── ui/theme/             # Temas e estilos
│   └── src/main/res/             # Recursos (assets, strings, etc.)
├── gradle/                       # Configurações Gradle
├── build.gradle.kts              # Build principal
└── README.md                     # Este arquivo
```

## 🚀 Instalação e Configuração

### Pré-requisitos
- **Android Studio Hedgehog | 2023.1.1+**
- **Android SDK 35**
- **Kotlin 2.0.21+**
- **JDK 11+**

### Configuração do Projeto
```bash
# Clone o repositório
git clone https://github.com/your-org/clickconsultas-mobile-android.git
cd clickconsultas-mobile-android

# Abra o projeto no Android Studio
# Ou execute via linha de comando
./gradlew build
```

### Executando o Projeto
1. Abra o projeto no Android Studio
2. Sincronize o projeto (Sync Project with Gradle Files)
3. Conecte um dispositivo Android ou inicie um emulador
4. Pressione `Shift + F10` para executar

### Executando via Gradle
```bash
# Build do projeto
./gradlew build

# Instalar no dispositivo
./gradlew installDebug

# Executar testes
./gradlew test
```

## 🧪 Testes

### Executando Testes
```bash
# Testes unitários
./gradlew test

# Testes de instrumentação
./gradlew connectedAndroidTest

# Todos os testes
./gradlew check
```

### Cobertura de Testes
- Testes unitários para ViewModels MVI
- Testes de UI para Composable Functions
- Testes de integração para APIs
- Testes de navegação

## 📱 Funcionalidades Técnicas

### Sistema de Autenticação
- JWT Token com refresh automático
- Persistência de sessão com DataStore
- Validação de identidade com CPF

### Notificações Push
- Configuração automática de permissões
- Canais personalizados para Android
- Integração com FCM

### Geolocalização
- Detecção automática de localização
- Busca por proximidade
- Armazenamento local de preferências

### Offline Support
- Verificação de conectividade
- Cache de dados essenciais com Room
- Sincronização quando online

## 🏗️ Desenvolvimento

### Padrões de Código
- **Jetpack Compose**: Interface declarativa
- **Orbit MVI**: Arquitetura unidirecional
- **Clean Architecture**: Separação de responsabilidades
- **SOLID**: Princípios de design

### Estrutura de Features
Cada feature segue o padrão MVI:
```
FeatureName/
├── di/
│   └── FeatureModule.kt          # Módulo de injeção
├── domain/
│   ├── model/
│   │   └── FeatureModel.kt       # Modelos de domínio
│   └── usecase/
│       └── FeatureUseCase.kt     # Casos de uso
├── ui/
│   ├── FeatureScreen.kt          # Tela principal
│   ├── FeatureViewModel.kt       # ViewModel MVI
│   └── components/               # Componentes específicos
└── data/
    ├── repository/
    │   └── FeatureRepository.kt  # Repositório
    └── source/
        ├── remote/
        │   └── FeatureApi.kt     # API remota
        └── local/
            └── FeatureDao.kt     # DAO local
```

### Navegação
- **Compose Navigation**: Utilizando `NavHost` e `NavController`
- **Type-safe Navigation**: Rotas definidas com sealed classes
- **Deep Links**: Navegação por URL
- **Bottom Navigation**: Navegação por abas

### Fluxo de Dados MVI
```
User Intent → ViewModel → Reducer → State Update → UI Update
                      ↓
                    Effect
```

## 🤝 Contribuição

### Fluxo de Desenvolvimento
1. **Fork** o repositório
2. **Crie** uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. **Commit** suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. **Push** para a branch (`git push origin feature/AmazingFeature`)
5. **Abra** um Pull Request

### Padrões de Commit
```
feat: adiciona nova funcionalidade
fix: corrige bug
docs: atualiza documentação
style: formatação de código
refactor: refatoração de código
test: adiciona ou corrige testes
chore: tarefas de manutenção
```

### Code Review
- Todos os PRs devem passar por review
- Testes devem estar passando
- Código deve seguir os padrões estabelecidos
- Documentação deve estar atualizada

## 📄 Licença

Este projeto está licenciado sob a Licença MIT - veja o arquivo [LICENSE](LICENSE) para detalhes.

## 📞 Suporte

- **Email**: suporte@clickconsultas.com
- **Documentação**: [memory-bank/](memory-bank/)
- **Issues**: [GitHub Issues](https://github.com/your-org/clickconsultas-mobile-android/issues)

---

**ClickConsultas** - Conectando você aos melhores profissionais de saúde. 🏥

<div align="center">
  <sub>Desenvolvido com ❤️ pela equipe ClickConsultas</sub>
</div>
