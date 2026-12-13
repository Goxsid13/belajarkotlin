package com.example.belajarkotlin.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit = {},
    onForgotPasswordClick: () -> Unit = {},
    onGoogleLoginClick: () -> Unit = {}
) {
    var email by remember { mutableStateOf("admin") }
    var password by remember { mutableStateOf("12345678") }
    var pesanStatus by remember { mutableStateOf("") }
    
    var latarLayar = MaterialTheme.colorScheme.background
    var warnaTeks = MaterialTheme.colorScheme.onBackground
    var warnaAksen = MaterialTheme.colorScheme.primary
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(latarLayar)
            .padding(horizontal = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Selamat Datang",
                color = warnaTeks,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(28.dp))

            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    pesanStatus = ""
                },
                label = { Text("Email") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = warnaTeks,
                    unfocusedTextColor = warnaTeks,
                    focusedBorderColor = warnaAksen,
                    unfocusedBorderColor = warnaTeks.copy(alpha = 0.5f),
                    focusedLabelColor = warnaAksen,
                    unfocusedLabelColor = warnaTeks.copy(alpha = 0.7f),
                    cursorColor = warnaAksen
                )
            )

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    pesanStatus = ""
                },
                label = { Text("Password") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = warnaTeks,
                    unfocusedTextColor = warnaTeks,
                    focusedBorderColor = warnaAksen,
                    unfocusedBorderColor = warnaTeks.copy(alpha = 0.5f),
                    focusedLabelColor = warnaAksen,
                    unfocusedLabelColor = warnaTeks.copy(alpha = 0.7f),
                    cursorColor = warnaAksen
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Lupa sandi",
                    color = warnaTeks.copy(alpha = 0.8f),
                    fontSize = 13.sp,
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .clickable {
                            pesanStatus = "Fitur lupa sandi belum dihubungkan."
                            onForgotPasswordClick()
                        }
                        .padding(vertical = 4.dp)
                )
            }

            if (pesanStatus.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = pesanStatus,
                    color = warnaAksen,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedButton(
                onClick = {
                    if (email == "admin" && password == "12345678") {
                        pesanStatus = "Login berhasil!"
                        onLoginSuccess()
                    } else {
                        pesanStatus = "Email atau password belum sesuai (admin / 12345678)."
                    }
                    onGoogleLoginClick()
                },
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, warnaTeks.copy(alpha = 0.6f)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color.Transparent,
                    contentColor = warnaTeks
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(22.dp)
                            .clip(RoundedCornerShape(50))
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "G",
                            color = Color.Black,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        text = "login by  google",
                        color = warnaTeks,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}
    
