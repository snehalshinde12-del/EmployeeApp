package com.example.employeeapp

import android.app.Application
import androidx.navigation.NavHostController
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class EmployeeApplication : Application() {
    lateinit var navController: NavHostController
    companion object {
        lateinit var instance: EmployeeApplication
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}