package com.example.control_pacientes.Modelo


data class Noticia(
    val id_noticia: Int,
    val titulo: String,
    val descripcion: String,
    val imagen: String?,
    val enlace: String?,
    val fecha_publicacion: String
)