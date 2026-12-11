package com.example.airapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.airapp.data.local.entity.UserEntity
import com.example.airapp.ui.screens.CustomerRoute
import com.example.airapp.ui.screens.LoginRoute
import com.example.airapp.ui.theme.AirAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val appContainer = (application as airAppApplication).appContainer
        setContent {
            AirAppTheme {
                var currentUser by remember { mutableStateOf<UserEntity?>(null) }
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val user = currentUser
                    if (user == null) {
                        LoginRoute(
                            userRepository = appContainer.userRepository,
                            modifier = Modifier.padding(innerPadding),
                            onLoginSuccess = { loggedInUser ->
                                currentUser = loggedInUser
                            }
                        )
                    } else {
                        CustomerRoute(
                            customerRepository = appContainer.customerRepository,
                            userName = user.name,
                            userRole = user.role.name,
                            modifier = Modifier.padding(innerPadding),
                            onLogout = {
                                currentUser = null
                            }
                        )
                    }
                }
            }
        }
    }
}