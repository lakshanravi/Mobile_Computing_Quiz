package com.example.myapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.myapplication.data.UserDao
import com.example.myapplication.navigation.Routes
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(navController: NavHostController, userDao: UserDao) {
    val scope = rememberCoroutineScope()
    var username by remember { mutableStateOf("") }

    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        Text("Login")
        TextField(username, { username = it }, label = { Text("Username") })
        TextField(password, { password = it }, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation())
        Button({
            scope.launch {
                val user = userDao.login(username, password)
                if (user != null) navController.navigate(Routes.home(user.username))
                else error = "Invalid credentials."
            }
        }) { Text("Login") }
        TextButton({ navController.navigate(Routes.REGISTER) }) { Text("Register") }
        Text(error)
    }
}