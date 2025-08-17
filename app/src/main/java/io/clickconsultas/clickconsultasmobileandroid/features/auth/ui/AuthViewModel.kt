package io.clickconsultas.clickconsultasmobileandroid.features.auth.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.orbitmvi.orbit.Container
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.syntax.simple.intent
import org.orbitmvi.orbit.syntax.simple.postSideEffect
import org.orbitmvi.orbit.syntax.simple.reduce
import org.orbitmvi.orbit.viewmodel.container

class AuthViewModel : ViewModel(), ContainerHost<AuthState, AuthSideEffect> {
    
    override val container: Container<AuthState, AuthSideEffect> = container(AuthState())
    
    fun onEmailChanged(email: String) = intent {
        reduce { state.copy(email = email) }
    }
    
    fun onPasswordChanged(password: String) = intent {
        reduce { state.copy(password = password) }
    }
    
    fun onLoginClicked() = intent {
        reduce { state.copy(isLoading = true) }
        
        viewModelScope.launch {
            try {
                // Simulate API call
                delay(2000)
                
                // TODO: Implement actual login logic
                if (state.email.isNotEmpty() && state.password.isNotEmpty()) {
                    postSideEffect(AuthSideEffect.NavigateToHome)
                } else {
                    postSideEffect(AuthSideEffect.ShowError("Preencha todos os campos"))
                }
            } catch (e: Exception) {
                postSideEffect(AuthSideEffect.ShowError("Erro ao fazer login"))
            } finally {
                reduce { state.copy(isLoading = false) }
            }
        }
    }
    
    fun onForgotPasswordClicked() = intent {
        postSideEffect(AuthSideEffect.NavigateToForgotPassword)
    }
}

data class AuthState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false
)

sealed class AuthSideEffect {
    object NavigateToHome : AuthSideEffect()
    object NavigateToForgotPassword : AuthSideEffect()
    data class ShowError(val message: String) : AuthSideEffect()
}
