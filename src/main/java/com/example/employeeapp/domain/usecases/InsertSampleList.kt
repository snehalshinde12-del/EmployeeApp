package com.example.employeeapp.domain.usecases

import com.example.employeeapp.di.RoomQualifier
import com.example.employeeapp.domain.model.Employee
import com.example.employeeapp.domain.repository.IEmployeeRepository
import javax.inject.Inject

class InsertSampleList @Inject constructor(@RoomQualifier private val repository: IEmployeeRepository) {
    suspend operator fun invoke() {

        val sampleList: List<Employee> = listOf(
            Employee(name = "Manoj", designation = "CEO", department = "Engineering"),
            Employee(name = "Snehal", designation = "Lead", department = "HR"),
            Employee(name = "Rutvi", designation = "Manager", department = "Factory"),
            Employee(name = "Ridhansh", designation = "Trainee", department = "Student")
        )

        repository.insertAllEmployee(sampleList)
    }
}