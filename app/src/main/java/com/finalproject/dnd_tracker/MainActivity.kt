package com.finalproject.dnd_tracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.finalproject.dnd_tracker.ui.theme.DnD_TrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val model: ResViewModel = viewModel()
            val resources = model.resourceOptions
            val navController = rememberNavController()

            DnD_TrackerTheme {
                AppNavHost(
                    navController = navController,
                    model = model,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
fun AppNavHost(
    navController: NavHostController,
    model: ResViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "character_select",
        modifier = modifier
    ) {
        composable("character_select") {
            CharacterSelectScreen(
                characters = model.characters,
                onCharacterSelected = { character ->
                    navController.navigate("resources/${character.id}")
                }
            )
        }
        composable("resources/{characterId}") { backStackEntry ->
            val characterId = backStackEntry.arguments?.getString("characterId")?.toInt()
            val character = model.characters.first { it.id == characterId }
            ResourceScreen(
                character = character,
                model = model,
                navController = navController
            )
        }
    }
}