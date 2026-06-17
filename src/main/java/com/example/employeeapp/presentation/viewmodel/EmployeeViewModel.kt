package com.example.employeeapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.employeeapp.presentation.states.LoadEmployeeEvents
import com.example.employeeapp.presentation.states.LoadEmployeeState
import com.example.employeeapp.presentation.states.LoginEvents
import com.example.employeeapp.presentation.states.LoginState
import com.example.employeeapp.presentation.states.ProfileEvents
import com.example.employeeapp.presentation.states.ProfileState
import com.example.employeeapp.presentation.states.ScreenChangeEvents
import com.example.employeeapp.presentation.states.ScreenState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
open class EmployeeViewModel @Inject constructor(
    private val loginViewModel: LoginViewModel,
    private val profileViewModel: ProfileViewModel,
    private val screenTransitionViewModel: ScreenTransitionViewModel,
    private val contactViewModel: ContactViewModel
) : ViewModel(), IEmployeeViewModel {

    fun getContactState(): LoadEmployeeState {
        return contactViewModel.uiState
    }

    fun getLoginState(): LoginState {
        return loginViewModel.loginState
    }

    fun getProfileState(): ProfileState {
        return profileViewModel.profileState
    }

    fun getScreenState(): ScreenState {
        return screenTransitionViewModel.screenState
    }

    override fun onProfileAction(action: ProfileEvents) {
        profileViewModel.onProfileAction(action)
    }

    override fun onLoginAction(action: LoginEvents) {
        loginViewModel.onLoginAction(action)
    }

    override fun onScreenTypeAction(action: ScreenChangeEvents) {
        screenTransitionViewModel.onScreenTypeAction(action)
    }

    override fun onLoadEmployeeAction(action: LoadEmployeeEvents) {
        contactViewModel.onLoadEmployeeAction(action)
    }
}