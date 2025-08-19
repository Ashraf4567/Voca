package com.example.voca

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.voca.feature.auth.data.model.AuthState
import com.example.voca.feature.auth.domain.AuthRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SplashViewModel(
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState?>(AuthState.Loading)
    val authState: StateFlow<AuthState?> = _authState.asStateFlow()
        .onStart {
            checkAuthenticationStatus()
        }.stateIn(
            scope = viewModelScope,
            started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
            initialValue = AuthState.Loading
        )


    private fun checkAuthenticationStatus() {
        viewModelScope.launch(Dispatchers.IO) {
            authRepository.checkAuthenticationStatus()
            val isAuth = authRepository.checkAuthenticationStatus()
            if (isAuth) {
                _authState.update {
                    AuthState.Authenticated
                }
            } else {
                _authState.update {
                    AuthState.Unauthenticated
                }
            }
        }
    }
}
