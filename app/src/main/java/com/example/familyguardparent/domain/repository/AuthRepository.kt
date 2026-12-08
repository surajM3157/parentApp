package com.example.familyguardparent.domain.repository

import com.example.familyguardparent.data.modal.authModal.UserModel

interface AuthRepository {
    suspend fun loginWithGoogle(idToken: String): Result<UserModel>
}