package com.example.employeeapp.presentation.states

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.employeeapp.R


enum class Types {
    POST,
    NOTIFICATION,
    MENU,
    PROFILE,
    SEARCH,
    LOGIN,
    LOGOUT,
    HOME,
    SETTINGS
}

sealed class Screen(val type: Types, val screenName: Int, val icon: ImageVector) {

    data object Home : Screen(Types.HOME, R.string.home, Icons.Default.Home)
    data object Profile :
        Screen(Types.PROFILE, R.string.profile, Icons.Default.Person)
    data object Search : Screen(Types.SEARCH, R.string.search, Icons.Default.Search)
    data object Menu : Screen(Types.MENU, R.string.menu, Icons.Default.Menu)
    data object Login : Screen(Types.LOGIN, R.string.login, Icons.Default.Face)
    data object Logout : Screen(Types.LOGOUT, R.string.logout, Icons.Default.Clear)
    data object Settings :
        Screen(Types.SETTINGS, R.string.settings, Icons.Default.Settings)
    data object Notification : Screen(Types.NOTIFICATION,
            R.string.notification,
            Icons.Default.Notifications
        )

    data object Post : Screen(Types.POST, R.string.post, Icons.Default.Add)

}