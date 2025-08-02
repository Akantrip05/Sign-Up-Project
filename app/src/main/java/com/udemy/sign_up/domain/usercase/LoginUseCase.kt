package com.udemy.sign_up.domain.usercase

import com.udemy.sign_up.domain.repository.UserRepository

class LoginUseCase {
    class LoginUseCase(private val repo: UserRepository) {
        fun execute(username: String, password: String): Boolean {
            return repo.login(username, password)
        }
    }
}