package com.example.employeeapp.presentation.entryScreen

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.employeeapp.EmployeeApplication
import com.example.employeeapp.presentation.appBars.BottomAppBarCard
import com.example.employeeapp.presentation.appBars.ShowBottomSheet
import com.example.employeeapp.presentation.appBars.ShowNavigationDrawer
import com.example.employeeapp.presentation.appBars.TopAppBarCard
import com.example.employeeapp.presentation.functionalScreens.NewPostScreen
import com.example.employeeapp.presentation.functionalScreens.NotificationScreen
import com.example.employeeapp.presentation.functionalScreens.SearchScreen
import com.example.employeeapp.presentation.functionalScreens.SettingsScreen
import com.example.employeeapp.presentation.loadEmployeeScreens.HomeScreen
import com.example.employeeapp.presentation.loginScreens.LoginScreen
import com.example.employeeapp.presentation.profileScreens.ProfileScreen
import com.example.employeeapp.presentation.states.Screen
import com.example.employeeapp.presentation.states.Types
import com.example.employeeapp.presentation.utils.TAG
import com.example.employeeapp.presentation.viewmodel.EmployeeViewModel
import com.example.employeeapp.ui.theme.PurpleGrey80

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeScreen(viewModel: EmployeeViewModel) {

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val showBottomSheet = remember { mutableStateOf(false)}

    EmployeeApplication.instance.navController = rememberNavController()

    Scaffold(
        topBar = {
            TopAppBarCard(drawerState, viewModel)
        },

        bottomBar = {
            BottomAppBarCard(showBottomSheet, viewModel)
        }

    ) { paddingValues ->
        Surface(Modifier.padding(paddingValues).background(PurpleGrey80)) {
            CreateNavHost( viewModel)
            ShowNavigationDrawer(drawerState, viewModel)
            ShowBottomSheet(showBottomSheet, viewModel)
        }
    }
}

@Composable
fun CreateNavHost(viewModel: EmployeeViewModel) {
    NavHost(
        navController = EmployeeApplication.instance.navController,
        startDestination = Types.LOGIN.toString()
    ) {
        composable(Types.HOME.toString()) { HomeScreen( viewModel) }
        composable(Types.PROFILE.toString()) { ProfileScreen(viewModel) }
        composable(Types.SEARCH.toString()) { SearchScreen() }
        composable(Types.NOTIFICATION.toString()) { NotificationScreen() }
        composable(Types.SETTINGS.toString()) { SettingsScreen() }
        composable(Types.POST.toString()) { NewPostScreen() }
        composable(Types.LOGIN.toString()) { LoginScreen(viewModel) }
    }
}

fun launchScreen(screen: Screen) {
    val navigationController = EmployeeApplication.instance.navController
    navigationController.navigate(screen.type.toString()) {
        popUpTo(0)
    }
}

fun showBars(screen: Screen): Boolean {
    Log.d(TAG, "screen type = ${screen.screenName}")
    return screen.type != Types.LOGIN
}