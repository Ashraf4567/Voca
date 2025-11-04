package com.example.voca.core.presentation.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.voca.core.presentation.components.SplashScreen
import com.example.voca.feature.add_record.presentation.AddRecordScreen
import com.example.voca.feature.auth.presentation.LoginScreen
import com.example.voca.feature.home.presentation.HomeScreen

@Composable
fun VocaNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    innerPadding: PaddingValues,
    startDestination: Any
) {
    NavHost(
        modifier = modifier
            .padding(innerPadding),
        navController = navController,
        startDestination = startDestination
    ) {

        composable<HomeScreen> {
            HomeScreen()
        }
        composable<LoginScreen> {
            LoginScreen(
                onNavigateToHome = {
                    navController.navigate(HomeScreen) {
                        popUpTo(LoginScreen) { inclusive = true }
                    }
                }
            )
        }

        composable<SplashScreen> {
            SplashScreen(
                onNavigateToHome = {
                    navController.navigate(HomeScreen) {
                        popUpTo(SplashScreen) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(LoginScreen){
                        popUpTo(SplashScreen) { inclusive = true }
                    }
                }
            )
        }

        composable<AddRecordScreen> {

            AddRecordScreen()
        }
    }
}