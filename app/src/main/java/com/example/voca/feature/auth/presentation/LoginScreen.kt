package com.example.voca.feature.auth.presentation

import android.annotation.SuppressLint
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarData
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.voca.core.presentation.components.VocaTextFieldAnimated
import com.example.voca.feature.auth.presentation.components.GoogleSignInButton
import com.example.voca.feature.auth.presentation.components.VocaLoginButton
import com.example.voca.ui.theme.VocaTheme
import org.koin.compose.viewmodel.koinViewModel
import kotlin.math.log

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onNavigateToHome: () -> Unit
) {
    val loginViewModel: LoginViewModel = koinViewModel()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val activity = LocalActivity.current
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit){
        loginViewModel.authActions.collect{
            when(it) {
                is AuthActions.NavigateToHome -> onNavigateToHome()
                is AuthActions.ShowSnackbar ->{
                    snackbarHostState.showSnackbar(it.message)
                }
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) {
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .imePadding()
                .padding(horizontal = 16.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.Start
        ) {
            item {
                Spacer(modifier = Modifier.height(120.dp))
            }
            item {
                Column {
                    Text(
                        text = "Let's Login",
                        style = MaterialTheme.typography.displayMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "And Record Your Voice",
                        style = MaterialTheme.typography.titleSmall.copy(
                            color = Color.Gray.copy(alpha = 0.7f)
                        ),
                    )
                }
            }
            item {
                Spacer(modifier = Modifier.height(32.dp))
            }

            item {
                VocaTextFieldAnimated(
                    onValueChange = { email = it },
                    value = email,
                    hint = "Example: johndoe@gmail.com",
                    label = "Email Address",
                    imeAction = ImeAction.Next,
                )
            }

            item {
                Column {
                    VocaTextFieldAnimated(
                        onValueChange = { password = it },
                        value = password,
                        hint = "*******",
                        label = "Password",
                        imeAction = ImeAction.Done,
                        isPassword = true,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Forgot Password?",
                        style = MaterialTheme.typography.titleSmall.copy(
                            color = MaterialTheme.colorScheme.primary
                        ),
                        textDecoration = TextDecoration.Underline,
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                VocaLoginButton {
                    // TODO: login logic
                }
            }

            item {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Or Login With",
                        style = MaterialTheme.typography.titleSmall.copy(
                            color = Color.Gray.copy(alpha = 0.7f)
                        )
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    GoogleSignInButton {
                        if (activity != null) {
                            loginViewModel.signInWithGoogle(activity)
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(32.dp)) // Bottom padding
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview () {
    VocaTheme {
        LoginScreen(
            onNavigateToHome = {}
        )
    }
}