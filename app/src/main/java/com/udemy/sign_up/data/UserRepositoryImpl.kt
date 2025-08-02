package com.udemy.sign_up.data

import com.udemy.sign_up.domain.model.User
import com.udemy.sign_up.domain.repository.UserRepository
class UserRepositoryImpl : UserRepository {
    private val users = mutableListOf<User>()

    override fun login(username: String, password: String): Boolean {
        return users.any { it.username == username && it.password == password }
    }

    override fun register(user: User): Boolean {
        if (users.any { it.username == user.username }) return false
        users.add(user)
        return true
    }
}
