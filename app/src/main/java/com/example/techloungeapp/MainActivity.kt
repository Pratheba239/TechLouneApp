package com.example.techloungeapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TechLoungeApp()
        }
    }
}

@Composable
fun TechLoungeApp() {

    var studentCount by remember { mutableStateOf(0) }
    val maxCapacity = 50
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Students Inside: $studentCount",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 40.dp)
        )

        Button(
            onClick = {
                if (studentCount < maxCapacity) {
                    studentCount++
                    Toast.makeText(
                        context,
                        "Checked In Successfully",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    Toast.makeText(
                        context,
                        "Tech Lounge is Full!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp)
        ) {
            Text("Check In")
        }

        Button(
            onClick = {
                if (studentCount > 0) {
                    studentCount--
                    Toast.makeText(
                        context,
                        "Checked Out Successfully",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    Toast.makeText(
                        context,
                        "No students inside!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Check Out")
        }
    }
}
