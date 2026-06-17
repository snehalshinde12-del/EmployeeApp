package com.example.employeeapp.presentation.appBars

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.DrawerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.employeeapp.R
import com.example.employeeapp.presentation.entryScreen.launchScreen
import com.example.employeeapp.presentation.states.LoginEvents
import com.example.employeeapp.presentation.states.Screen
import com.example.employeeapp.presentation.states.ScreenChangeEvents
import com.example.employeeapp.presentation.utils.LOGOUT_SUCCESS
import com.example.employeeapp.presentation.utils.Utils
import com.example.employeeapp.presentation.viewmodel.EmployeeViewModel
import com.example.employeeapp.ui.theme.GreenJC
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ShowNavigationDrawer(
    drawerState: DrawerState,
    viewModel: EmployeeViewModel
) {
    ShowNavigationDrawerRoot(drawerState, viewModel::onLoginAction, viewModel::onScreenTypeAction)
}
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ShowNavigationDrawerRoot(
    drawerState: DrawerState,
    onLoginAction: (LoginEvents) -> Unit,
    onAction: (ScreenChangeEvents) -> Unit
) {
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current.applicationContext

    if (drawerState.isOpen) {

        ModalNavigationDrawer(
            drawerState = drawerState,
            gesturesEnabled = true,
            drawerContent = {
                ModalDrawerSheet(
                    drawerContainerColor = Color.White,
                    modifier = Modifier.height(500.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(GreenJC)
                            .height(30.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = stringResource(R.string.menu), color = Color.White)
                    }

                    HorizontalDivider(Modifier, DividerDefaults.Thickness, Color.Red)

                    //Home Item
                    CreateDrawerItem(
                        Screen.Home
                    ) {
                        closeDrawer(coroutineScope, drawerState)
                        onAction(ScreenChangeEvents.UpdateScreenState(Screen.Home))
                        launchScreen(Screen.Home)
                    }

                    //Setting Item
                    CreateDrawerItem(
                        Screen.Settings
                    ) {
                        closeDrawer(coroutineScope, drawerState)
                        onAction(ScreenChangeEvents.UpdateScreenState(Screen.Settings))
                        launchScreen(Screen.Settings)
                    }

                    //Profile Item
                    CreateDrawerItem(
                        Screen.Profile
                    ) {
                        closeDrawer(coroutineScope, drawerState)
                        onAction(ScreenChangeEvents.UpdateScreenState(Screen.Profile))
                        launchScreen(Screen.Profile)
                    }

                    //Logout Item
                    CreateDrawerItem(
                        Screen.Logout
                    ) {
                        onLoginAction(LoginEvents.OnLogoutClicked)
                        closeDrawer(coroutineScope, drawerState)
                        onAction(ScreenChangeEvents.UpdateScreenState(Screen.Login))
                        launchScreen(Screen.Login)
                        Utils.showToast(context, LOGOUT_SUCCESS)
                    }
                }
            }
        ) {
        }
    }
}

@Composable
fun CreateDrawerItem(
    screenType: Screen,
    onClick: () -> Unit
) {
    NavigationDrawerItem(
        label = {
            Text(
                text = stringResource(screenType.screenName),
                color = GreenJC,
                fontSize = 20.sp
            )
        },
        onClick = { onClick() },
        selected = false,
        icon = { Icon(imageVector = screenType.icon, contentDescription = screenType.type.toString()) })
}

fun closeDrawer(coroutineScope: CoroutineScope, drawerState: DrawerState) {
    coroutineScope.launch {
        if (drawerState.isOpen)
            drawerState.close()
    }
}

fun toggleDrawer(coroutineScope: CoroutineScope, drawerState: DrawerState) {
    coroutineScope.launch {
        if (drawerState.isClosed)
            drawerState.open()
        else
            drawerState.close()
    }
}