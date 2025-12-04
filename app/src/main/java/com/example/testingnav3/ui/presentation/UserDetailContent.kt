package com.example.testingnav3.ui.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.testingnav3.ui.theme.TestingNav3Theme
import java.util.UUID

@Composable
fun UserDetailContent(
    modifier: Modifier = Modifier,
    id: UUID
) {
    val user = UserDataProvider.getUserById(id)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Gray),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (user != null) {
            Text(user.name)
        } else {
            Text("nao encontrado")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UserDetailContentPreview(modifier: Modifier = Modifier) {
    TestingNav3Theme {
        val user = UserDataProvider.userList.first()
        UserDetailContent(id = user.id)
    }
}