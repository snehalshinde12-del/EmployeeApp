package com.example.employeeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.employeeapp.presentation.entryScreen.EmployeeScreen
import com.example.employeeapp.presentation.viewmodel.EmployeeViewModel
import com.example.employeeapp.ui.theme.EmployeeAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            EmployeeAppTheme {

                //Create View Model with all dependencies injected
                ViewModelProvider(this)[EmployeeViewModel::class.java]
                val viewModel: EmployeeViewModel = viewModel()

                /*val loginViewModel: LoginViewModel = viewModel<LoginViewModel>(){
                    LoginViewModel(LoginUseCase())
                }*/
                //val profileViewModel: EmployeeViewModel = viewModel<EmployeeViewModel>()
                //val screenTransitionViewModel: EmployeeViewModel = viewModel<EmployeeViewModel>()


                //Render UI
                EmployeeScreen(viewModel)

            }
        }
    }
}


