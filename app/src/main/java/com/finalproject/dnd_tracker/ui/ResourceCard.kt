package com.finalproject.dnd_tracker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.finalproject.dnd_tracker.ResViewModel
import com.finalproject.dnd_tracker.Resource
import kotlin.collections.forEach

@Composable
fun ResourceCards(
    characterId: Int,
    resources: List<Resource>,
    modifier: Modifier,
    model: ResViewModel
) {
    Column() {
        resources.forEach { resource ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp)
            ) {
                Column(
                    modifier = Modifier.padding(10.dp)
                ) {
                    var showPopup by remember { mutableStateOf(false) }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            resource.name,
                            style = MaterialTheme.typography.titleLarge
                        )
                        IconButton(
                            onClick = { showPopup = true },
                            modifier = Modifier.padding(top = 2.dp)
                        ) {
                            Icon(imageVector = Icons.Filled.Info, contentDescription = "Info")
                        }
                    }
                    Row() {
                        val usedNum = resource.maxUses - resource.usesLeft
                        for (i in 1..usedNum) {
                            Checkbox(
                                checked = true,
                                onCheckedChange = {
                                    model.changeResUsesLeft(
                                        characterId,
                                        resource.name,
                                        (resource.usesLeft + 1)
                                    )
                                }
                            )
                        }

                        for (i in 1..resource.usesLeft) {
                            Checkbox(
                                checked = false,
                                onCheckedChange = {
                                    model.changeResUsesLeft(
                                        characterId,
                                        resource.name,
                                        (resource.usesLeft - 1)
                                    )
                                }
                            )
                        }
                    }

                    if (showPopup) {
                        AlertDialog(
                            onDismissRequest = { showPopup = false },
                            title = { Text(resource.name) },
                            text = { Text("Total Uses: ${resource.maxUses}") },
                            confirmButton = {
                                TextButton(onClick = { showPopup = false }) {
                                    Text("Done")
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}