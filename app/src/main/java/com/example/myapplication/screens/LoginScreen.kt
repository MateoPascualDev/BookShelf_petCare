package com.example.myapplication.screens
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import kotlin.system.exitProcess

@Composable
fun LoginScreen(onLoginClick:(String)->Unit){
    val context=LocalContext.current
    val noImplementado={Toast.makeText(context,"No implementado",Toast.LENGTH_SHORT).show()}
    var usuario by remember{mutableStateOf("")}
    var contrasena by remember{mutableStateOf("")}
    var verContrasena by remember{mutableStateOf(false)}
    Column(
        modifier=Modifier.fillMaxSize().background(Color(0xFFFFF5E8)).systemBarsPadding()
    ){
        Box(modifier=Modifier.fillMaxWidth().weight(1f)){
            IconButton(
                onClick={exitProcess(0)},
                modifier=Modifier.align(Alignment.TopEnd)
            ){
                Icon(imageVector=Icons.Filled.Close,contentDescription="Cerrar aplicación")
            }
            Column(
                modifier=Modifier.align(Alignment.Center),
                horizontalAlignment=Alignment.CenterHorizontally
            ){
                Image(
                    painter=painterResource(id=R.drawable.logo),
                    contentDescription="Logo petCare",
                    modifier=Modifier.size(140.dp)
                )
                Text("petCare",fontSize=32.sp)
            }
        }
        Box(modifier=Modifier.fillMaxWidth().weight(1f)){
            Column(
                modifier=Modifier.align(Alignment.TopCenter).padding(horizontal=24.dp),
                horizontalAlignment=Alignment.CenterHorizontally
            ){
                OutlinedTextField(
                    value=usuario,
                    onValueChange={usuario=it},
                    label={Text("Usuario")}
                )
                OutlinedTextField(
                    value=contrasena,
                    onValueChange={contrasena=it},
                    label={Text("Contraseña")},
                    visualTransformation=if(verContrasena)VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon={
                        Icon(
                            painter=painterResource(id=if(verContrasena)R.drawable.icon_visible else R.drawable.icon_not_visible),
                            contentDescription=if(verContrasena)"Contraseña visible" else "Contraseña oculta",
                            modifier=Modifier.clickable{verContrasena=!verContrasena}
                        )
                    }
                )
                Spacer(modifier=Modifier.height(12.dp))
                Row{
                    Button(onClick=noImplementado){Text("Registro")}
                    Spacer(modifier=Modifier.width(16.dp))
                    Button(onClick={onLoginClick(usuario)}){Text("Login")}
                }
                HorizontalDivider(thickness=1.dp,modifier=Modifier.padding(vertical=18.dp))
                Row(
                    modifier=Modifier.clickable(onClick=noImplementado),
                    verticalAlignment=Alignment.CenterVertically
                ){
                    Icon(
                        imageVector=Icons.Filled.AccountCircle,
                        contentDescription="Google",
                        modifier=Modifier.size(24.dp)
                    )
                    Text("Entrar con Google",modifier=Modifier.padding(horizontal=8.dp),fontStyle=FontStyle.Italic)
                }
            }
            Text(
                "Versión 1.0 - Autor: Mateo Pascual",
                modifier=Modifier.align(Alignment.BottomCenter).padding(bottom=16.dp)
            )
        }
    }
}
