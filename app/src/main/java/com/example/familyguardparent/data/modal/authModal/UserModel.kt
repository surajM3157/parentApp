package com.example.familyguardparent.data.modal.authModal

data class UserModel(
    val uid: String = "",
    val name: String? = null,
    val email: String? = null,
    val photoUrl: String? = null,
    val phoneNumber: String? = null,
    val isEmailVerified: Boolean = false,
    val providerId: String? = null
)