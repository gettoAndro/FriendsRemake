package com.example.friendsremake

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import cafe.adriel.voyager.navigator.Navigator
import com.example.friendsremake.ui.friends.FriendsScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun ComposeApp() {
    MaterialTheme {
        Navigator(FriendsScreen())
    }
}