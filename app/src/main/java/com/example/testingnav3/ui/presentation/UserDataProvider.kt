package com.example.testingnav3.ui.presentation

import java.util.UUID

object UserDataProvider {
    val userList = listOf(
        UserCardData(UUID.randomUUID(), "Daniel", 25),
        UserCardData(UUID.randomUUID(), "Joao", 30),
        UserCardData(UUID.randomUUID(), "Toffetti", 22),
        UserCardData(UUID.randomUUID(), "Renan", 28)
    )

    fun getUserById(id: UUID): UserCardData? {
        return userList.find { it.id == id }
    }
}