package com.example.employeeapp.presentation.viewmodel

import com.example.employeeapp.presentation.states.LoadEmployeeEvents
import com.example.employeeapp.presentation.states.LoginEvents
import com.example.employeeapp.presentation.states.ProfileEvents
import com.example.employeeapp.presentation.states.ScreenChangeEvents

interface IEmployeeViewModel {
    fun onProfileAction(action: ProfileEvents)
    fun onLoginAction(action: LoginEvents)
    fun onScreenTypeAction(action: ScreenChangeEvents)

    fun onLoadEmployeeAction(action: LoadEmployeeEvents)
}