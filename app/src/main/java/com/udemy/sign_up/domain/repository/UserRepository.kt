package com.udemy.sign_up.domain.repository


import com.udemy.sign_up.domain.model.User

interface UserRepository {
    fun login(username: String, password: String): Boolean
    fun register(user: User): Boolean
}