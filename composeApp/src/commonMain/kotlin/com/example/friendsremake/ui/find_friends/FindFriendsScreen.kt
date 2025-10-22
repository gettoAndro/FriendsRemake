package com.example.friendsremake.ui.find_friends

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.getScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import coil3.compose.AsyncImage
import com.example.friendsremake.domain.model.User

class FindFriendsScreen : Screen {
    @Composable
    override fun Content() {
        val viewModel = getScreenModel<FindFriendsViewModel>()
        FindFriendsScreenRoot(viewModel)
    }
}

@Composable
fun FindFriendsScreenRoot(viewModel: FindFriendsViewModel) {
    val navigator = LocalNavigator.currentOrThrow
    val state by viewModel.state.collectAsState()
    FindFriendsScreen(
        state = state,
        onAction = viewModel::onAction,
        onBack = { navigator.pop() }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FindFriendsScreen(
    state: FindFriendsState,
    onAction: (FindFriendsAction) -> Unit,
    onBack: () -> Unit
) {
    val listState = rememberLazyListState()

    Scaffold(topBar = {
        TopAppBar(title = {
            Text("Find Friends")
        }, navigationIcon = {
            IconButton(onClick = { onBack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = null)
            }
        })
    }) {
        LazyColumn(modifier = Modifier.padding(it), state = listState) {
            items(state.users) { users ->
                UserItem(
                    item = users,
                    onAdd = { user ->
                        onAction(FindFriendsAction.OnAddFriend(user))
                    }
                )
            }
        }
    }

    LaunchedEffect(listState, state.users.size) {
        snapshotFlow { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
            .collect { lastVisible ->
                if (lastVisible == state.users.lastIndex && !state.isLoading) {
                    onAction(FindFriendsAction.OnNextUsersPage)
                }
            }
    }
}

@Composable
fun UserItem(item: User, onAdd: (User) -> Unit) {
    Row(
        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = item.avatarThumb,
            contentDescription = null,
            modifier = Modifier.clip(
                CircleShape
            ).size(40.dp)
        )
        Spacer(Modifier.size(8.dp))
        Text(item.name)
        Spacer(Modifier.weight(1f))
        IconButton(onClick = { onAdd(item) }) {
            Icon(Icons.Default.Add, contentDescription = null)
        }
    }
}
