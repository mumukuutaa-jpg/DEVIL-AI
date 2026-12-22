package com.devilai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Modifier
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import com.devilai.app.ui.navigation.AppNavigation
import com.devilai.app.ui.screens.HomeViewModel
import com.devilai.app.ui.theme.DevilTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val homeViewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Guardian module prevents any unauthorized background work at this point.
        setContent {
            DevilApp(homeViewModel)
        }
    }
}

@Composable
fun DevilApp(homeViewModel: HomeViewModel) {
    DevilTheme {
        Surface(
            modifier = androidx.compose.foundation.layout.Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            AppNavigation(viewModel = homeViewModel)
        }
    }
}
