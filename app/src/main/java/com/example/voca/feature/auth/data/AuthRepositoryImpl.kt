package com.example.voca.feature.auth.data

import android.util.Log
import com.example.voca.core.domain.util.Result
import com.example.voca.feature.auth.data.model.User
import com.example.voca.feature.auth.domain.AuthRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.Google
import io.github.jan.supabase.auth.providers.builtin.IDToken
import io.github.jan.supabase.auth.status.SessionStatus
import io.github.jan.supabase.auth.user.UserInfo
import io.github.jan.supabase.auth.user.UserSession
import io.github.jan.supabase.exceptions.RestException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AuthRepositoryImpl(
    private val supabaseClient: SupabaseClient,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : AuthRepository {

    override suspend fun signInWithGoogle(googleIdToken: String, nonce: String): Result<UserInfo> {

        return withContext(ioDispatcher) {
            try {
                supabaseClient.auth.signInWith(IDToken) {
                    idToken = googleIdToken
                    provider = Google
                }
                val supabaseUser = supabaseClient.auth.currentUserOrNull()
                if (supabaseUser != null) {
//                    supabaseClient.auth.currentSessionOrNull()
//                        ?.let { supabaseClient.auth.sessionManager.saveSession(it) }
                    Result.Success(supabaseUser)
                } else {
                    Result.Error(Exception("User not found"))
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Result.Error(e)
            }
        }

    }

    override suspend fun checkAuthenticationStatus(): Boolean {
        try {
            val currentToken = supabaseClient.auth.currentAccessTokenOrNull()
            if (currentToken != null) {
                supabaseClient.auth.refreshCurrentSession()
                return true
            } else {
                return false
            }
        } catch (e: RestException) {
            return false
        }

    }

    override fun getCurrentUser(): UserInfo? {
        return supabaseClient.auth.currentUserOrNull()
    }


    override suspend fun signOut(): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun saveUserProfile(user: User): Boolean {
        TODO("Not yet implemented")
    }

}