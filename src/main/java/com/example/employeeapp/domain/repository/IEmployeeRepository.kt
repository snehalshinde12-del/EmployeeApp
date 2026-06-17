package com.example.employeeapp.domain.repository

import com.example.employeeapp.domain.model.Employee
import kotlinx.coroutines.flow.Flow

interface IEmployeeRepository {
    fun getAllEmployeeList(): Flow<List<Employee>>
    suspend fun insertEmployee(employee: Employee)
    suspend fun insertAllEmployee(employeeList: List<Employee>)
}