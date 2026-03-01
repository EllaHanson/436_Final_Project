package com.finalproject.dnd_tracker.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.finalproject.dnd_tracker.Resource

@Composable
fun AddCardPopup(
    resourceOpt: List<Resource>,
    initSelected: List<Resource>,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    val selected = remember { initSelected.toMutableList() }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Resource Cards") },
        text = {
            Column {
                resourceOpt.forEach { option ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = false,
                            onCheckedChange = { }
                        )

                        Text(option.name)
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onConfirm) { Text("Add") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}