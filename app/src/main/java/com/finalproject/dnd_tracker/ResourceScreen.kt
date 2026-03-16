package com.finalproject.dnd_tracker

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.finalproject.dnd_tracker.ui.AddCardPopup
import com.finalproject.dnd_tracker.ui.DnDAppBar
import com.finalproject.dnd_tracker.ui.HpCard
import com.finalproject.dnd_tracker.ui.HpEditPopup
import com.finalproject.dnd_tracker.ui.ResourceCards

@Composable
fun ResourceScreen(
    character: Character,
    model: ResViewModel,
    navController: NavHostController
) {
    // Look up the character live from the model so HP updates are reflected
    val liveCharacter = model.characters.find { it.id == character.id } ?: character

    var showHpPopup by remember { mutableStateOf(false) }
    var deltaHp by remember { mutableStateOf(0) }
    var isHealing by remember { mutableStateOf(true) }
    var showAddPopup by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            DnDAppBar(
                title = liveCharacter.name,
                canNavigateBack = true,
                onUpClick = { navController.popBackStack() },
                canAdd = true,
                onAddClick = { showAddPopup = true }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            HpCard(
                currHp = liveCharacter.currHp,
                maxHp = liveCharacter.maxHp,
                onEdit = {
                    deltaHp = 0
                    isHealing = true
                    showHpPopup = true
                }
            )

            Text(
                text = liveCharacter.characterClass,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            ResourceCards(
                characterId = liveCharacter.id,
                resources = liveCharacter.resources,
                modifier = Modifier.fillMaxWidth(),
                model = model
            )
        }
    }

    if (showHpPopup) {
        HpEditPopup(
            currNum = deltaHp,
            onCurrNumChange = { newValue -> deltaHp = newValue },
            isHealing = isHealing,
            onIsHealingChange = { isHealing = it },
            onConfirm = {
                model.changeCharHp(liveCharacter.id, deltaHp, isHealing)
                showHpPopup = false
            },
            onDismiss = { showHpPopup = false }
        )
    }

    if (showAddPopup) {
        AddCardPopup(
            resourceOpt = model.resourceOptions,
            initSelected = liveCharacter.resources,
            onConfirm = { showAddPopup = false },
            onDismiss = { showAddPopup = false }
        )
    }
}