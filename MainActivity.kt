package com.example.loginpage

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.loginpage.ui.theme.LoginPageTheme
import java.nio.file.WatchEvent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginPageTheme {
                Login()
            }
        }
    }
}

@Composable

fun Login() {

    var name by remember { mutableStateOf("") }
    var reg by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .padding(paddingValues),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(text = "Login Page", style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(30.dp)
                )

            TextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Enter Name") },
                modifier = Modifier.fillMaxWidth().padding(10.dp)
            )
            TextField(
                value = reg,
                onValueChange = { reg = it },
                label = { Text("Enter Registration No") },
                modifier = Modifier.fillMaxWidth().padding(10.dp)
            )

            TextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Enter Email") },
                modifier = Modifier.fillMaxWidth().padding(10.dp)
            )
            Row {
                Button(
                    onClick = {

                        val context = null
                        Toast.makeText(context,"Page is submitted", Toast.LENGTH_SHORT).show()
                    },
                    modifier=Modifier.padding(35.dp)
                ) {
                    Text("Submit")
                }
                Button(
                    onClick = {},
                    modifier=Modifier.padding(35.dp)

                ) {
                    Text("Reset")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LoginPageTheme {
        Login()
    }
}
