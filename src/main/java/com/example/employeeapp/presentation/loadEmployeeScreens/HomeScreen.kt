package com.example.employeeapp.presentation.loadEmployeeScreens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.employeeapp.presentation.states.EmployeeUIStates
import com.example.employeeapp.presentation.states.LoadEmployeeEvents
import com.example.employeeapp.presentation.states.LoadEmployeeState
import com.example.employeeapp.presentation.viewmodel.EmployeeViewModel

@Preview
@Composable
private fun HomePreview() {
   // HomeScreen(modifier)
}

@Composable
fun HomeScreen(viewModel: EmployeeViewModel) {
    HomeScreenRoot(viewModel.getContactState(), viewModel::onLoadEmployeeAction)
}
@Composable
fun HomeScreenRoot(
    uiState: LoadEmployeeState,
    onLoadingAction: (LoadEmployeeEvents) -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        //Render UI based on Current State
        RenderUIAsState(uiState.uiState) { onLoadingAction(LoadEmployeeEvents.InsertSampleEmployee) }
    }
}

@Composable
fun RenderUIAsState(uiState: EmployeeUIStates, onCLick: () -> Unit) {
    when (uiState) {
        is EmployeeUIStates.Error -> ErrorContent(uiState)
        is EmployeeUIStates.Loading -> LoadingContent()
        is EmployeeUIStates.Success -> SuccessContent(uiState, onCLick)
    }
}
