package com.example.employeeapp.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.employeeapp.presentation.states.ProfileEvents
import com.example.employeeapp.presentation.states.ProfileState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

class ProfileViewModel @Inject constructor() : ViewModel() {

    //Profile Feature
    var profileState by mutableStateOf(ProfileState(0))
        private set

    fun onProfileAction(action: ProfileEvents) {
        when (action) {
            is ProfileEvents.UpdateCount -> updateCount()
        }

    }

    private fun updateCount() {
        profileState = profileState.copy(countervalue = 0)
        viewModelScope.launch {
            repeat(10){
                delay(1000)
                profileState = profileState.copy(countervalue = profileState.countervalue+1)
            }
        }
    }
}