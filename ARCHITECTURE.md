# Arquitetura do ClickConsultas Mobile Android

## Visão Geral

O ClickConsultas Mobile Android segue uma arquitetura baseada no padrão **MVI (Model-View-Intent)** utilizando a biblioteca **Orbit MVI**, combinada com **Clean Architecture** e **Jetpack Compose** para a interface do usuário.

## Princípios Arquiteturais

### 1. Unidirecionalidade
O fluxo de dados é sempre unidirecional, seguindo o padrão MVI:
```
User Intent → ViewModel → Reducer → State Update → UI Update
                      ↓
                    Effect
```

### 2. Separação de Responsabilidades
- **UI Layer**: Responsável pela apresentação
- **Domain Layer**: Contém a lógica de negócio
- **Data Layer**: Gerencia dados locais e remotos

### 3. Injeção de Dependências
Utilizamos **Koin** para injeção de dependências, facilitando testes e modularização.

## Estrutura de Camadas

### UI Layer (Presentation)
```
features/
├── auth/
│   ├── ui/
│   │   ├── AuthScreen.kt          # Composable principal
│   │   ├── AuthViewModel.kt       # ViewModel MVI
│   │   └── components/            # Componentes específicos
│   └── di/
│       └── AuthModule.kt          # Módulo de injeção
```

### Domain Layer
```
features/
├── auth/
│   ├── domain/
│   │   ├── model/
│   │   │   ├── User.kt            # Modelo de domínio
│   │   │   └── AuthCredentials.kt
│   │   └── usecase/
│   │       ├── LoginUseCase.kt    # Casos de uso
│   │       └── ValidateEmailUseCase.kt
```

### Data Layer
```
features/
├── auth/
│   ├── data/
│   │   ├── repository/
│   │   │   └── AuthRepositoryImpl.kt
│   │   └── source/
│   │       ├── remote/
│   │       │   ├── AuthApi.kt     # Interface da API
│   │       │   └── AuthRemoteDataSource.kt
│   │       └── local/
│   │           ├── AuthDao.kt     # Interface do DAO
│   │           └── AuthLocalDataSource.kt
```

## Padrão MVI com Orbit

### State
Representa o estado completo da feature:
```kotlin
data class AuthState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)
```

### Intent
Eventos que podem ocorrer na feature:
```kotlin
sealed class AuthIntent {
    data class EmailChanged(val email: String) : AuthIntent()
    data class PasswordChanged(val password: String) : AuthIntent()
    object LoginClicked : AuthIntent()
    object ForgotPasswordClicked : AuthIntent()
}
```

### Effect
Eventos únicos (side effects):
```kotlin
sealed class AuthEffect {
    object NavigateToHome : AuthEffect()
    object NavigateToForgotPassword : AuthEffect()
    data class ShowError(val message: String) : AuthEffect()
}
```

### ViewModel
```kotlin
class AuthViewModel : ViewModel(), ContainerHost<AuthState, AuthEffect> {
    override val container: Container<AuthState, AuthEffect> = container(AuthState())
    
    fun onIntent(intent: AuthIntent) = intent {
        when (intent) {
            is AuthIntent.EmailChanged -> reduce { state.copy(email = intent.email) }
            is AuthIntent.LoginClicked -> handleLogin()
        }
    }
    
    private fun handleLogin() = intent {
        reduce { state.copy(isLoading = true) }
        // Lógica de login
        postSideEffect(AuthEffect.NavigateToHome)
    }
}
```

## Navegação

### Compose Navigation
Utilizamos **Compose Navigation** com rotas type-safe:

```kotlin
sealed class Route(val path: String) {
    object Auth : Route("auth")
    object Home : Route("home")
    object DoctorDetail : Route("doctor/{doctorId}") {
        fun createRoute(doctorId: String) = "doctor/$doctorId"
    }
}
```

