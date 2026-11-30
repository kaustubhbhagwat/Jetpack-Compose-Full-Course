package com.jetpackcomposefullcourse.navigationdrawer

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.Icons.Default
import androidx.compose.material.icons.filled.Draw
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationDrawerExample() {
    // Fixed: Updated DrawerValue, rememberDrawerState, and Text to use androidx.compose.material3 
    // to match Material 3's ModalNavigationDrawer and ModalDrawerSheet components.
    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed,
    )

    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text("Drawer Title")
                    HorizontalDivider()
                    NavigationDrawerItem(
                        label = { Text("Profile") },
                        selected = false,
                        onClick = {}
                    )
                    NavigationDrawerItem(
                        label = { Text("Setting") },
                        selected = false,
                        onClick = {}
                    )
                    NavigationDrawerItem(
                        label = { Text("About us") },
                        selected = false,
                        onClick = {}
                    )
                    NavigationDrawerItem(
                        label = { Text("Orders") },
                        selected = false,
                        onClick = {}
                    )
                }
            }
        },
        drawerState = drawerState
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Navigation Drawer Example") },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    if (drawerState.isClosed) {
                                        drawerState.open()
                                    } else {
                                        drawerState.close()
                                    }
                                }
                            }
                        ) {
                            Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
                        }
                    })
            }
        ) { innerPadding ->
            Column(modifier = Modifier.padding(innerPadding)) {

            }

        }

    }
}

@Preview
@Composable
fun NavigationDrawerExamplePreview() {
    NavigationDrawerExample()
}