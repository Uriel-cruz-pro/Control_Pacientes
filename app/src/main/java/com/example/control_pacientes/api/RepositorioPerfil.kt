package com.example.control_pacientes.api

import com.example.control_pacientes.Modelo.Perfil

suspend fun fetchPerfil(id: Int): Perfil? {
    val response = ApiService.getPerfil(id)

    if (!response.has("perfil")) return null

    val obj = response.getJSONObject("perfil")
    return Perfil(
        nombre = obj.optString("nombre", ""),
        apellidoPaterno = obj.optString("apellido_paterno", ""),
        apellidoMaterno = obj.optString("apellido_materno", ""),
        correo = obj.optString("correo", ""),
        contrasena = obj.optString("contrasena", ""),
        rol = obj.optString("rol", "")
    )
}