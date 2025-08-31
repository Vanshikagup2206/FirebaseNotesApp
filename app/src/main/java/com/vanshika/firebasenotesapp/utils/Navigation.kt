package com.vanshika.firebasenotesapp.utils

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Notes : Screen("notes")
}