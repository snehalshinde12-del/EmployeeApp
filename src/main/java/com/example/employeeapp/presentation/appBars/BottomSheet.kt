package com.example.employeeapp.presentation.appBars

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.employeeapp.R
import com.example.employeeapp.presentation.entryScreen.launchScreen
import com.example.employeeapp.presentation.states.LoadEmployeeEvents
import com.example.employeeapp.presentation.states.Screen
import com.example.employeeapp.presentation.states.ScreenChangeEvents
import com.example.employeeapp.presentation.utils.CREATE_REEL
import com.example.employeeapp.presentation.utils.GO_LIVE
import com.example.employeeapp.presentation.utils.Utils
import com.example.employeeapp.presentation.viewmodel.EmployeeViewModel
import com.example.employeeapp.ui.theme.GreenJC

@Composable
fun BottomSheetCard(
    showBottomSheet: MutableState<Boolean>,
    viewModel: EmployeeViewModel
) {
    BottomSheetCardRoot(showBottomSheet, viewModel::onScreenTypeAction, viewModel::onLoadEmployeeAction)
}


@Composable
fun BottomSheetCardRoot(
    showBottomSheet: MutableState<Boolean>,
    onAction: (ScreenChangeEvents) -> Unit,
    onLoadingAction: (LoadEmployeeEvents) -> Unit
) {
    val context = LocalContext.current.applicationContext

    Column(
        verticalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier
            .padding(18.dp)
            .fillMaxWidth()
    ) {
        BottomSheetItem(
            Icons.Default.ThumbUp, stringResource(R.string.add_post)
        ) {
            showBottomSheet.value = false
            onAction(ScreenChangeEvents.UpdateScreenState(Screen.Post))
            launchScreen(Screen.Post)
        }

        BottomSheetItem(
            Icons.Default.Star, stringResource(R.string.add_sample_contact)
        ) {
            showBottomSheet.value = false
            onLoadingAction(LoadEmployeeEvents.InsertSampleEmployee)
        }

        BottomSheetItem(
            Icons.Default.PlayArrow, stringResource(R.string.create_reel)
        ) {
            showBottomSheet.value = false
            onLoadingAction(LoadEmployeeEvents.AddEmployee)
            Utils.showToast(context, CREATE_REEL)
        }

        BottomSheetItem(
            Icons.Default.Favorite, stringResource(R.string.go_live)
        ) {
            showBottomSheet.value = false
            Utils.showToast(context, GO_LIVE)
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShowBottomSheet(
    showBottomSheet: MutableState<Boolean>,
    viewModel: EmployeeViewModel
) {
    val sheetState = rememberModalBottomSheetState()

    if (showBottomSheet.value) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet.value = false },
            sheetState = sheetState
        ) {
            BottomSheetCard(showBottomSheet, viewModel)
        }
    }
}

@Composable
fun BottomSheetItem(icon: ImageVector, title: String, onclick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.clickable { onclick() }) {
        Icon(imageVector = icon, contentDescription = title)
        Text(text = title, color = GreenJC, fontSize = 25.sp)
    }
}