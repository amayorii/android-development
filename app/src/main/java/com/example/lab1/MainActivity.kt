package com.example.lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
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
                    icon = {
                        Icon(
                            painterResource(destination.icon),
                            contentDescription = destination.label
                        )
                    },
                    label = { Text(destination.label) },
                    selected = isSelected,
                    onClick = {
                        navController.navigate(destination.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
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
                modifier = Modifier.padding(innerPadding)
            ) {
                navigation(
                    startDestination = HomeRoutes.SUB_1,
                    route = AppDestinations.HOME.route
                ) {
                    composable(HomeRoutes.SUB_1) {
                        HomeScreen1(
                            onNextClick = { navController.navigate(HomeRoutes.SUB_2) }
                        )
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
                        HomeScreen4(
                            onPrevClick = { navController.popBackStack() }
                        )
                    }
                }

                composable(AppDestinations.FRIENDS.route) {
                    FriendsScreen()
                }

                composable(AppDestinations.SETTINGS.route) {
                    SettingsScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen1(
    modifier: Modifier = Modifier,
    onNextClick: () -> Unit
) {
    var homeText by rememberSaveable { mutableStateOf("this is home screen") }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = homeText,
            color = Color(Color.Cyan.value)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                homeText = "yeah welcome"
            },
            modifier = Modifier.width(200.dp).height(50.dp)
        ) {
            Text("Welcome")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onNextClick,
            modifier = Modifier.width(200.dp).height(50.dp)
        ) {
            Text("Next screen")
        }
    }
}

@Composable
fun HomeScreen2(
    modifier: Modifier = Modifier,
    onNextClick: () -> Unit,
    onPrevClick: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "first subscreen", color = Color.Magenta)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onNextClick) {
            Text("Next screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onPrevClick) {
            Text("Previous screen")
        }
    }
}

@Composable
fun HomeScreen3(
    modifier: Modifier = Modifier,
    onNextClick: () -> Unit,
    onPrevClick: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.End
    ) {
        Text(
            text = "second subscreen",
            color = Color.Yellow
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onNextClick) {
            Text("Next screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onPrevClick) {
            Text("Previous screen")
        }
    }
}

@Composable
fun HomeScreen4(
    modifier: Modifier = Modifier,
    onPrevClick: () -> Unit,
    viewModel: MainViewModel = viewModel()
) {
    val itemsList by viewModel.items.collectAsState()

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(
                items = itemsList,
                key = { it.id }
            ) { currentItem ->
                when (currentItem) {
                    is CarItem -> CarItemView(currentItem)
                    is MotorcycleItem -> MotorcycleItemView(currentItem)
                    is PopularBrandsItem -> PopularBrandsHorizontalView(currentItem)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onPrevClick) {
            Text("Previous screen")
        }
    }
}

@Composable
fun FriendsScreen(modifier: Modifier = Modifier) {
    var friendsText by remember { mutableStateOf("this is friends screen") }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = friendsText,
            color = Color(Color.Green.value)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                friendsText = "friend has been added"
            },
            modifier = Modifier.width(200.dp).height(50.dp)
        ) {
            Text("Add friend")
        }
    }
}

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    var settingsText by remember { mutableStateOf("this is settings screen") }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.End
    ) {
        Text(
            text = settingsText,
            color = Color(Color.Red.value)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                settingsText = "settings saved"
            },
            modifier = Modifier.width(200.dp).height(50.dp)
        ) {
            Text("Save settings")
        }
    }
}
