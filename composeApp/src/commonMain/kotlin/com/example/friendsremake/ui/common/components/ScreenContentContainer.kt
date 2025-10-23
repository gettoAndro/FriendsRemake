package com.example.friendsremake.ui.common.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
fun ScreenContentContainer(
    paddingTop: Dp = DefaultPadding,
    paddingBottom: Dp = DefaultPadding,
    paddingStart: Dp = DefaultPadding,
    paddingEnd: Dp = DefaultPadding,
    topBar: @Composable () -> Unit = {},
    floatingActionButton: @Composable () -> Unit = {},
    content: @Composable BoxScope.() -> Unit
) {
    Scaffold(
        topBar = topBar,
        floatingActionButton = floatingActionButton
    ) { paddingValues ->
        Box(
            modifier = Modifier.padding(paddingValues)
                .padding(
                    start = paddingStart,
                    top = paddingTop,
                    end = paddingEnd,
                    bottom = paddingBottom
                ),
            content = content
        )
    }
}