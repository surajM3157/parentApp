package com.example.familyguardparent.ui.onBoardingModal.activity

import android.content.Intent
import android.util.Log
import androidx.activity.viewModels
import androidx.credentials.Credential
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialException
import androidx.credentials.exceptions.NoCredentialException
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.familyguardparent.R
import com.example.familyguardparent.baseBind.BaseBindActivity
import com.example.familyguardparent.databinding.ActivitySignInBinding
import com.example.familyguardparent.ui.mainModal.activity.MainActivity
import com.example.familyguardparent.ui.onBoardingModal.viewModal.SignInViewModel
import com.example.familyguardparent.ui.onBoardingModal.viewModal.LoginState
import com.example.familyguardparent.utility.extension.showToast
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SignInActivity : BaseBindActivity<ActivitySignInBinding>() {

    private lateinit var credentialManager: CredentialManager

    private val viewModel: SignInViewModel by viewModels()
    override fun getViewBinding() = ActivitySignInBinding.inflate(layoutInflater)
    override fun initView() {

        credentialManager = CredentialManager.create(this)
        onClickSetup()
        observeLoginState()
    }

    private fun onClickSetup() {
        binding.cardGoogleSignIn.setOnClickListener {
            selectGoogleCard()
            googleSignIn()
        }

        binding.cardEmailSignIn.setOnClickListener {
            selectEmailCard()
            // startActivity(Intent(this, EmailSignInActivity::class.java))
        }
    }

    private fun selectGoogleCard() {
        binding.cardGoogleSignIn.setBackgroundResource(R.drawable.bg_signin_selected)
        binding.cardEmailSignIn.setBackgroundResource(R.drawable.bg_signin_unselected)
    }

    // Email Card Selected
    private fun selectEmailCard() {
        binding.cardEmailSignIn.setBackgroundResource(R.drawable.bg_signin_selected)
        binding.cardGoogleSignIn.setBackgroundResource(R.drawable.bg_signin_unselected)
    }

    // Google Sign In
    private fun googleSignIn() {

        val googleIdOption = GetGoogleIdOption.Builder().setServerClientId(
            getString(R.string.default_web_client_id)
        ).setFilterByAuthorizedAccounts(false).setAutoSelectEnabled(false).build()

        val request = GetCredentialRequest.Builder().addCredentialOption(googleIdOption).build()
        lifecycleScope.launch {
            try {
                val result = credentialManager.getCredential(
                    context = this@SignInActivity, request = request
                )
                handleGoogleSignIn(result.credential)
            } catch (e: NoCredentialException) {
                trySignInWithGoogleFallback()
            } catch (e: GetCredentialCancellationException) {

                if (e.message?.contains("16") == true || e.message?.contains(
                        "reauth", ignoreCase = true
                    ) == true
                ) {
                    trySignInWithGoogleFallback()
                } else {
                    Log.d("GoogleSignIn", "User cancelled Google sign-in")
                }
            } catch (e: GetCredentialException) {
                Log.e("GoogleSignIn", "Credential error", e)
                showToast("Google sign-in failed. Please try again.")
            }
        }
    }

    // Google Credential Handle
    private fun handleGoogleSignIn(credential: Credential) {
        if (credential is CustomCredential && credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
            try {
                val googleCredential = GoogleIdTokenCredential.createFrom(credential.data)
                Log.d("GoogleSignIn", "Google Name: ${googleCredential.displayName}")
                Log.d("GoogleSignIn", "Google Email: ${googleCredential.id}")
                Log.d("GoogleSignIn", "Google Photo: ${googleCredential.profilePictureUri}")

                viewModel.loginWithGoogle(
                    googleCredential.idToken
                )
            } catch (e: Exception) {
                Log.e("GoogleSignIn", "Credential parsing failed", e)
                showToast("Unable to read Google account.")
            }
        } else {
            Log.e("GoogleSignIn", "Invalid Credential: ${credential.type}")
            showToast("Invalid Google Credential")
        }
    }

    // Google Sign In Fallback
    private suspend fun trySignInWithGoogleFallback() {
        val signInOption = GetSignInWithGoogleOption.Builder(
            serverClientId = getString(R.string.default_web_client_id)
        ).build()
        val request = GetCredentialRequest.Builder().addCredentialOption(signInOption).build()
        try {
            val result = credentialManager.getCredential(
                context = this@SignInActivity, request = request
            )
            handleGoogleSignIn(result.credential)
        } catch (e: GetCredentialCancellationException) {
            Log.w("GoogleSignIn", "Fallback sign-in cancelled", e)
        } catch (e: GetCredentialException) {
            Log.e("GoogleSignIn", "Fallback sign-in failed", e)
            showToast("Unable to sign in with Google. Please try again.")
        }
    }

    private fun observeLoginState() {

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.loginState.collect { state ->
                    when (state) {
                        is LoginState.Idle -> {
                            Log.d("GoogleSignIn", "Login Idle")
                        }

                        is LoginState.Loading -> {
                            Log.d("GoogleSignIn", "Login Loading")
                        }

                        is LoginState.Success -> {
                            val user = state.user
                            Log.d("GoogleSignIn", "========== FIREBASE USER DATA ==========")
                            Log.d("GoogleSignIn", "UID: ${user.uid}")
                            Log.d("GoogleSignIn", "Name: ${user.name}")
                            Log.d("GoogleSignIn", "Email: ${user.email}")
                            Log.d("GoogleSignIn", "Photo: ${user.photoUrl}")
                            Log.d("GoogleSignIn", "Phone: ${user.phoneNumber}")
                            Log.d("GoogleSignIn", "Email Verified: ${user.isEmailVerified}")
                            Log.d("GoogleSignIn", "Provider: ${user.providerId}")
                            Log.d("GoogleSignIn", "========================================")
                            showToast("Sign In Successful")
                            navigateToHome()
                        }

                        is LoginState.Error -> {
                            Log.e("GoogleSignIn", "Login Error: ${state.message}")
                            showToast(state.message)
                        }
                    }
                }
            }
        }
    }

    private fun navigateToHome() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
