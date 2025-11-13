package com.example.consumo_apis

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.consumo_apis.ui.theme.ConsumoapisTheme
import com.example.consumo_apis.ui.theme.screens.PostScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // permite que la app dibuje debajo de la barra del sistema
        WindowCompat.setDecorFitsSystemWindows(window,false)
        setContent {
                ConsumoapisTheme {
                    // inyectar view model
                    val postViewModel : com.example.consumo_apis.viewmodel.PostViewModel= viewModel()

                    // lamamos a la pantalla principal y pasamos el view model
                    PostScreen(viewModel = postViewModel)

                }
        }
    }

}


