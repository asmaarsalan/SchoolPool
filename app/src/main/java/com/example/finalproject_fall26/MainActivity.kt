package com.example.finalproject_fall26

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.finalproject_fall26.ui.navigation.SetupNavGraph
import com.example.finalproject_fall26.ui.theme.FinalProjectFall26Theme
import androidx.lifecycle.ViewModelProvider
import com.example.finalproject_fall26.viewmodel.LocationViewModel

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
