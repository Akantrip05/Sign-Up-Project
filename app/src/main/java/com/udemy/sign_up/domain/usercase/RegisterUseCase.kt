package com.udemy.sign_up.domain.usercase

import com.udemy.sign_up.domain.model.User
import com.udemy.sign_up.domain.repository.UserRepository

class RegisterUseCase {
    class RegisterUseCase(private val repo: UserRepository) {
        fun execute(user: User): Boolean {
            return repo.register(user)
        }
    }
}