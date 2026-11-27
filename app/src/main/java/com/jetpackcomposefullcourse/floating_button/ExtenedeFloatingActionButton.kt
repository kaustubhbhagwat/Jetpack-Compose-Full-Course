package com.jetpackcomposefullcourse.floating_button

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ExtendedFloatingButtonExample() {

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        ExtendedFloatingActionButton(
            onClick = {},
            content = {
                Text("This is a Fab")
            }
        )
    }
}

@Preview
@Composable
fun ExtendedFloatingButtonExamplePreview() {
    ExtendedFloatingButtonExample()
}

