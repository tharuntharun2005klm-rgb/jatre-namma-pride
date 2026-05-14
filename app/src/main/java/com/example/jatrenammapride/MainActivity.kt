package com.example.jatrenammapride

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Help
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.jatrenammapride.ui.ScheduleScreen
import com.example.jatrenammapride.ui.StoriesScreen
import com.example.jatrenammapride.ui.LostAndFoundScreen
import com.example.jatrenammapride.ui.SafetyMapScreen
import com.example.jatrenammapride.ui.ProfileScreen
import com.example.jatrenammapride.ui.theme.JatreNammaPrideTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JatreNammaPrideTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val backStack = remember { mutableStateListOf<Route>(Route.Home) }
    val currentRoute = backStack.last()

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            item(
                selected = currentRoute == Route.Home,
                onClick = { navigateTo(Route.Home, backStack) },
                icon = { Icon(Icons.Rounded.Home, contentDescription = "Home") },
                label = { Text("Home") }
            )
            item(
                selected = currentRoute == Route.Schedule,
                onClick = { navigateTo(Route.Schedule, backStack) },
                icon = { Icon(Icons.Rounded.Event, contentDescription = "Schedule") },
                label = { Text("Schedule") }
            )
            item(
                selected = currentRoute == Route.Map,
                onClick = { navigateTo(Route.Map, backStack) },
                icon = { Icon(Icons.Rounded.Map, contentDescription = "Map") },
                label = { Text("Map") }
            )
            item(
                selected = currentRoute == Route.LostAndFound,
                onClick = { navigateTo(Route.LostAndFound, backStack) },
                icon = { Icon(Icons.Rounded.Search, contentDescription = "Lost") },
                label = { Text("Lost") }
            )
            item(
                selected = currentRoute == Route.Profile,
                onClick = { navigateTo(Route.Profile, backStack) },
                icon = { Icon(Icons.Rounded.Person, contentDescription = "Profile") },
                label = { Text("Profile") }
            )
        }
    ) {
        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            entryProvider = { key ->
                when (key) {
                    is Route.Home -> NavEntry<Route>(key) { StoriesScreen() }
                    is Route.Schedule -> NavEntry<Route>(key) { ScheduleScreen() }
                    is Route.Map -> NavEntry<Route>(key) { SafetyMapScreen() }
                    is Route.LostAndFound -> NavEntry<Route>(key) { LostAndFoundScreen() }
                    is Route.Profile -> NavEntry<Route>(key) { ProfileScreen() }
                    else -> NavEntry<Route>(key) { PlaceholderScreen("Unknown") }
                }
            }
        )
    }
}

private fun navigateTo(route: Route, backStack: SnapshotStateList<Route>) {
    if (backStack.last() != route) {
        backStack.clear()
        backStack.add(route)
    }
}

@Composable
fun PlaceholderScreen(name: String) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(16.dp))
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .background(
                            MaterialTheme.colorScheme.primaryContainer,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    val icon = when {
                        name.contains("Home") -> Icons.Rounded.Home
                        name.contains("Schedule") -> Icons.Rounded.Event
                        name.contains("Map") -> Icons.Rounded.Map
                        name.contains("Lost") -> Icons.Rounded.Search
                        else -> Icons.AutoMirrored.Rounded.Help
                    }
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
    }
}
