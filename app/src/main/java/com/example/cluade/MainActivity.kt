package com.example.cluade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import com.example.cluade.ui.navigation.AppNavigation
import com.example.cluade.ui.theme.CluadeTheme
import com.example.cluade.ui.viewmodel.AppViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: AppViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val temaOscuro = viewModel.temaOscuro.collectAsState()
            CluadeTheme(darkTheme = temaOscuro.value) {
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}