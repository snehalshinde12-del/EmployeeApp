package com.example.employeeapp.data.repository

import com.example.employeeapp.data.mappers.toEmployeesList
import com.example.employeeapp.data.mappers.toEntitiesList
import com.example.employeeapp.data.mappers.toEntityModel
import com.example.employeeapp.data.room.EmployeeDAO
import com.example.employeeapp.domain.model.Employee
import com.example.employeeapp.domain.repository.IEmployeeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RoomRepositoryImpl @Inject constructor(private val employeeDAO: EmployeeDAO) :
    IEmployeeRepository {
    override fun getAllEmployeeList(): Flow<List<Employee>> {
        return employeeDAO.getAllEmployee()
            .map { entities -> entities.toEmployeesList() }
    }

    override suspend fun insertEmployee(employee: Employee) {
        return employeeDAO.insertEmployee(employee.toEntityModel())
    }

    override suspend fun insertAllEmployee(employeeList: List<Employee>) {
        return employeeDAO.insertAllEmployee(employeeList.toEntitiesList())
    }
}
