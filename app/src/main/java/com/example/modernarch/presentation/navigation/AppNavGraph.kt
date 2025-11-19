package com.example.modernarch.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.modernarch.presentation.home.HomeScreen
import com.example.modernarch.presentation.login.LoginScreen

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Home : Screen("home")
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Login.route) {
        composable(Screen.Login.route) {
            LoginScreen(onLoginSuccess = { username ->
                // navigate to home and pass username as arg in a simple way
                navController.navigate("${Screen.Home.route}/$username") {
                    popUpTo(Screen.Login.route) { inclusive = true }
                }
            })
        }
        composable("${Screen.Home.route}/{username}") { backStack ->
            val username = backStack.arguments?.getString("username") ?: "User"
            HomeScreen(username = username)
        }
    }
}
