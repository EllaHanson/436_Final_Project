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


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val model: ResViewModel = viewModel()
            val resources = model.resources

            DnD_TrackerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ResourceCards(
                        resources = resources,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }




    }
}


@Composable
fun ResourceCards(
    resources: List<Resource>,
    modifier: Modifier
) {
    Column(
        modifier = modifier.padding(16.dp)
    ) {
        Text("DnD Tracker")
        resources.forEach { resource ->
            Text("${resource.name}: ${resource.usesLeft} / ${resource.maxUses}")
        }
    }


}