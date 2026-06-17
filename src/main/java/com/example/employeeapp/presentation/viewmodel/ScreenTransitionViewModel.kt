package com.example.employeeapp.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.employeeapp.presentation.states.Screen
import com.example.employeeapp.presentation.states.ScreenChangeEvents
import com.example.employeeapp.presentation.states.ScreenState
import javax.inject.Inject

class ScreenTransitionViewModel @Inject constructor() : ViewModel() {
    //Screen switch feature
     var screenState by mutableStateOf(ScreenState(Screen.Login))
        private set

     fun onScreenTypeAction(action: ScreenChangeEvents) {
        when (action) {
            is ScreenChangeEvents.UpdateScreenState -> updateScreenType(action.screen)
        }
    }

    private fun updateScreenType(screen: Screen) {
        screenState = screenState.copy(currentScreen = screen)
    }
}