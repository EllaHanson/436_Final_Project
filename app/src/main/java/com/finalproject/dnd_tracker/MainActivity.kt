package com.finalproject.dnd_tracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.finalproject.dnd_tracker.ui.theme.DnD_TrackerTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.finalproject.dnd_tracker.ui.ResourceCards


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val model: ResViewModel = viewModel()
            val resources = model.resources
            val navController = rememberNavController()


            DnD_TrackerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = "homePage"
                    ) {
                        composable("homePage") {
                            ResourceCards(
                                resources = resources,
                                modifier = Modifier.padding(innerPadding),
                                model = model
                            )
                        }
                        composable("addCardPage") {
                            Text("Page to add Cards")
                        }
                    }


                }
            }
        }

    }
}