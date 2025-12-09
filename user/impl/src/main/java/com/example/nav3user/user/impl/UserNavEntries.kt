package com.example.nav3user.user.impl

import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation3.runtime.EntryProviderScope
import com.example.nav3user.user.api.UserDetail
import com.example.nav3user.user.api.UserList
import com.example.nav3user.user.impl.ui.userdetail.UserDetailContent
import com.example.nav3user.user.impl.ui.userlist.UserListContent

fun EntryProviderScope<Any>.userDetailEntry() {
    entry<UserDetail> { key ->
        UserDetailContent(id = key.id)
    }
}

fun EntryProviderScope<Any>.userListEntry(backStack: SnapshotStateList<Any>) {
    entry<UserList> {
        UserListContent(
            onCardClicked = { id ->
                backStack.add(UserDetail(id))
            }
        )
    }
}