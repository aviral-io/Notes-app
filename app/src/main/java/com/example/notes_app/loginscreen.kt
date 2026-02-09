package com.example.notes_app

import android.R.attr.shape
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController


@Composable
fun loginscreen(navController: NavController) {
    Box(
        modifier = Modifier.fillMaxSize().background(color = Color(0xfffffffff)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.size(250.dp).fillMaxWidth().align(alignment = Alignment.CenterHorizontally)
                    .offset(y = -50.dp),

            )
            var emaill by remember { mutableStateOf("") }
            var checkk by remember { mutableStateOf(false) }
            var passwordd by remember { mutableStateOf("") }
            var errorMessage by remember { mutableStateOf("") }
            OutlinedTextField(
                value = emaill,
                onValueChange = {emaill = it},
                label = {Text("Email")},
                shape = RoundedCornerShape(12.dp)
                )
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedTextField(
                value = passwordd,
                onValueChange = {passwordd = it},
                label = {Text("Password")},
                shape = RoundedCornerShape(12.dp),
            )
            Spacer(modifier = Modifier.height(25.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.offset(x = -10.dp)
            ){Checkbox(
                checked = checkk,
                onCheckedChange = {checkk = it},
                colors = CheckboxDefaults.colors(
                    checkedColor = Color(0xFF76C578),

                )

            )
                Text("Please accept the terms and conditions")
            }
            Spacer(modifier = Modifier.height(25.dp))
            Button(
                onClick = {

                    navController.navigate("homescreen")

                          },
                enabled = emaill.isNotEmpty() && passwordd.isNotEmpty() ,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF76C578),

                ),
                modifier = Modifier.align(alignment = Alignment.CenterHorizontally).fillMaxWidth(.7f)
                    .height(50.dp),

            ) {
                Text("LOGIN")
            }
        }
    }
}