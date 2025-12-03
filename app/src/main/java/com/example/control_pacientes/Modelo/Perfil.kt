package com.example.control_pacientes.Modelo

data class Perfil(
    val nombre: String,
    val apellidoPaterno: String,
    val apellidoMaterno: String,
    val correo: String,
    val contrasena: String,
    val rol: String
)