package com.example.praktikum14firebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.praktikum14firebase.ui.theme.Praktikum14FirebaseTheme
import com.example.praktikum14firebase.view.controllNavigasi.DataSiswaApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Praktikum14FirebaseTheme {
                DataSiswaApp()
            }
        }
    }
}
