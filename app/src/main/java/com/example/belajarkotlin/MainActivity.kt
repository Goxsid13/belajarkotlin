package com.example.belajarkotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.example.belajarkotlin.ui.screens.DaftarScreen 
import com.example.belajarkotlin.ui.screens.LoginScreen
import com.example.belajarkotlin.ui.theme.LoginTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginTheme {
                var layar by remember { mutableStateOf("login") }
                if (layar == "login") {
                    LoginScreen(onDaftarClick = {layar = "daftar" } )
                }
                else{
                    DaftarScreen(onKembaliClick = {layar = "login"})
                }
                
            }
        }
    }
}
