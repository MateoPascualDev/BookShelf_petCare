package com.example.myapplication.screens.Login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel() {
    private val _usuario = MutableLiveData<String>()
    val usuario: LiveData<String> = _usuario

    private val _contrasena = MutableLiveData<String>()
    val contrasena: LiveData<String> = _contrasena

    fun onLoginChange(usuario: String, contrasena: String) {
        _usuario.value = usuario
        _contrasena.value = contrasena
    }
}