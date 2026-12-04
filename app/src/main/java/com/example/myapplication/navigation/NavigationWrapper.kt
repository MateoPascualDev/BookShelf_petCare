package com.example.myapplication.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.myapplication.screens.Home.HomeScreen
import com.example.myapplication.screens.Login.LoginScreen
import com.example.myapplication.screens.Login.LoginViewModel
import com.example.myapplication.screens.MascotasScreen

@Composable
fun NavigationWrapper() {
    val backStack = rememberNavBackStack(Routes.Login)
    NavDisplay(
        backStack = backStack,
        onBack = {if(backStack.size>1)backStack.removeAt(backStack.lastIndex) },
        entryProvider = entryProvider {
            entry<Routes.Login> {
                LoginScreen (LoginViewModel()){
                    userName ->
                backStack.add(Routes.Home(userName))
                    /*LoginScreen(
                    nombre->
                    backStack.add(Routes.Home(nombre))*/
                }
            }
            entry<Routes.Home> { key ->
                HomeScreen(
                    nombre=getNameClean(key.nombre),
                    volver={backStack.removeAt(backStack.lastIndex)},
                    mascotas = {backStack.add(Routes.Mascotas(key.nombre))}
                )
            }
            entry<Routes.Mascotas> {key->
                MascotasScreen(
                    nombre=getNameClean(key.nombre),
                    volver={ backStack.removeAt(backStack.lastIndex)},
                    calendario={backStack.add(Routes.Calendario)},
                    ajustes={backStack.add(Routes.Ajustes)},
                    anadir={backStack.add(Routes.Anadir)}
                )
            }
            entry<Routes.Calendario> {
                Box(Modifier.fillMaxSize(),contentAlignment=Alignment.Center){
                    Text("Calendario")
                }
            }
            entry<Routes.Ajustes> {
                Box(Modifier.fillMaxSize(),contentAlignment = Alignment.Center) {
                    Text("Ajustes")
                }
            }
            entry<Routes.Anadir> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Añadir mascota")
                }
            }
        }
    )
}

fun getNameClean(allName: String): String {
    val listOfParts = allName.split("@")
    return listOfParts[0]
}
