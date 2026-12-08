package com.example.familyguardparent.ui.onBoardingModal.viewModal

import com.example.familyguardparent.data.modal.authModal.UserModel

sealed class LoginState {
    data object Idle : LoginState()
    data object Loading : LoginState()
    data class Success(val user: UserModel) : LoginState()
    data class Error(val message: String) : LoginState()
}