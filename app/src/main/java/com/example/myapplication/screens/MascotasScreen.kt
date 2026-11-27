package com.example.myapplication.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MascotasScreen(nombre:String,volver:()->Unit,calendario:()->Unit,ajustes:()->Unit,anadir:()->Unit){
    var seleccionado by remember{mutableIntStateOf(0)}
    val perros=listOf("Luna","Rocky","Thor")
    val gatos=listOf("Milo","Nala")
    Scaffold(
        modifier=Modifier.fillMaxSize(),
        topBar={
            TopAppBar(
                title={Text("Hola $nombre")},
                navigationIcon={
                    Icon(
                        imageVector=Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription="Volver",
                        modifier=Modifier.clickable(onClick={volver()}).padding(16.dp)
                    )
                },
                actions={
                    Icon(
                        imageVector=Icons.Filled.DateRange,
                        contentDescription="Calendario",
                        modifier=Modifier.clickable(onClick={calendario()}).padding(16.dp)
                    )
                    Icon(
                        imageVector=Icons.Filled.Settings,
                        contentDescription="Ajustes",
                        modifier=Modifier.clickable(onClick={ajustes()}).padding(16.dp)
                    )
                }
            )
        },
        bottomBar={
            NavigationBar{
                NavigationBarItem(
                    selected=seleccionado==0,
                    onClick={seleccionado=0},
                    icon={Icon(imageVector=Icons.Filled.Home,contentDescription="Todas")},
                    label={Text("Todas")}
                )
                NavigationBarItem(
                    selected=seleccionado==1,
                    onClick={seleccionado=1},
                    icon={Icon(imageVector=Icons.Filled.Favorite,contentDescription="Perros")},
                    label={Text("Perros")}
                )
                NavigationBarItem(
                    selected=seleccionado==2,
                    onClick={seleccionado=2},
                    icon={Icon(imageVector=Icons.Filled.Star,contentDescription="Gatos")},
                    label={Text("Gatos")}
                )
            }
        },
        floatingActionButton={
            FloatingActionButton(onClick={anadir()}){
                Icon(imageVector=Icons.Filled.Add,contentDescription="Añadir")
            }
        }
    ){innerPadding->
        val lista=if(seleccionado==1){
            perros
        }else if(seleccionado==2){
            gatos
        }else{
            perros+gatos
        }
        LazyColumn(modifier=Modifier.fillMaxSize().padding(innerPadding)){
            items(lista){mascota->
                Text(mascota,modifier=Modifier.padding(16.dp))
            }
        }
    }
}