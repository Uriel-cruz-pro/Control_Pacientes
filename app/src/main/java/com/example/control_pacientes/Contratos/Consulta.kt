package com.example.control_pacientes.Contratos

data class Consulta(
    val id: String,
    val paciente: String,
    val fecha: String,
    val hora: String,
    val motivo: String,
    val salida: String
)