package com.example.testingnav3.ui.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.testingnav3.ui.theme.TestingNav3Theme
import java.util.UUID

@Composable
fun UserListContent(
    modifier: Modifier = Modifier,
    onCardClicked: (UUID) -> Unit
) {
    val users = UserDataProvider.userList

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Gray),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        users.forEach { user ->
            UserCard(
                userCardData = user,
                onCardClicked = { onCardClicked(user.id) }
            )
            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UserListContentPreview(modifier: Modifier = Modifier) {
    TestingNav3Theme {
        UserListContent(
            onCardClicked = {}
        )
    }
}