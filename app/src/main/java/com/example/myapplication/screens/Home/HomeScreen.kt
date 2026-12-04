package com.example.myapplication.screens.Home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.Main
import com.example.myapplication.ui.theme.Secondary

@Composable
fun HomeScreen(nombre:String,volver:()->Unit,mascotas:()->Unit){
    Box(modifier=Modifier.fillMaxSize().background(Secondary).systemBarsPadding()){
        Card(
            modifier=Modifier.align(Alignment.Center).width(300.dp).height(125.dp),
            shape=RoundedCornerShape(25.dp),
            elevation=CardDefaults.cardElevation(defaultElevation=8.dp),
            colors=CardDefaults.cardColors(containerColor=Main,contentColor=Secondary)
        ){
            Box(modifier=Modifier.fillMaxSize(),contentAlignment=Alignment.Center){
                Text(
                    "Bienvenido, $nombre",
                    fontSize=24.sp,
                    fontWeight=FontWeight.Bold,
                    textAlign=TextAlign.Center
                )
            }
        }
        Button(
            onClick=mascotas,
            modifier=Modifier.align(Alignment.Center).offset(y=100.dp),
            colors=ButtonDefaults.buttonColors(containerColor=Main,contentColor=Secondary)
        ){
            Text("Ver mascotas")
        }
        Button(
            onClick=volver,
            modifier=Modifier.align(Alignment.BottomCenter).padding(bottom=24.dp),
            colors=ButtonDefaults.buttonColors(containerColor=Main,contentColor=Secondary)
        ){
            Icon(imageVector=Icons.AutoMirrored.Filled.ArrowBack,contentDescription="Volver al login")
        }
    }
}