package com.example.employeeapp.domain.usecases

import com.example.employeeapp.di.RoomQualifier
import com.example.employeeapp.domain.model.Employee
import com.example.employeeapp.domain.repository.IEmployeeRepository
import javax.inject.Inject

class AddEmployeeUseCase @Inject constructor(@RoomQualifier private val repository: IEmployeeRepository) {
    suspend operator fun invoke(employee: Employee) {
        repository.insertEmployee(employee)
    }
}