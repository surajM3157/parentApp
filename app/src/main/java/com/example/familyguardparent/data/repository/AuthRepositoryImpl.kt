package com.example.familyguardparent.data.repository

import com.example.familyguardparent.data.modal.authModal.UserModel
import com.example.familyguardparent.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.tasks.await

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) : AuthRepository {

    override suspend fun loginWithGoogle(idToken: String):Result<UserModel> {
        return try {
            val credential = GoogleAuthProvider.getCredential(
                idToken,
                null
            )

            val authResult = firebaseAuth
                .signInWithCredential(credential)
                .await()

            val user = authResult.user
                ?: throw Exception("User not found")

            val userModel = UserModel(
                uid = user.uid,
                name = user.displayName,
                email = user.email,
                photoUrl = user.photoUrl?.toString(),
                phoneNumber = user.phoneNumber,
                isEmailVerified = user.isEmailVerified,
                providerId = user.providerId
            )

            Result.success(userModel)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }
}