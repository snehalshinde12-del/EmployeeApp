package com.example.employeeapp.data.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface EmployeeDAO {
    @Query("SELECT * FROM Employee ORDER BY name ASC")
    fun getAllEmployee(): Flow<List<EmployeeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEmployee(employee: EmployeeEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllEmployee(employeeList: List<EmployeeEntity>)

    @Query("DELETE FROM Employee")
    suspend fun deleteAllEmployee()
}