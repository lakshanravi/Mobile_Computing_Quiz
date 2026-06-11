package com.example.myapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.myapplication.data.User
import com.example.myapplication.data.UserDao
import com.example.myapplication.navigation.Routes
import kotlinx.coroutines.launch

@Composable
fun RegisterScreen(navController: NavHostController, userDao: UserDao) {
    val scope = rememberCoroutineScope()
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        Text("Register")
        TextField(username, { username = it }, label = { Text("Username") })
        TextField(email, { email = it }, label = { Text("Email") })
        TextField(password, { password = it }, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation())
        Button({
            scope.launch {
                userDao.insertUser(User(username = username, email = email, password = password))
                message = "Registered!"
                navController.navigate(Routes.LOGIN)
            }
        }) { Text("Register") }
        TextButton({ navController.popBackStack() }) { Text("Back to Login") }
        Text(message)
    }
}