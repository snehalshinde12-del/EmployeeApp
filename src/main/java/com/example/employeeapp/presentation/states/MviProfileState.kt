package com.example.employeeapp.presentation.states

data class ProfileState(val countervalue: Int)

sealed interface ProfileEvents {
    data object UpdateCount : ProfileEvents
}