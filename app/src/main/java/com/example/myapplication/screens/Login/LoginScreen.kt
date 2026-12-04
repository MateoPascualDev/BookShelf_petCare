package com.example.myapplication.screens.Login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import kotlin.system.exitProcess

@Composable
fun LoginScreen(loginViewModel: LoginViewModel, onLoginClick: (String) -> Unit) {
    Column(
        modifier=Modifier.fillMaxSize().background(Color(0xFFFFF5E8)).systemBarsPadding()
    ) {
        Box(
            modifier=Modifier.fillMaxWidth().weight(1f),
            contentAlignment=Alignment.TopEnd
        ) {
            Header()
            Logo(Modifier.align(Alignment.Center))
        }
        Box(
            modifier=Modifier.fillMaxWidth().weight(1f),
            contentAlignment=Alignment.TopCenter
        ) {
            Body(onLoginClick, loginViewModel)
            Footer(Modifier.align(Alignment.BottomCenter))
        }
    }
}

@Composable
fun Header() {
    IconButton(onClick = {exitProcess(0)}) {
        Icon(imageVector = Icons.Filled.Close, contentDescription="Cerrar aplicación")
    }
}

@Composable
fun Logo(modifier: Modifier) {
    Column(modifier=modifier, horizontalAlignment=Alignment.CenterHorizontally) {
        Image(
            painter= painterResource(id = R.drawable.logo),
            contentDescription= "Logo petCare",
            modifier= Modifier.size(140.dp)
        )
        Text("petCare", fontSize = 32.sp)
    }
}

@Composable
fun Footer(modifier: Modifier) {
    Text(
        "Versión 1.0 - Autor: Mateo Pascual",
        modifier= modifier.padding(bottom = 16.dp)
    )
}