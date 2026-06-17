package com.example.employeeapp.domain.usecases

import com.example.employeeapp.di.RoomQualifier
import com.example.employeeapp.domain.model.Employee
import com.example.employeeapp.domain.repository.IEmployeeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllEmployeeUseCase @Inject constructor(@RoomQualifier private val repository: IEmployeeRepository) {
    operator fun invoke(): Flow<List<Employee>> {
        return repository.getAllEmployeeList()
    }
}