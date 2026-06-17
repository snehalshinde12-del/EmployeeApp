package com.example.employeeapp.presentation.appBars

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.employeeapp.presentation.entryScreen.launchScreen
import com.example.employeeapp.presentation.entryScreen.showBars
import com.example.employeeapp.presentation.states.Screen
import com.example.employeeapp.presentation.states.ScreenChangeEvents
import com.example.employeeapp.presentation.states.ScreenState
import com.example.employeeapp.presentation.utils.ADD_SAMPLE
import com.example.employeeapp.presentation.viewmodel.EmployeeViewModel
import com.example.employeeapp.ui.theme.GreenJC

@Composable
fun BottomAppBarCard(
    showBottomSheet: MutableState<Boolean>,
    viewModel: EmployeeViewModel
) {
    BottomAppBarCardRoot(showBottomSheet, viewModel.getScreenState(), viewModel::onScreenTypeAction)
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomAppBarCardRoot(
    showBottomSheet: MutableState<Boolean>,
    screenState: ScreenState,
    onAction: (ScreenChangeEvents) -> Unit,
) {
    if (showBars(screenState.currentScreen)) {

        BottomAppBar(containerColor = GreenJC) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                //Home Button on bottom bar
                AddIconButton(
                    Screen.Home,
                    screenState.currentScreen == Screen.Home
                ) {
                    onAction(ScreenChangeEvents.UpdateScreenState(Screen.Home))
                    launchScreen(Screen.Home)
                }

                //Search Button on bottom bar
                AddIconButton(
                    Screen.Search,
                    screenState.currentScreen == Screen.Search
                ) {
                    onAction(ScreenChangeEvents.UpdateScreenState(Screen.Search))
                    launchScreen(Screen.Search)
                }

                //Open Button on bottom bar
                AddFloatingIcon(onClick = { showBottomSheet.value = true })

                //Notification Button on bottom bar
                AddIconButton(
                    Screen.Notification,
                    screenState.currentScreen == Screen.Notification
                ) {
                    onAction(ScreenChangeEvents.UpdateScreenState(Screen.Notification))
                    launchScreen(Screen.Notification)
                }

                //Profile Button on bottom bar
                AddIconButton(
                    Screen.Profile,
                    screenState.currentScreen == Screen.Profile
                ) {
                    onAction(ScreenChangeEvents.UpdateScreenState(Screen.Profile))
                    launchScreen(Screen.Profile)
                }
            }
        }
    }
}

@Composable
fun AddFloatingIcon(onClick: () -> Unit) {
    Box(
        modifier = Modifier.padding(10.dp),
        contentAlignment = Alignment.Center,
    ) {
        FloatingActionButton(
            onClick = { onClick() }) {
            Icon(imageVector = Icons.Default.Add, contentDescription = ADD_SAMPLE, tint = GreenJC)
        }
    }
}


@Composable
fun AddIconButton(
    screenType: Screen,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    IconButton(onClick = { onClick() }) {
        Icon(
            imageVector = screenType.icon,
            stringResource(screenType.screenName),
            Modifier.size(30.dp),
            tint = if (isSelected) Color.White else Color.LightGray
        )
    }
}
