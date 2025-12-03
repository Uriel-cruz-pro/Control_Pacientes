package com.example.control_pacientes.api

import android.util.Log
import com.example.control_pacientes.Contratos.Paciente
import org.json.JSONException


object RepositorioPaciente {

    // Obtener todos los pacientes
    suspend fun fetchTodosLosPacientes(): List<Paciente> {
        val response = ApiService.getPacientes()
        val lista = mutableListOf<Paciente>()

        if (response.has("pacientes")) {
            val array = response.getJSONArray("pacientes")
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                lista.add(
                    Paciente(
                        id_paciente = obj.optInt("id_paciente"),
                        nombre = obj.optString("nombre", ""),
                        apellido_paterno = obj.optString("apellido_paterno", ""),
                        apellido_materno = obj.optString("apellido_materno", ""),
                        matricula_o_numero_trabajador = obj.optString("matricula_o_numero_trabajador", ""),
                        carrera = obj.optString("Carrera", ""),
                        grupo = obj.optString("Grupo", "")
                    )
                )
            }
        }

        return lista
    }

    // Obtener un paciente por ID
    suspend fun fetchPacientePorId(id: Int): Paciente? {
        val response = ApiService.getPaciente(id)
        if (!response.has("paciente")) return null

        val obj = response.getJSONObject("paciente")
        return Paciente(
            id_paciente = obj.optInt("id_paciente"),
            nombre = obj.optString("nombre", ""),
            apellido_paterno = obj.optString("apellido_paterno", ""),
            apellido_materno = obj.optString("apellido_materno", ""),
            matricula_o_numero_trabajador = obj.optString("matricula_o_numero_trabajador", ""),
            carrera = obj.optString("Carrera", ""),
            grupo = obj.optString("Grupo", "")
        )
    }

    // Actualizar paciente
    suspend fun actualizarPaciente(paciente: Paciente): Boolean {
        val params = mapOf(
            "id_paciente" to paciente.id_paciente.toString(),
            "nombre" to paciente.nombre,
            "apellido_paterno" to paciente.apellido_paterno,
            "apellido_materno" to paciente.apellido_materno,
            "correo" to "", // agrega si lo usas
            "telefono" to "", // agrega si lo usas
            "direccion" to "" // agrega si lo usas
        )

        val response = ApiService.actualizarPaciente(params)
        return response.optString("status") == "ok"
    }

    // Eliminar paciente
    suspend fun eliminarPaciente(id: Int): Boolean {
        val response = ApiService.eliminarPaciente(id)
        return response.optString("status") == "ok"
    }
}