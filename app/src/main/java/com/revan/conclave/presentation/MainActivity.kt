package com.revan.conclave.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.compose.rememberNavController
import com.revan.conclave.navigation.NavGraph
import com.revan.conclave.navigation.Navigator
import com.revan.conclave.presentation.ui.theme.ConclaveTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject lateinit var navigator: Navigator
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val localLifecycle = LocalLifecycleOwner.current.lifecycle
            ConclaveTheme {
                NavGraph(navController = navController)

                LaunchedEffect(navigator) {
                    navigator.handleNavigation(navController,localLifecycle)
                }
            }

        }
    }
}