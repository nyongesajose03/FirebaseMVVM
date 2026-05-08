package com.josephnyongesa.joesfirebasemvvm.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.josephnyongesa.joesfirebasemvvm.ui.theme.screens.getstarted.GetStartedScreen
import com.josephnyongesa.joesfirebasemvvm.ui.theme.screens.login.LoginScreen
import com.josephnyongesa.joesfirebasemvvm.ui.theme.screens.products.AddProductsScreen
import com.josephnyongesa.joesfirebasemvvm.ui.theme.screens.products.ViewProductsScreen
import com.josephnyongesa.joesfirebasemvvm.ui.theme.screens.signin.SignupScreen
import com.josephnyongesa.joesfirebasemvvm.ui.theme.screens.splash.SplashScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController = navController)
        }
        composable(ROUTE_GET_STARTED) {
            GetStartedScreen(navController = navController)
        }
        composable(ROUTE_LOGIN) {
            LoginScreen(navController = navController)
        }
        composable(ROUTE_SIGNUP) {
            SignupScreen(navController = navController)
        }
        composable(ROUTE_HOME) {
            AddProductsScreen(navController = navController)
        }
        composable(ROUTE_ADD_PRODUCT) {
            AddProductsScreen(navController = navController)
        }
        composable(ROUTE_VIEW_PRODUCTS) {
            ViewProductsScreen(navController = navController)
        }
    }
}