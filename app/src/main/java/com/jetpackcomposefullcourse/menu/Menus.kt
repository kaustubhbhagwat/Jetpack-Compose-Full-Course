package com.jetpackcomposefullcourse.menu

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DropDownMenuExample() {
    var expanded by remember {
        mutableStateOf(false)
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopEnd) {
        Box(
            modifier = Modifier
                .padding(16.dp)
        ) {
            IconButton(onClick = { expanded = !expanded }) {
                Icon(Icons.Default.MoreVert, contentDescription = "Menu")
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                DropdownMenuItem(
                    text = { Text("Profile") },
                    trailingIcon = {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = "Person Icon"
                        )
                    },
                    onClick = { expanded = false },
                )
                HorizontalDivider()
                DropdownMenuItem(
                    text = { Text("Setting") },
                    trailingIcon = {
                        Icon(
                            Icons.Default.Settings,
                            contentDescription = "Settings Icon"
                        )
                    },
                    onClick = { expanded = false },
                )

                HorizontalDivider()
                DropdownMenuItem(
                    text = { Text("About us") },
                    trailingIcon = {
                        Icon(
                            Icons.Default.AccountBox,
                            contentDescription = "Settings Icon"
                        )
                    },
                    onClick = { expanded = false },
                )
            }
        }
    }
}

@Preview
@Composable
fun DropDownMenuExamplePreview() {
    DropDownMenuExample()
}
