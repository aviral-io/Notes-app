package com.example.notes_app

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



@Composable
fun noteitem(
    note: note
) {
    Card(
        shape = RoundedCornerShape(6.dp),
        elevation = CardDefaults.cardElevation(3.dp) ,
        modifier = Modifier.fillMaxWidth().padding(4.dp)
    ){
        Column(
            modifier = Modifier.padding(10.dp)
        ) {
            Text(text = note.title,
                 fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily(
                    Font(R.font.popregg)
                )

            )
            Spacer(modifier = Modifier.height(6.5.dp))
            Text(text = note.content,
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal
,
                fontFamily = FontFamily(
                    Font(R.font.popregg)
                )
            )
        }
    }
}