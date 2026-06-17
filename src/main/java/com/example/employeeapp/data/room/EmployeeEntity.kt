package com.example.employeeapp.data.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Employee")
data class EmployeeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val designation: String,
    val department: String
)