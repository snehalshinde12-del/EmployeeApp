package com.example.employeeapp.presentation.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.employeeapp.domain.model.Employee
import com.example.employeeapp.domain.usecases.AddEmployeeUseCase
import com.example.employeeapp.domain.usecases.GetAllEmployeeUseCase
import com.example.employeeapp.domain.usecases.InsertSampleList
import com.example.employeeapp.presentation.states.EmployeeUIStates
import com.example.employeeapp.presentation.states.LoadEmployeeEvents
import com.example.employeeapp.presentation.states.LoadEmployeeState
import com.example.employeeapp.presentation.utils.TAG
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import javax.inject.Inject

class ContactViewModel @Inject constructor(
    private val addEmployeeUseCase: AddEmployeeUseCase,
    private val getAllEmployeeUseCase: GetAllEmployeeUseCase,
    private val insertSampleList: InsertSampleList,
) : ViewModel() {

    //Employee data features
    var uiState by mutableStateOf(LoadEmployeeState())
        private set

    fun onLoadEmployeeAction(action: LoadEmployeeEvents) {
        when (action) {
            LoadEmployeeEvents.AddEmployee -> addEmployee()
            LoadEmployeeEvents.InsertSampleEmployee -> insertSampleEmployee()
            LoadEmployeeEvents.LoadEmployee -> loadEmployee()
        }
    }

    private fun loadEmployee() {
        viewModelScope.launch {
            uiState = uiState.copy(uiState = EmployeeUIStates.Loading)

            getAllEmployeeUseCase()
                .onStart {
                    Log.d(TAG, "Starting out")
                }
                .onCompletion {
                    Log.d(TAG, "Completion")
                }
                .onEach {
                    Log.d(TAG, "About to emit - $it")
                }
                .catch { exception ->
                    // Handle error
                    uiState = uiState.copy(uiState = EmployeeUIStates.Error(
                        errorMessage = exception.message ?: "Unknown Database Error"
                    ))
                    Log.d(TAG, "Error: ${exception.message}")
                }
                .collect { employeeList ->
                    // Update UI
                    uiState = uiState.copy(uiState = EmployeeUIStates.Success(
                        employeeList = employeeList,
                    ))
                }
        }
    }

     private fun insertSampleEmployee() {
        viewModelScope.launch {
            try {
                //Show loading state
                val currentState = uiState.uiState
                if (currentState is EmployeeUIStates.Success) {
                    uiState = uiState.copy(uiState = currentState.copy(isLoading = true))
                }
                insertSampleList()
            } catch (e: Exception) {
                uiState = uiState.copy(uiState = EmployeeUIStates.Error(
                    errorMessage = "Failed to insert Employee: ${e.message}"
                ))
                Log.d(TAG, "Error: ${e.message}")
            }
        }
    }

     private fun addEmployee() {
        viewModelScope.launch {
            try {
                val newEmployee =
                    Employee(name = "Sample", designation = "Temp", department = "Latest")
                addEmployeeUseCase(newEmployee)
            } catch (e: Exception) {
                uiState = uiState.copy(uiState = EmployeeUIStates.Error(
                    errorMessage = "Failed to insert Employee: ${e.message}"
                ))
                Log.d(TAG, "Error: ${e.message}")
            }
        }
    }
}