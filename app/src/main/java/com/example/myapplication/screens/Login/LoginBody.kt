package com.example.myapplication.screens.Login

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.myapplication.R

@Composable
fun Body(onLoginClick: (String) -> Unit, loginViewModel: LoginViewModel) {
    val context = LocalContext.current
    val noImplementado = { Toast.makeText(context, "No implementado", Toast.LENGTH_SHORT).show() }
    val usuario by loginViewModel.usuario.observeAsState("")
    val contrasena by loginViewModel.contrasena.observeAsState("")

    Column(
        modifier= Modifier.fillMaxWidth().padding(horizontal = 24.dp),
        horizontalAlignment= Alignment.CenterHorizontally
    ) {
        Usuario(usuario) {loginViewModel.onLoginChange(it, contrasena)}
        Contrasena(contrasena) {loginViewModel.onLoginChange(usuario, it)}
        Spacer(modifier= Modifier.height(12.dp))
        Row {
            Button(onClick= noImplementado) {Text("Registro")}
            Spacer(modifier= Modifier.width(16.dp))
            Button(onClick= {onLoginClick(usuario)}) {Text("Login")}
        }
        HorizontalDivider(thickness = 1.dp, modifier = Modifier.padding(vertical = 18.dp))
        Row(
            modifier= Modifier.clickable(onClick = noImplementado),
            verticalAlignment= Alignment.CenterVertically
        ) {
            Icon(
                imageVector= Icons.Filled.AccountCircle,
                contentDescription= "Google",
                modifier= Modifier.size(24.dp)
            )
            Text(
                "Entrar con Google",
                modifier= Modifier.padding(horizontal = 8.dp),
                fontStyle = FontStyle.Italic
            )
        }
    }
}

@Composable
fun Usuario(usuario: String, updateUsuario: (String) -> Unit) {
    OutlinedTextField(
        value = usuario,
        onValueChange = { updateUsuario(it) },
        label = { Text("Usuario") }
    )
}

@Composable
fun Contrasena(contrasena: String, updateContrasena: (String) -> Unit) {
    var verContrasena by remember { mutableStateOf(false) }
    OutlinedTextField(
        value = contrasena,
        onValueChange = { updateContrasena(it) },
        label = { Text("Contraseña") },
        visualTransformation = if (verContrasena) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            Icon(
                painter = painterResource(id = if (verContrasena) R.drawable.icon_visible else R.drawable.icon_not_visible),
                contentDescription = if (verContrasena) "Contraseña visible" else "Contraseña oculta",
                modifier = Modifier.clickable { verContrasena = !verContrasena }
            )
        }
    )
}