### NavGraph
```kotlin
@Composable
fun ClickConsultasNavGraph(navController: NavHostController) {
    NavHost(navController, Route.Auth.path) {
        composable(Route.Auth.path) {
            AuthScreen(
                onNavigateToHome = {
                    navController.navigate(Route.Home.path) {
                        popUpTo(Route.Auth.path) { inclusive = true }
                    }
                }
            )
        }
    }
}
```

## Injeção de Dependências

### Módulos Koin
```kotlin
val AuthModule = module {
    // ViewModels
    factory { AuthViewModel(get(), get()) }
    
    // Use Cases
    factory { LoginUseCase(get()) }
    factory { ValidateEmailUseCase() }
    
    // Repositories
    single<AuthRepository> { AuthRepositoryImpl(get(), get()) }
    
    // Data Sources
    single<AuthRemoteDataSource> { AuthRemoteDataSourceImpl(get()) }
    single<AuthLocalDataSource> { AuthLocalDataSourceImpl(get()) }
}
```

## Persistência de Dados

### Room Database
```kotlin
@Database(
    entities = [UserEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}
```

### DataStore
Para preferências do usuário:
```kotlin
val dataStore = context.createDataStore(name = "settings")
```

## Rede

### Retrofit + OkHttp
```kotlin
val NetworkModule = module {
    single { createOkHttpClient() }
    single { createRetrofit(get()) }
    single { get<Retrofit>().create(AuthApi::class.java) }
}
```

## Testes

### Testes Unitários
```kotlin
class AuthViewModelTest {
    @Test
    fun `when login is successful, should navigate to home`() = runTest {
        // Given
        val viewModel = AuthViewModel(mockRepository)
        
        // When
        viewModel.onIntent(AuthIntent.LoginClicked)
        
        // Then
        verify { mockRepository.login(any(), any()) }
        assertTrue(viewModel.container.stateFlow.value.isLoading)
    }
}
```

### Testes de UI
```kotlin
@Test
fun authScreen_shouldDisplayLoginForm() {
    composeTestRule.setContent {
        AuthScreen(onNavigateToHome = {})
    }
    
    composeTestRule.onNodeWithText("Entrar").assertIsDisplayed()
    composeTestRule.onNodeWithText("Email").assertIsDisplayed()
    composeTestRule.onNodeWithText("Senha").assertIsDisplayed()
}
```

## Convenções de Código

### Nomenclatura
- **Classes**: PascalCase (ex: `AuthViewModel`)
- **Funções**: camelCase (ex: `onLoginClicked`)
- **Constantes**: UPPER_SNAKE_CASE (ex: `API_BASE_URL`)
- **Pacotes**: lowercase (ex: `ui`, `domain`, `data`)

### Estrutura de Arquivos
- Um arquivo por classe
- Pacotes organizados por feature
- Componentes Compose em arquivos separados

### Comentários
- Documentar funções públicas
- Explicar lógica complexa
- Usar KDoc para APIs públicas

## Performance

### Otimizações Compose
- Usar `remember` e `derivedStateOf` adequadamente
- Evitar recomposições desnecessárias
- Utilizar `LaunchedEffect` para side effects

### Otimizações de Rede
- Cache com Room
- Paginação para listas grandes
- Compressão de imagens com Coil

## Segurança

### Armazenamento Seguro
- Usar EncryptedSharedPreferences para dados sensíveis
- Não armazenar tokens em texto plano
- Implementar biometria quando disponível

### Validação de Dados
- Validar inputs do usuário
- Sanitizar dados da API
- Implementar rate limiting

## Monitoramento

### Logging
- Usar Timber para logs estruturados
- Diferentes níveis de log por build type
- Não logar dados sensíveis

### Analytics
- Eventos de navegação
- Métricas de performance
- Comportamento do usuário

## Próximos Passos

1. Implementar features restantes seguindo o padrão estabelecido
2. Adicionar testes de integração
3. Configurar CI/CD
4. Implementar analytics e crash reporting
5. Otimizar performance e acessibilidade
