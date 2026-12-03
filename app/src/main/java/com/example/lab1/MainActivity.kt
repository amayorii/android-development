package com.example.lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import com.example.lab1.ui.screens.FriendsScreen
import com.example.lab1.ui.screens.HomeScreen1
import com.example.lab1.ui.screens.HomeScreen2
import com.example.lab1.ui.screens.HomeScreen3
import com.example.lab1.ui.screens.HomeScreen4
import com.example.lab1.ui.screens.SettingsScreen
import com.example.lab1.ui.theme.Lab1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab1Theme {
                Lab1App()
            }
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: Int,
    val route: String
) {
    HOME("Home", R.drawable.ic_home, "home"),
    FRIENDS("Friends", R.drawable.ic_friends, "friends"),
    SETTINGS("Settings", R.drawable.ic_settings, "settings"),
}

object HomeRoutes {
    const val SUB_1 = "home_1"
    const val SUB_2 = "home_2"
    const val SUB_3 = "home_3"
    const val SUB_4 = "home_4"
}

@PreviewScreenSizes
@Composable
fun Lab1App() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach { destination ->
                val isSelected = currentDestination?.hierarchy?.any { it.route == destination.route } == true
                item(
                    icon = { Icon(painterResource(destination.icon), contentDescription = destination.label) },
                    label = { Text(destination.label) },
                    selected = isSelected,
                    onClick = {
                        navController.navigate(destination.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = AppDestinations.HOME.route,
                modifier = Modifier.padding(innerPadding),
                enterTransition = { EnterTransition.None },
                exitTransition = { ExitTransition.None },
                popEnterTransition = { EnterTransition.None },
                popExitTransition = { ExitTransition.None }
            ) {
                navigation(startDestination = HomeRoutes.SUB_1, route = AppDestinations.HOME.route) {
                    composable(HomeRoutes.SUB_1) {
                        HomeScreen1(onNextClick = { navController.navigate(HomeRoutes.SUB_2) })
                    }
                    composable(HomeRoutes.SUB_2) {
                        HomeScreen2(
                            onNextClick = { navController.navigate(HomeRoutes.SUB_3) },
                            onPrevClick = { navController.popBackStack() }
                        )
                    }
                    composable(HomeRoutes.SUB_3) {
                        HomeScreen3(
                            onNextClick = { navController.navigate(HomeRoutes.SUB_4) },
                            onPrevClick = { navController.popBackStack() }
                        )
                    }
                    composable(HomeRoutes.SUB_4) {
                        HomeScreen4(onPrevClick = { navController.popBackStack() })
                    }
                }
                composable(AppDestinations.FRIENDS.route) { FriendsScreen() }
                composable(AppDestinations.SETTINGS.route) { SettingsScreen() }
            }
        }
    }
}
