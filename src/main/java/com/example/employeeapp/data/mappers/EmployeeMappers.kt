package com.example.employeeapp.data.mappers

import com.example.employeeapp.data.room.EmployeeEntity
import com.example.employeeapp.domain.model.Employee

// Extension function to convert Employee Entity to Employee
fun EmployeeEntity.toDomainModel(): Employee {
    return Employee(
        id = this.id,
        name = this.name,
        designation = this.designation,
        department = this.department
    )
}

// Extension function to convert Employee to Employee Entity
fun Employee.toEntityModel(): EmployeeEntity {
    return EmployeeEntity(
        id = this.id,
        name = this.name,
        designation = this.designation,
        department = this.department
    )
}

// Extension function to convert List of Employee to List of Employee Entity
fun List<EmployeeEntity>.toEmployeesList(): List<Employee> {
    return this.map { it.toDomainModel() }
}

// Extension function to convert List of Employee to List of Employee Entity
fun List<Employee>.toEntitiesList(): List<EmployeeEntity> {
    return this.map { it.toEntityModel() }
}