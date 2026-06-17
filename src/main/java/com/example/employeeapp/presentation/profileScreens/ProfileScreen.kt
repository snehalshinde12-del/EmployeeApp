package com.example.employeeapp.presentation.profileScreens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.employeeapp.R
import com.example.employeeapp.presentation.states.ProfileEvents
import com.example.employeeapp.presentation.states.ProfileState
import com.example.employeeapp.presentation.viewmodel.EmployeeViewModel
import com.example.employeeapp.ui.theme.GreenJC


@Preview
@Composable
private fun ProfilePreview() {
    //ProfileScreen(modifier)
}

@Composable
fun ProfileScreen(viewModel: EmployeeViewModel) {
    ProfileScreenRoot( viewModel.getProfileState(), viewModel::onProfileAction)
}

@Composable
fun ProfileScreenRoot(profileState: ProfileState, onAction: (ProfileEvents) -> Unit) {

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = stringResource(R.string.profile), fontSize = 30.sp, color = GreenJC)
            Button(onClick = {onAction(ProfileEvents.UpdateCount)}) {
                Text(text = "Start Counter")
            }
            Text(text = profileState.countervalue.toString(), fontSize = 60.sp, color = GreenJC)

        }
    }
}