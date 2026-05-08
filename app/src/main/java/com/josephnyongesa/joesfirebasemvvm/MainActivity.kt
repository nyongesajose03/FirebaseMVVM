package com.josephnyongesa.joesfirebasemvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.josephnyongesa.joesfirebasemvvm.navigation.AppNavHost
import com.josephnyongesa.joesfirebasemvvm.ui.theme.JoesFirebaseMVVMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JoesFirebaseMVVMTheme {
                AppNavHost()
            }
        }
    }
}
