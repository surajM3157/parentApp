package com.example.familyguardparent.ui.homeModal.activity

import android.content.Intent
import android.util.Log
import android.widget.Toast
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialException
import androidx.credentials.exceptions.NoCredentialException
import androidx.lifecycle.lifecycleScope
import com.example.familyguardparent.R
import com.example.familyguardparent.baseBind.BaseBindActivity
import com.example.familyguardparent.databinding.ActivitySignInBinding
import com.example.familyguardparent.ui.mainModal.activity.MainActivity
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.launch

class SignInActivity : BaseBindActivity<ActivitySignInBinding>() {

    private lateinit var auth: FirebaseAuth
    private lateinit var credentialManager: CredentialManager

    override fun getViewBinding() =
        ActivitySignInBinding.inflate(layoutInflater)

    override fun initView() {
        auth = FirebaseAuth.getInstance()
        credentialManager = CredentialManager.create(this)

        onClickSetup()
    }

    private fun onClickSetup() {

        binding.cardGoogleSignIn.setOnClickListener {
            selectGoogleCard()
            googleSignIn()
        }

        binding.cardEmailSignIn.setOnClickListener {

            selectEmailCard()

            // Navigate to Email Sign In screen
            // startActivity(Intent(this, EmailSignInActivity::class.java))
        }
    }

    // Google Card Selected
    private fun selectGoogleCard() {
        binding.cardGoogleSignIn.setBackgroundResource(
            R.drawable.bg_signin_selected
        )

        binding.cardEmailSignIn.setBackgroundResource(
            R.drawable.bg_signin_unselected
        )
    }

    // Email Card Selected
    private fun selectEmailCard() {
        binding.cardEmailSignIn.setBackgroundResource(
            R.drawable.bg_signin_selected
        )

        binding.cardGoogleSignIn.setBackgroundResource(
            R.drawable.bg_signin_unselected
        )
    }

    // Google Sign In
    private fun googleSignIn() {
        val googleIdOption = GetGoogleIdOption.Builder()
            .setServerClientId(getString(R.string.default_web_client_id))
            .setFilterByAuthorizedAccounts(false)
            .setAutoSelectEnabled(false)
            .build()

        val signInWithGoogleOption = GetSignInWithGoogleOption.Builder(
            serverClientId = getString(R.string.default_web_client_id)
        ).build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .addCredentialOption(signInWithGoogleOption)
            .build()

        lifecycleScope.launch {
            try {
                val result = credentialManager.getCredential(
                    context = this@SignInActivity,
                    request = request
                )

                handleGoogleSignIn(result.credential)

            } catch (e: NoCredentialException) {
                Log.d("GoogleSignIn", "No credentials available via primary request, trying fallback", e)
                trySignInWithGoogleFallback()
            } catch (e: GetCredentialCancellationException) {
                if (e.message?.contains("16") == true || e.message?.contains("reauth", ignoreCase = true) == true) {
                    Log.d("GoogleSignIn", "Account reauth failed, trying fallback", e)
                    trySignInWithGoogleFallback()
                } else {
                    Log.d("GoogleSignIn", "Google sign in cancelled by user", e)
                }
            } catch (e: GetCredentialException) {
                Log.e("GoogleSignIn", "Google Sign In Failed", e)

                Toast.makeText(
                    this@SignInActivity,
                    e.localizedMessage ?: "Google sign in failed",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private suspend fun trySignInWithGoogleFallback() {
        val signInWithGoogleOption = GetSignInWithGoogleOption.Builder(
            serverClientId = getString(R.string.default_web_client_id)
        ).build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(signInWithGoogleOption)
            .build()

        try {
            val result = credentialManager.getCredential(
                context = this@SignInActivity,
                request = request
            )

            handleGoogleSignIn(result.credential)

        } catch (e: NoCredentialException) {
            Log.e("GoogleSignIn", "No credentials available on device", e)
            Toast.makeText(
                this@SignInActivity,
                "No Google account available. Please add a Google account on your device.",
                Toast.LENGTH_LONG
            ).show()
        } catch (e: GetCredentialCancellationException) {
            Log.d("GoogleSignIn", "Google sign in cancelled by user", e)
        } catch (e: GetCredentialException) {
            Log.e("GoogleSignIn", "Google Sign In Failed", e)

            Toast.makeText(
                this@SignInActivity,
                e.localizedMessage ?: "Google sign in failed",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // Handle Google Credential
    private fun handleGoogleSignIn(
        credential: androidx.credentials.Credential
    ) {

        if (
            credential is CustomCredential &&
            credential.type ==
            GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
        ) {

            val googleCredential =
                GoogleIdTokenCredential.createFrom(credential.data)

            firebaseAuthWithGoogle(googleCredential.idToken)

        } else {

            Toast.makeText(
                this,
                "Invalid Google Credential",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // Firebase Authentication
    private fun firebaseAuthWithGoogle(idToken: String) {

        val firebaseCredential =
            GoogleAuthProvider.getCredential(idToken, null)

        auth.signInWithCredential(firebaseCredential)
            .addOnCompleteListener(this) { task ->

                if (task.isSuccessful) {

                    val user = auth.currentUser

                    Log.d("GoogleSignIn", "Name: ${user?.displayName}")
                    Log.d("GoogleSignIn", "Email: ${user?.email}")
                    Log.d("GoogleSignIn", "UID: ${user?.uid}")

                    Toast.makeText(
                        this,
                        "Sign In Successful",
                        Toast.LENGTH_SHORT
                    ).show()

                    navigateToHome()

                } else {

                    Log.e(
                        "GoogleSignIn",
                        "Firebase Authentication Failed",
                        task.exception
                    )

                    Toast.makeText(
                        this,
                        task.exception?.localizedMessage
                            ?: "Authentication failed",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    // Navigate Home
    private fun navigateToHome() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
