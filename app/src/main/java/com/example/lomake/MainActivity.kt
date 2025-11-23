package com.example.lomake

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lomake.ui.theme.LomakeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LomakeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Login(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Login (modifier: Modifier = Modifier) {
    val loginModifier: Modifier = Modifier.fillMaxWidth()
    var usernameInput: String by remember { mutableStateOf("") }
    var passwordInput: String by remember { mutableStateOf("") }
    var helloText: Boolean by remember { mutableStateOf(false) }
    var isLoggedIn: Boolean by remember { mutableStateOf(false) }


    Column (
        modifier = modifier.fillMaxWidth().padding(8.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Login",
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.titleLarge
        )
        OutlinedTextField(
            value = usernameInput,
            onValueChange = {usernameInput = it},
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color(0xFF625b71),
                unfocusedIndicatorColor = Color.Gray,
                cursorColor = Color.DarkGray,
                focusedTextColor = Color(0xFF625b71)
            ),
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Password icon"
                )},
            label = { Text("Username",
                        style = MaterialTheme.typography.labelSmall)
                    },
            modifier = loginModifier,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )
        OutlinedTextField(
            value = passwordInput,
            onValueChange = {passwordInput = it},
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color(0xFF625b71),
                unfocusedIndicatorColor = Color.Gray,
                cursorColor = Color.DarkGray,
                focusedTextColor = Color(0xFF625b71)
            ),
            trailingIcon = {
                Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = "Password icon"
            )},
            label = { Text("Password",
                            style = MaterialTheme.typography.labelSmall,
                )
                    },
            modifier = loginModifier,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )
        if (!isLoggedIn) {
            Button(
                onClick = { if (usernameInput.isNotEmpty() && passwordInput.isNotEmpty()) {
                    helloText = true
                    isLoggedIn = true
                } },
                modifier = Modifier.padding(16.dp),

                ) {
                Text(
                    "Submit",
                    fontSize = 16.sp,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
        if (helloText && usernameInput.isNotEmpty() && passwordInput.isNotEmpty()) {
            Text(text = "Hello, $usernameInput!",
                style = MaterialTheme.typography.titleLarge,
                fontSize = 24.sp,
                modifier = Modifier.padding(18.dp))
            Button(
                onClick = { helloText = false
                            isLoggedIn = false
                            usernameInput = ""
                            passwordInput = ""
                          },
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Logout",
                    fontSize = 16.sp,
                    modifier = Modifier.padding(8.dp))
            }
        }

    }

}