package com.example.friendsremake.ui.friends

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.getScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import coil3.compose.AsyncImage
import com.example.friendsremake.Friend
import com.example.friendsremake.ui.common.components.ScreenContentContainer
import com.example.friendsremake.ui.find_friends.FindFriendsScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

class FriendsScreen : Screen {
    @Composable
    override fun Content() {
        val viewModel = getScreenModel<FriendsViewModel>()
        FriendsScreenRoot(viewModel)
    }
}

@Composable
fun FriendsScreenRoot(viewModel: FriendsViewModel) {
    val navigator = LocalNavigator.currentOrThrow
    val state by viewModel.state.collectAsState()
    FriendsScreen(
        state = state,
        onAction = viewModel::onAction,
        onNavigateToFindFriends = { navigator.push(FindFriendsScreen()) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FriendsScreen(
    state: FriendsState,
    onAction: (FriendsAction) -> Unit,
    onNavigateToFindFriends: () -> Unit
) {
    ScreenContentContainer(topBar = {
        TopAppBar(title = { Text("Friends") })
    }, floatingActionButton = {
        FloatingActionButton(onClick = { onNavigateToFindFriends() }) {
            Icon(Icons.Default.Add, contentDescription = "Add new friends")
        }
    }) {
        if (state.friends.isEmpty()) {
            FriendsEmptyListContainer()
        } else {
            LazyColumn {
                items(state.friends) { item ->
                    FriendItem(
                        item = item,
                        onRemove = { onAction(FriendsAction.OnRemoveFriend(item.id)) }
                    )
                }
            }
        }
    }
}

@Composable
fun FriendsEmptyListContainer() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Let's find more friends for you", textAlign = TextAlign.Center)
    }
}

@Composable
fun FriendItem(item: Friend, onRemove: (Friend) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = item.avatar,
            contentDescription = null,
            modifier = Modifier.clip(
                CircleShape
            ).size(40.dp),
            placeholder = rememberVectorPainter(Icons.Default.Person),
            fallback = rememberVectorPainter(Icons.Default.Person)
        )
        Spacer(Modifier.size(8.dp))
        Text(item.name)
        Spacer(Modifier.weight(1f))
        IconButton(onClick = { onRemove(item) }) {
            Icon(Icons.Default.Remove, contentDescription = null)
        }
    }
}

@Preview
@Composable
fun FriendsScreenPreview() {
    MaterialTheme {
        FriendsScreen(
            state = FriendsState(friends = listOf(Friend(id = "0", avatar = "https://randomuser.me/api/portraits/thumb/women/12.jpg", "Test"))),
            onAction = {},
            onNavigateToFindFriends = {}
        )
    }
}

@Preview
@Composable
fun FriendsScreenEmptyPreview() {
    MaterialTheme {
        FriendsScreen(
            state = FriendsState(friends = emptyList()),
            onAction = {},
            onNavigateToFindFriends = {}
        )
    }
}