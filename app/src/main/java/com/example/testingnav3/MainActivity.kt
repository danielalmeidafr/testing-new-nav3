package com.example.testingnav3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.testingnav3.ui.presentation.UserDetailContent
import com.example.testingnav3.ui.presentation.UserListContent
import com.example.testingnav3.ui.theme.TestingNav3Theme
import java.util.UUID

data object UserList
data class UserDetail(val id: UUID)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestingNav3Theme {
                val backStack = remember { mutableStateListOf<Any>(UserList) }

                NavDisplay(
                    backStack = backStack,
                    onBack = { backStack.removeLastOrNull() },
                    entryProvider = entryProvider {
                        userListEntry(backStack)
                        userDetailEntry()
                    }
                )
            }
        }
    }
}

private fun EntryProviderScope<Any>.userDetailEntry() {
    entry<UserDetail> { key ->
        UserDetailContent(id = key.id)
    }
}

private fun EntryProviderScope<Any>.userListEntry(backStack: SnapshotStateList<Any>) {
    entry<UserList> {
        UserListContent(
            onCardClicked = { id ->
                backStack.add(UserDetail(id))
            }
        )
    }
}