package com.udemy.sign_up.di

import com.udemy.sign_up.data.UserRepositoryImpl
import com.udemy.sign_up.domain.repository.UserRepository
import com.udemy.sign_up.domain.usercase.LoginUseCase.LoginUseCase
import com.udemy.sign_up.domain.usercase.RegisterUseCase.RegisterUseCase


object ServiceLocator {
    private val userRepository: UserRepository = UserRepositoryImpl()

    val loginUseCase = LoginUseCase(userRepository)
    val registerUseCase = RegisterUseCase(userRepository)
}
