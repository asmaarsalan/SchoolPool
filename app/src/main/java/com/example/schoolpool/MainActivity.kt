package com.example.schoolpool

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.schoolpool.ui.navigation.SetupNavGraph
import com.example.schoolpool.ui.theme.FinalProjectFall26Theme
import androidx.lifecycle.ViewModelProvider
import com.example.schoolpool.viewmodel.LocationViewModel
import com.example.schoolpool.viewmodel.AuthViewModel
import com.example.schoolpool.viewmodel.FirestoreViewModel
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ViewModelProvider(this)[LocationViewModel::class.java]

        enableEdgeToEdge()
        setContent {
            FinalProjectFall26Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SetupNavGraph(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
