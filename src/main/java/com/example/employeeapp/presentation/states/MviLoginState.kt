package com.example.employeeapp.presentation.states


enum class OperationState {
    LOADING,
    SUCCESS,
    ERROR
}

data class LoginState(
    val username: String = "",
    val password: String = "",
    val isLogin: OperationState = OperationState.LOADING,
    val errorMessage: String = ""
)

sealed interface LoginEvents {
    data class UpdateUsername(val username: String) : LoginEvents
    data class UpdatePassword(val password: String) : LoginEvents
    object OnLoginClicked : LoginEvents
    object OnLogoutClicked : LoginEvents
}

