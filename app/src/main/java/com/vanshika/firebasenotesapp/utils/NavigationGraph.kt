package com.vanshika.firebasenotesapp.utils

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vanshika.firebasenotesapp.ui.theme.screens.LoginScreen
import com.vanshika.firebasenotesapp.ui.theme.screens.NotesScreen
import com.vanshika.firebasenotesapp.ui.theme.screens.RegisterScreen
import com.vanshika.firebasenotesapp.viewmodel.AuthViewModel
import com.vanshika.firebasenotesapp.viewmodel.NotesViewModel

///it define app's navigation route(login,register,notes)

@Composable
fun NavigationGraph(navController: NavHostController = rememberNavController()) {
    val authViewModel = androidx.lifecycle.viewmodel.compose.viewModel<AuthViewModel>()
    val notesViewModel = androidx.lifecycle.viewmodel.compose.viewModel<NotesViewModel>()
    NavHost(navController = navController, startDestination = Screen.Login.route) {
        composable(Screen.Login.route) {
            LoginScreen(navController = navController, viewModel = authViewModel)
        }
        composable(Screen.Register.route) {
            RegisterScreen(navController = navController, viewModel = authViewModel)
        }
        composable(Screen.Notes.route) {
            NotesScreen(navController = navController, viewModel = notesViewModel)
        }
    }
}