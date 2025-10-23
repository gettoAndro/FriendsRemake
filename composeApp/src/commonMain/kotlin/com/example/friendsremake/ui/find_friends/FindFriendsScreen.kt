package com.example.friendsremake.ui.find_friends

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import com.example.friendsremake.ui.common.components.ScreenContentContainer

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

    ScreenContentContainer(topBar = {
        TopAppBar(title = {
            Text("Find Friends")
        }, navigationIcon = {
            IconButton(onClick = { onBack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = null)
            }
        })
    }) {
        LazyColumn(state = listState) {
            items(state.users) { item ->
                UserItem(
                    item = item,
                    inList = state.usersAddedToFriend.contains(item),
                    onAdd = { user ->
                        onAction(FindFriendsAction.OnAddFriend(user))
                    },
                    onRemove = { user ->
                        onAction(FindFriendsAction.OnRemoveFriend(user))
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
fun UserItem(
    item: User,
    inList: Boolean,
    onAdd: (User) -> Unit,
    onRemove: (User) -> Unit
) {
    val selectorColor =
        if (inList) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f) else MaterialTheme.colorScheme.background

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.background(selectorColor)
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
        if (inList) {
            IconButton(onClick = { onRemove(item) }) {
                Icon(Icons.Default.Remove, contentDescription = null)
            }
        } else {
            IconButton(onClick = { onAdd(item) }) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    }
}
