package com.example.control_pacientes.Contratos

data class Paciente(
    val id_paciente: Int,
    val nombre: String,
    val apellido_paterno: String,
    val apellido_materno: String,
    val matricula_o_numero_trabajador: String,
    val carrera: String,
    val grupo: String
) {
    val nombreCompleto: String
        get() = "$nombre $apellido_paterno $apellido_materno"
}