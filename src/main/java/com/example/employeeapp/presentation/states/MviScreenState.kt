package com.example.employeeapp.presentation.states

data class ScreenState(val currentScreen: Screen)

sealed interface ScreenChangeEvents {
    data class UpdateScreenState(val screen: Screen) : ScreenChangeEvents
}