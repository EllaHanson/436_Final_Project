package com.finalproject.dnd_tracker.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.finalproject.dnd_tracker.ResViewModel

@Composable
fun HpCard(
    currHp: Int,
    maxHp: Int,
    modifier: Modifier = Modifier,
    onEdit: () -> Unit = {}
) {
    Card() {
        Column(
            modifier = Modifier.padding(40.dp)
        ) {
            Row() {
                Column () {
                    Text(
                        text = "HP",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text(
                        text = "$currHp / $maxHp",
                        style = MaterialTheme.typography.headlineMedium
                    )
                }

                IconButton(onClick = onEdit) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit HP")
                }
            }
        }
    }
}