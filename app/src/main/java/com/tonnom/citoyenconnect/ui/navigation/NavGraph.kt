package com.tonnom.citoyenconnect.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tonnom.citoyenconnect.ui.admin.AdminIncidentListScreen
import com.tonnom.citoyenconnect.ui.admin.AdminLoginScreen
import com.tonnom.citoyenconnect.ui.admin.CategoryManagementScreen
import com.tonnom.citoyenconnect.ui.admin.MapDashboardScreen
import com.tonnom.citoyenconnect.ui.admin.StatsScreen
import com.tonnom.citoyenconnect.ui.auth.HomeScreen
import com.tonnom.citoyenconnect.ui.auth.LoginScreen
import com.tonnom.citoyenconnect.ui.auth.RegisterScreen
import com.tonnom.citoyenconnect.ui.citoyen.IncidentListScreen
import com.tonnom.citoyenconnect.ui.citoyen.ReportIncidentScreen

object Routes {
    const val HOME = "home"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val REPORT = "report/{userId}"
    const val MY_INCIDENTS = "my_incidents/{userId}"
    const val ADMIN_LOGIN = "admin_login"
    const val ADMIN = "admin"
    const val MAP_DASHBOARD = "map_dashboard"
    const val CATEGORIES = "categories"
    const val STATS = "stats"

    fun report(userId: String) = "report/$userId"
    fun myIncidents(userId: String) = "my_incidents/$userId"
}

@Composable
fun CitoyenConnectNavGraph(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Routes.HOME) {

        composable(Routes.HOME) {
            HomeScreen(
                onNavigateToCitoyen = { navController.navigate(Routes.LOGIN) },
                onNavigateToAdmin = { navController.navigate(Routes.ADMIN_LOGIN) }
            )
        }

        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = { userId ->
                    navController.navigate(Routes.report(userId))
                },
                onNavigateToRegister = { navController.navigate(Routes.REGISTER) }
            )
        }

        composable(Routes.REGISTER) {
            RegisterScreen(
                onRegisterSuccess = { userId ->
                    navController.navigate(Routes.report(userId))
                },
                onNavigateToLogin = { navController.popBackStack() }
            )
        }

        composable(Routes.REPORT) { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: ""
            ReportIncidentScreen(
                userId = userId,
                onNavigateToHistory = { navController.navigate(Routes.myIncidents(userId)) }
            )
        }

        composable(Routes.MY_INCIDENTS) { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: ""
            IncidentListScreen(userId = userId)
        }

        composable(Routes.ADMIN_LOGIN) {
            AdminLoginScreen(
                onAdminLoginSuccess = {
                    navController.navigate(Routes.ADMIN) {
                        popUpTo(Routes.HOME)
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.ADMIN) {
            AdminIncidentListScreen(
                onNavigateToMap = { navController.navigate(Routes.MAP_DASHBOARD) },
                onNavigateToCategories = { navController.navigate(Routes.CATEGORIES) },
                onNavigateToStats = { navController.navigate(Routes.STATS) }
            )
        }

        composable(Routes.MAP_DASHBOARD) {
            MapDashboardScreen()
        }

        composable(Routes.CATEGORIES) {
            CategoryManagementScreen()
        }

        composable(Routes.STATS) {
            StatsScreen()
        }
    }
}