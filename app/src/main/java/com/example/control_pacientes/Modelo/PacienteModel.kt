/*package com.example.control_pacientes.Modelo

import com.example.control_pacientes.api.NetworkClient
import com.example.control_pacientes.Contratos.Paciente
import com.example.control_pacientes.Contratos.PacientesContract
import org.json.JSONObject

class PacienteModel : PacientesContract.Model {
    override fun getPacientes(callback: PacientesContract.Model.OnFinished) {
        NetworkClient.get("https://equipo5uthh.grupoahost.com/api/get_pacientes.php") { body, err ->
            if (err != null) { callback.onFailure("Error de conexión"); return@get }
            try {
                val json = JSONObject(body)
                if (json.optString("status") == "ok") {
                    val arr = json.getJSONArray("pacientes")
                    val list = mutableListOf<Paciente>()
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        list.add(
                            Paciente(
                                o.optInt("id_paciente"),
                                o.optString("nombre"),
                                o.optString("correo"),
                                o.optString("Grupo")
                            )
                        )
                    }
                    callback.onSuccess(list)
                } else {
                    callback.onFailure("Error servidor")
                }
            } catch (e: Exception) {
                callback.onFailure("Respuesta inválida")
            }
        }
    }
}*/