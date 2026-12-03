package com.example.lab1.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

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
        Text(text = homeText, color = Color(Color.Cyan.value))
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { homeText = "yeah welcome" },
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
        Button(onClick = onNextClick) { Text("Next screen") }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onPrevClick) { Text("Previous screen") }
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
        Text(text = "second subscreen", color = Color.Yellow)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onNextClick) { Text("Next screen") }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onPrevClick) { Text("Previous screen") }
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
        Text(text = friendsText, color = Color(Color.Green.value))
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { friendsText = "friend has been added" },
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
        Text(text = settingsText, color = Color(Color.Red.value))
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { settingsText = "settings saved" },
            modifier = Modifier.width(200.dp).height(50.dp)
        ) {
            Text("Save settings")
        }
    }
}
