package com.example.familyguardparent.ui.onBoardingModal.viewModal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.familyguardparent.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.fold

@HiltViewModel
class SignInViewModel @Inject constructor(private val repository: AuthRepository) : ViewModel() {

    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState
    fun loginWithGoogle(idToken: String) {

        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            val result = repository.loginWithGoogle(idToken)
            _loginState.value = result.fold(
                onSuccess = { user ->
                    LoginState.Success(user)
                },

                onFailure = { error ->
                    LoginState.Error(
                        error.message ?: "Login failed"
                    )
                }
            )
        }
    }
}