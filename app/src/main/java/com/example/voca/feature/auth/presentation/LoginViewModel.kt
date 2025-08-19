package com.example.voca.feature.auth.presentation

import android.app.Activity
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.voca.core.domain.util.onError
import com.example.voca.core.domain.util.onSuccess
import com.example.voca.feature.auth.data.UserMapper
import com.example.voca.feature.auth.domain.GoogleSignInUseCase
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val googleSignInUseCase: GoogleSignInUseCase,
    private val userMapper: UserMapper
) : ViewModel() {

    private val _authActions = Channel<AuthActions>()
    val authActions = _authActions.receiveAsFlow()

    fun signInWithGoogle(
        activity: Activity
    ) {
        Log.d("LoginViewModel", "signInWithGoogle: Loading..")
        viewModelScope.launch {
            googleSignInUseCase(activity)
                .onSuccess {supabaseUser ->
                    val user = userMapper.mapToUser(supabaseUser)
                    _authActions.send(AuthActions.ShowSnackbar("Welcome ${user.fullName}"))
                    delay(2000)
                    _authActions.send(AuthActions.NavigateToHome)

                }.onError {
                    Log.d("LoginViewModel", "signInWithGoogle Error: ${it.message}")
                }
        }
    }
}

sealed class AuthActions{
    data object NavigateToHome: AuthActions()
    data class ShowSnackbar(val message: String): AuthActions()
}