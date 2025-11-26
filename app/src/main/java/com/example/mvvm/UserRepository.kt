package com.example.mvvm

import android.content.Context
import android.widget.Toast
import kotlinx.coroutines.delay

class UserRepository(private val context: Context, ) {

    suspend fun fetchUser(id: Int): User {
        println("Fetching user from database...")
        delay(2500)
        return when(id) {
            1 -> User(name = "Mohamed", age = 23)
            2 -> User(name = "Abdurahim", age = 19)
            3 -> User(name = "Amina", age = 19)
            4 -> User(name = "Yassine", age = 57)
            else -> throw IllegalArgumentException("Invalid user ID: $id")
        }
    }

    fun saveUser(user: User) {
        println("Saving user in database...")
        Toast.makeText(context, "${user.name} saved successfully", Toast.LENGTH_LONG).show()
    }

}