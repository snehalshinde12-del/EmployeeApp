package com.example.employeeapp.presentation.appBars

import android.util.Log
import androidx.compose.material3.DrawerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.employeeapp.R
import com.example.employeeapp.presentation.entryScreen.launchScreen
import com.example.employeeapp.presentation.entryScreen.showBars
import com.example.employeeapp.presentation.states.Screen
import com.example.employeeapp.presentation.states.ScreenChangeEvents
import com.example.employeeapp.presentation.states.ScreenState
import com.example.employeeapp.presentation.utils.APP_ICON
import com.example.employeeapp.presentation.utils.TAG
import com.example.employeeapp.presentation.viewmodel.EmployeeViewModel
import com.example.employeeapp.ui.theme.GreenJC

@Composable
fun TopAppBarCard(
    drawerState: DrawerState,
    viewModel: EmployeeViewModel
) {
    TopAppBarCardRoot(drawerState, viewModel.getScreenState(), viewModel::onScreenTypeAction)
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarCardRoot(
    drawerState: DrawerState,
    screenState: ScreenState,
    onAction: (ScreenChangeEvents) -> Unit,
) {


    val coroutineScope = rememberCoroutineScope()

    Log.d(TAG, "TopAppBarCard")
    if (showBars(screenState.currentScreen)) {

        Log.d(TAG,"TopAppBarCard inside")

        TopAppBar(
            title = {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.titleLarge
                )
            },

            navigationIcon = {

                //Show App icon
                IconButton(onClick = {}) {
                    Icon(
                        painter = painterResource(R.drawable.app_icon),
                        contentDescription = APP_ICON
                    )
                }
            },

            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = GreenJC,
                navigationIconContentColor = Color.White,
                titleContentColor = Color.White,
                actionIconContentColor = Color.White
            ),
            actions = {

                //Show Profile icon
                CreateIconButton(Screen.Profile) {
                    closeDrawer(coroutineScope, drawerState)
                    onAction(ScreenChangeEvents.UpdateScreenState(Screen.Profile))
                    launchScreen(Screen.Profile)
                }

                //Show Search icon
                CreateIconButton(Screen.Search) {
                    closeDrawer(coroutineScope, drawerState)
                    onAction(ScreenChangeEvents.UpdateScreenState(Screen.Search))
                    launchScreen(Screen.Search)
                }

                //Show Menu icon
                CreateIconButton(Screen.Menu) {
                    toggleDrawer(coroutineScope, drawerState)
                }

            }
        )

    }
}

@Composable
fun CreateIconButton(screenType: Screen, onClick: () -> Unit) {
    IconButton(onClick = { onClick() }) {
        Icon(
            imageVector = screenType.icon,
            contentDescription = screenType.type.toString()
        )
    }
}