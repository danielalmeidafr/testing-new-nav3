package com.example.testingnav3.ui.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.testingnav3.ui.theme.TestingNav3Theme
import java.util.UUID


data class UserCardData(
    val id: UUID,
    val name: String,
    val age: Int
)

@Composable
fun UserCard(
    modifier: Modifier = Modifier,
    userCardData: UserCardData,
    onCardClicked: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth(0.85f)
            .height(150.dp),
        shape = CardDefaults.elevatedShape,
        colors = CardDefaults.cardColors(
            containerColor = Color.LightGray,
            contentColor = Color.Black
        ),
        onClick = onCardClicked
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    userCardData.name
                )

                Text(
                    userCardData.age.toString()
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UserCardPreview(modifier: Modifier = Modifier) {
    TestingNav3Theme {
        UserCard(
            userCardData = UserCardData(UUID.randomUUID(), "Daniel", 18),
            onCardClicked = {}
        )
    }
}