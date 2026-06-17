package com.example.employeeapp.domain.usecases

import javax.inject.Inject

class LoginUseCase @Inject constructor() {
    operator fun invoke(userName: String, passWord: String): Boolean {
        if (userName.isBlank() || passWord.isBlank()) {
            throw IllegalArgumentException("Username and password cannot be blank")
        }
        return userName == passWord
    }
}