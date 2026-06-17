package com.example.employeeapp.data.repository

import android.util.Log
import com.example.employeeapp.domain.model.Employee
import com.example.employeeapp.domain.repository.IEmployeeRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class FirebaseRepositoryImpl @Inject constructor() : IEmployeeRepository {
    override fun getAllEmployeeList(): Flow<List<Employee>> {
        Log.d("Sneha", "Firebase get all employee")
        TODO("Not yet implemented")
    }

    override suspend fun insertEmployee(employee: Employee) {
        TODO("Not yet implemented")
    }

    override suspend fun insertAllEmployee(employeeList: List<Employee>) {
        TODO("Not yet implemented")
    }
}