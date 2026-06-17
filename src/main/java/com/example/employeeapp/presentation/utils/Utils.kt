package com.example.employeeapp.presentation.utils

import android.content.Context
import android.widget.Toast

const val TAG: String = "Snehal"

//ContentDescription
const val APP_ICON: String = "AppIcon"
const val ADD_SAMPLE: String = "Button to add sample data"

//Toast messages
const val CREATE_REEL: String = "Create a Reel Clicked"
const val LOGOUT_SUCCESS: String = "Logout Successful..."
const val GO_LIVE: String = "Go Live Clicked"
const val AGE_BUTTON: String = "age button"


class Utils {
    companion object {
        fun showToast(context: Context, string: String) {
            Toast.makeText(
                context,
                string,
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun validatePassword(input: String?): String {
        if (input == null) {
            throw IllegalArgumentException("Input string is null")
        }
        when {
            input.isBlank() -> {
                return "Password is required here"
            }

            input.length < 6 -> {
                return "Length of password should be greater than 6"
            }

            input.length > 15 -> {
                return "Length of password should be less than 15"
            }

            else -> {
                return "Valid"
            }
        }
    }

}