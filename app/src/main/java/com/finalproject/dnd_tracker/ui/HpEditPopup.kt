package com.finalproject.dnd_tracker.ui

import android.widget.NumberPicker
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView

@Composable
fun HpEditPopup(
    currNum: Int,
    onCurrNumChange: (Int) -> Unit,
    isHealing: Boolean,
    onIsHealingChange: (Boolean) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit HP") },
        text = {
            Column(modifier = Modifier.padding(top = 8.dp)) {
                TextButton(onClick = { onIsHealingChange(!isHealing) }) {
                    if (isHealing) {
                        Text("Mode: Heal")
                    }
                    else {
                        Text("Mode: Hurt")
                    }
                }

                AndroidView(
                    factory = { context ->
                        NumberPicker(context).apply {
                            minValue = 0
                            maxValue = 100
                            value = currNum
                            setOnValueChangedListener { _, _, newVal ->
                                onCurrNumChange(newVal)
                            }
                        }
                    }
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("Confirm")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}