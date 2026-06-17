package com.example.employeeapp.presentation.loginScreens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.employeeapp.R
import com.example.employeeapp.presentation.entryScreen.launchScreen
import com.example.employeeapp.presentation.states.LoadEmployeeEvents
import com.example.employeeapp.presentation.states.LoginEvents
import com.example.employeeapp.presentation.states.LoginState
import com.example.employeeapp.presentation.states.OperationState
import com.example.employeeapp.presentation.states.Screen
import com.example.employeeapp.presentation.states.ScreenChangeEvents
import com.example.employeeapp.presentation.utils.AGE_BUTTON
import com.example.employeeapp.presentation.utils.Utils
import com.example.employeeapp.presentation.viewmodel.EmployeeViewModel
import com.example.employeeapp.ui.theme.GreenJC

@Preview
@Composable
fun PreviewLoginScreen() {
    // LoginCard(modifier, selected)
}
@Composable
fun LoginScreen(
    viewModel: EmployeeViewModel
){
    LoginScreenRoot(  viewModel.getLoginState(),
        viewModel::onLoginAction,
        viewModel::onScreenTypeAction,
        viewModel::onLoadEmployeeAction)
}

@Composable
fun LoginScreenRoot(
    state: LoginState,
    onLoginAction: (LoginEvents) -> Unit,
    onScreenChangedAction: (ScreenChangeEvents) -> Unit,
    onLoadEmployeeAction: (LoadEmployeeEvents) -> Unit
) {
    val context = LocalContext.current.applicationContext
    var age by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .background(Color.LightGray)
            .padding(10.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        OutlinedTextField(
            value = state.username,
            onValueChange = {  onLoginAction(LoginEvents.UpdateUsername(it)) },
            label = { Text("Username") },
            shape = RoundedCornerShape(20.dp),
            colors = TextFieldDefaults.colors(
                focusedLeadingIconColor = GreenJC,
                unfocusedLeadingIconColor = GreenJC,
                focusedLabelColor = GreenJC,
                unfocusedLabelColor = GreenJC,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = GreenJC,
                unfocusedIndicatorColor = GreenJC,
                unfocusedPlaceholderColor = GreenJC
            )
        )

        OutlinedTextField(
            value = state.password,
            onValueChange = { onLoginAction(LoginEvents.UpdatePassword(it))  },
            label = { Text("Password") },
            shape = RoundedCornerShape(20.dp),
            colors = TextFieldDefaults.colors(
                focusedLeadingIconColor = GreenJC,
                unfocusedLeadingIconColor = GreenJC,
                focusedLabelColor = GreenJC,
                unfocusedLabelColor = GreenJC,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = GreenJC,
                unfocusedIndicatorColor = GreenJC,
                unfocusedPlaceholderColor = GreenJC
            )
        )
        Button(onClick = {onLoginAction(LoginEvents.OnLoginClicked)}) {
            Text(text = "Login")
        }
        Button(onClick = {
            age++
            Utils.showToast(context, AGE_BUTTON)
        }) {
            Text(text = "I am $age old")
        }

        //Render UI based on Current operation State
        when(state.isLogin) {
            OperationState.LOADING -> {
            }
            OperationState.SUCCESS -> {
                onLoadEmployeeAction(LoadEmployeeEvents.LoadEmployee)
                onScreenChangedAction(ScreenChangeEvents.UpdateScreenState(Screen.Home))
                launchScreen(Screen.Home)
            }
            OperationState.ERROR -> {
                if (state.errorMessage.isNotBlank())
                    Utils.showToast(context, state.errorMessage)
                else
                    Utils.showToast(context, stringResource(R.string.invalid))
            }
        }

    }
}
