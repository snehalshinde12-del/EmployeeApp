package com.example.employeeapp.presentation.loadEmployeeScreens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.employeeapp.domain.model.Employee

@Composable
fun EmployeeListContent(employeeList: List<Employee>, loading: Boolean) {

    Column(modifier = Modifier.fillMaxSize()) {
        //Show loading indicator at top while adding employees in Database
        if (loading) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        }

        //Show employee list
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = employeeList,
                key = { employee -> employee.id }
            ) { employee ->
                EmployeeCard(employee)
            }
        }
    }
}




