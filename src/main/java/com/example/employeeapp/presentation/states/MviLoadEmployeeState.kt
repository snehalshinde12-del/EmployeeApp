package com.example.employeeapp.presentation.states

import com.example.employeeapp.domain.model.Employee

data class LoadEmployeeState(
    val uiState : EmployeeUIStates = EmployeeUIStates.Loading
)

sealed interface LoadEmployeeEvents {

    object LoadEmployee : LoadEmployeeEvents
    object InsertSampleEmployee : LoadEmployeeEvents
    object AddEmployee : LoadEmployeeEvents
}

sealed interface EmployeeUIStates {
    data object Loading : EmployeeUIStates

    data class Success(
        val employeeList: List<Employee>,
        val isLoading: Boolean = false
    ) : EmployeeUIStates

    data class Error(val errorMessage: String) : EmployeeUIStates
}