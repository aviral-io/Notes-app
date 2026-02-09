package com.example.notes_app

import android.R.attr.title
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun quotedetailscreen() {
        Column(modifier = Modifier.fillMaxSize()
            .background(brush = Brush.linearGradient(
                colors = listOf(
                    Color(0x00FFFFFF),
                    Color(0xFF6E6868)
                )
            ))
        ){
            Box(modifier = Modifier.fillMaxSize(),
contentAlignment = Alignment.Center
                ) {
                Column() {
                    TextField(
                        value = "Hello",
                        onValueChange = {},



                        )
                    TextField(
                        value = "Hello",
                        onValueChange = {},

                        )
                }
            }
        }
}