package com.example.employeeapp.presentation.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.employeeapp.domain.usecases.LoginUseCase
import com.example.employeeapp.presentation.states.LoginEvents
import com.example.employeeapp.presentation.states.LoginState
import com.example.employeeapp.presentation.states.OperationState
import com.example.employeeapp.presentation.utils.TAG
import kotlinx.coroutines.launch
import javax.inject.Inject

class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel(){

    //Login or logout feature
    var loginState by mutableStateOf(LoginState())
        private set

    fun onLoginAction(action: LoginEvents) {
          when (action) {
            is LoginEvents.OnLoginClicked -> onLoginClicked(loginState.username, loginState.password)
            is LoginEvents.UpdatePassword -> updatePassword(action.password)
            is LoginEvents.UpdateUsername -> updateUsername(action.username)
            is LoginEvents.OnLogoutClicked -> onLogoutClicked()
        }
    }

    private fun updateUsername(username: String) {
        loginState = loginState.copy(username = username)
        Log.d(TAG, "updatePassword: ${loginState.username}")
    }

    private fun updatePassword(password: String) {
        loginState = loginState.copy(password = password)
        Log.d(TAG, "updatePassword: ${loginState.password}")

    }

    private fun onLoginClicked(username: String, password: String) {
        viewModelScope.launch {
            try {
                val isLoginSuccess = loginUseCase(username, password)
                loginState =
                    if (isLoginSuccess) {
                        loginState.copy(isLogin = OperationState.SUCCESS)
                    } else {
                        loginState.copy(isLogin = OperationState.ERROR)
                    }
            } catch (e: Exception) {
                loginState = loginState.copy(isLogin = OperationState.ERROR,
                    errorMessage = "Failed to Login: ${e.message}")

            }
        }
    }

    private fun onLogoutClicked() {
        loginState = loginState.copy(isLogin = OperationState.LOADING)
    }

}