package com.example.belajarkotlin.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.activity.compose.BackHandler

@Composable
fun DaftarScreen(onKembaliClick: () -> Unit = {}) {
    var email by remember { mutableStateOf("") }
    var password by remember {mutableStateOf("") }
    var pesanStatus by remember { mutableStateOf("") }
    // ----- tombol back ----
    BackHandler {
        onKembaliClick()
    }
    
    val warnaTeks = MaterialTheme.colorScheme.onBackground
    val warnaAksen = MaterialTheme.colorScheme.primary
    val warnaBiru = Color(0xff1976D2)
    
    val warnaKotak = OutlinedTextFieldDefaults.colors(
        focusedTextColor = warnaTeks,
        unfocusedTextColor = warnaTeks,
        focusedBorderColor = warnaAksen,
        unfocusedBorderColor = warnaTeks.copy(alpha = 0.5f),
        focusedLabelColor = warnaAksen,
        unfocusedLabelColor = warnaTeks.copy(alpha = 0.7f),
        cursorColor = warnaAksen
    )
    
    //------ Wadah Layar -----
    Column(
        modifier = Modifier
             .fillMaxSize()
             .background(MaterialTheme.colorScheme.background)
             .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // ------ judul ----
        Text(
            text = "Daftar",
            color = warnaTeks,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(28.dp))
        
        // ------ kotak email ----
        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                pesanStatus = ""
            },
            label = { Text("email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = warnaKotak
        )
        Spacer(modifier = Modifier.height(14.dp))
        
        // -----kotak password -----
        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                pesanStatus = ""
            },
            label = {Text("password") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            colors = warnaKotak
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        // ------- tombol daftar -----
        Button(
            onClick = {
                pesanStatus = "Fitur daftar belum di hubungkan."
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = warnaBiru,
                contentColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Daftar")
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        // ------ tombol google -----
        Button(
            onClick = {
                pesanStatus = "Daftar Google belum di hubungkan."
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Color.Black
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(RoundedCornerShape(50))
                    .background(warnaBiru),
                contentAlignment = Alignment.Center
            ) {
                Text("G",color = Color.White, fontSize = 13.sp)
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text("Daftar dengan Google")
        }
        // ------ pesan -----
        if (pesanStatus.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = pesanStatus, color = warnaAksen, fontSize = 13.sp)
        }
    }
    
}
