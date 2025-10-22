package com.example.friendsremake.ui

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.friendsremake.ui.find_friends.FindFriendsScreen
import com.example.friendsremake.ui.find_friends.createFindFriendsScreen

class MainScreen : Screen {
    @Composable
    override fun Content() {
       MainScreenRoot()
    }
}

@Composable
fun MainScreenRoot() {
    val navigator = LocalNavigator.currentOrThrow
    MainScreen(
        onNavigateToFindFriends = { navigator.push(createFindFriendsScreen()) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(onNavigateToFindFriends: () -> Unit) {
    Scaffold(topBar = {
        TopAppBar(title = { Text("Friends") })
    }, floatingActionButton = {
        FloatingActionButton(onClick = { onNavigateToFindFriends() }) {
            Icon(Icons.Default.Add, contentDescription = "Add new friends")
        }
    }) {
        LazyColumn {

        }
    }
}