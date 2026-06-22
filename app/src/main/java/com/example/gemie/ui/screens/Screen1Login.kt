package com.example.gemie.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import com.example.gemie.R
import com.example.gemie.ui.components.GemieButton
import com.example.gemie.ui.components.GemieTextField
import com.example.gemie.ui.components.GemieCircularImage
import com.example.gemie.ui.theme.GemieTheme
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.CustomCredential
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import android.util.Log
import android.content.Intent
import android.provider.Settings
import androidx.credentials.exceptions.NoCredentialException

/**
 * who: users who already have an account
 * what: allows users to sign in or reset their password
 * when: user opens the app and is not authenticated
 */
@Composable
fun Screen1Login(
    onLoginClick: (String, String) -> Unit,
    onGoogleSignInClick: (String) -> Unit,
    onNavigateToSignUp: () -> Unit,
    onForgotPasswordClick: (String, (Boolean, String) -> Unit) -> Unit,
    errorMessage: String? = null,
    modifier: Modifier = Modifier
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var googleErrorMessage by remember { mutableStateOf<String?>(null) }
    var resetMessage by remember { mutableStateOf<String?>(null) }
    var isResetSuccess by remember { mutableStateOf(false) }
    
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val credentialManager = remember { CredentialManager.create(context) }
    val webClientId = androidx.compose.ui.res.stringResource(R.string.default_web_client_id)

    Scaffold(modifier = modifier) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f, fill = false)
            ) {
                Spacer(modifier = Modifier.height(48.dp))
                
                GemieCircularImage(
                    size = 100.dp,
                    imageRes = R.drawable.ic_logo
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "gemie",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "find. share. earn.",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    fontWeight = FontWeight.Normal
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                GemieTextField(
                    value = email,
                    onValueChange = { email = it },
                    placeholder = "Email address"
                )

                Spacer(modifier = Modifier.height(16.dp))

                GemieTextField(
                    value = password,
                    onValueChange = { password = it },
                    placeholder = "Password",
                    visualTransformation = PasswordVisualTransformation()
                )

                Spacer(modifier = Modifier.height(12.dp))

                TextButton(
                    onClick = {
                        onForgotPasswordClick(email) { success, message ->
                            isResetSuccess = success
                            resetMessage = message
                            errorMessage?.let { /* Clear outer error message not possible directly but we ignore it */ }
                        }
                    },
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
                ) {
                    Text(
                        text = "Forgot Password?",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.DarkGray
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (errorMessage != null) {
                    Text(text = errorMessage, color = Color.Red, fontSize = 14.sp, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(8.dp))
                }
                if (googleErrorMessage != null) {
                    Text(text = googleErrorMessage!!, color = Color.Red, fontSize = 14.sp, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(8.dp))
                }
                if (resetMessage != null) {
                    Text(text = resetMessage!!, color = if (isResetSuccess) Color(0xFF4CAF50) else Color.Red, fontSize = 14.sp, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(8.dp))
                }

                GemieButton(
                    text = "Log In",
                    onClick = { onLoginClick(email, password) }
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        thickness = 1.dp,
                        color = Color.LightGray
                    )
                    Text(
                        text = "or",
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        thickness = 1.dp,
                        color = Color.LightGray
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                GemieButton(
                    text = "Continue with Google",
                    onClick = { 
                        coroutineScope.launch {
                            try {
                                // who: user
                                // what: triggers google sign in using credential manager
                                // when: continue with google button is clicked
                                val googleIdOption = GetGoogleIdOption.Builder()
                                    .setFilterByAuthorizedAccounts(false)
                                    .setServerClientId(webClientId)
                                    .setAutoSelectEnabled(true)
                                    .build()

                                val request = GetCredentialRequest.Builder()
                                    .addCredentialOption(googleIdOption)
                                    .build()

                                val result = credentialManager.getCredential(context, request)
                                val credential = result.credential
                                
                                if (credential is CustomCredential && credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                                    val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                                    onGoogleSignInClick(googleIdTokenCredential.idToken)
                                }
                            } catch (e: NoCredentialException) {
                                // who: user
                                // what: redirects to system add account screen
                                // when: no google accounts exist on device
                                googleErrorMessage = "No Google accounts found. Please add one."
                                val intent = Intent(Settings.ACTION_ADD_ACCOUNT).apply {
                                    putExtra(Settings.EXTRA_ACCOUNT_TYPES, arrayOf("com.google"))
                                }
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                googleErrorMessage = e.localizedMessage ?: "Google Sign-In Failed"
                                Log.e("Screen1Login", "Google Sign In Failed", e)
                            }
                        }
                    }
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "By signing in, you agree to our Terms & Privacy Policy.",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    fontWeight = FontWeight.Normal
                )

                Spacer(modifier = Modifier.height(16.dp))

                TextButton(onClick = onNavigateToSignUp) {
                    Text(
                        text = "Don't have an account? Sign Up",
                        color = Color.DarkGray,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 740)
@Composable
fun Screen1LoginPreview() {
    GemieTheme {
        Screen1Login(onLoginClick = { _, _ -> }, onGoogleSignInClick = {}, onNavigateToSignUp = {}, onForgotPasswordClick = { _, _ -> })
    }
}
