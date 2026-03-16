package com.finalproject.dnd_tracker

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.finalproject.dnd_tracker.ui.AddCharacterPopup
import com.finalproject.dnd_tracker.ui.theme.DnD_TrackerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterSelectScreen(
    characters: List<Character>,
    onCharacterSelected: (Character) -> Unit,
    onAddCharacter: (name: String, characterClass: String, maxHp: Int, resources: List<Resource>) -> Unit = { _, _, _, _ -> }
) {
    var showAddPopup by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Your Characters") },
                actions = {
                    IconButton(onClick = { showAddPopup = true }) {
                        Icon(Icons.Default.Add, contentDescription = "Add Character")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(characters) { character ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onCharacterSelected(character) },
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = character.name, style = MaterialTheme.typography.titleLarge)
                        Text(text = character.characterClass, style = MaterialTheme.typography.bodyMedium)
                        Text(text = "${character.resources.size} resources", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }

    if (showAddPopup) {
        AddCharacterPopup(
            onConfirm = { name, characterClass, maxHp, resources ->
                onAddCharacter(name, characterClass, maxHp, resources)
                showAddPopup = false
            },
            onDismiss = { showAddPopup = false }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CharacterSelectPreview() {
    val sampleCharacters = listOf(
        Character(id = 0, name = "Thorin", characterClass = "Barbarian",
            resources = listOf(Resource(name = "Rage", usesLeft = 2, maxUses = 2)),
            currHp = 18, maxHp = 18),
        Character(id = 1, name = "Elara", characterClass = "Druid",
            resources = listOf(Resource(name = "Wildshape", usesLeft = 3, maxUses = 3)),
            currHp = 9, maxHp = 12)
    )
    DnD_TrackerTheme {
        CharacterSelectScreen(characters = sampleCharacters, onCharacterSelected = {})
    }
}