package com.example.control_pacientes.api

import android.util.Log
import com.example.control_pacientes.Vista.Noticia
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

class ApiService {

    companion object {

        private const val BASE_URL = "https://equipo5uthh.grupoahost.com/api/"

        // -----------------------------------------------------
        // LOGIN
        // -----------------------------------------------------
        suspend fun login(correo: String, contrasena: String): JSONObject {
            return postRequest(
                "login.php",
                mapOf(
                    "correo" to correo,
                    "contrasena" to contrasena
                ),
                "LOGIN"
            )
        }

        suspend fun getPerfil(id: Int): JSONObject {
            return getRequest("get_perfil.php?id=$id", "perfil")
        }
        // -----------------------------------------------------
        // OBTENER NOTICIAS
        // -----------------------------------------------------
        suspend fun getNoticias(): JSONObject {
            return getRequest("get_noticias.php", "NOTICIAS")
        }

        // -----------------------------------------------------
        // OBTENER TODOS LOS PACIENTES
        // -----------------------------------------------------
        suspend fun getPacientes(): JSONObject {
            return getRequest("get_pacientes.php", "GET_PACIENTES")
        }
        suspend fun getConsultas(): JSONObject {
            return getRequest("get_consultas.php", "GET_CONSULTAS")
        }

        // -----------------------------------------------------
        // OBTENER UN SOLO PACIENTE
        // -----------------------------------------------------
        suspend fun getPaciente(id: Int): JSONObject {
            return getRequest("get_paciente.php?id=$id", "GET_PACIENTE")
        }

        // -----------------------------------------------------
        // CREAR PACIENTE
        // -----------------------------------------------------
        suspend fun crearPaciente(data: Map<String, String>): JSONObject {
            return postRequest("create_paciente.php", data, "CREATE_PACIENTE")
        }

        // -----------------------------------------------------
        // ACTUALIZAR PACIENTE
        // -----------------------------------------------------
        suspend fun actualizarPaciente(data: Map<String, String>): JSONObject {
            return postRequest("update_paciente.php", data, "UPDATE_PACIENTE")
        }

        // -----------------------------------------------------
        // ELIMINAR PACIENTE
        // -----------------------------------------------------
        suspend fun eliminarPaciente(id: Int): JSONObject {
            return postRequest("delete_paciente.php", mapOf("id" to id.toString()), "DELETE_PACIENTE")
        }

        // -----------------------------------------------------
        // CONSULTAS POR PACIENTE
        // -----------------------------------------------------
        suspend fun getConsultas(idPaciente: Int): JSONObject {
            return getRequest("get_consultas.php?id_paciente=$idPaciente", "CONSULTAS")
        }

        // -----------------------------------------------------
        // OBTENER TODOS LOS USUARIOS
        // -----------------------------------------------------
        suspend fun getUsuarios(): JSONObject {
            return getRequest("get_usuarios.php", "GET_USUARIOS")
        }
        // -----------------------------------------------------
        // MÉTODO GENERAL – GET
        // -----------------------------------------------------
        private suspend fun getRequest(
            endpoint: String,
            tag: String
        ): JSONObject {
            return withContext(Dispatchers.IO) {
                try {
                    val url = URL(BASE_URL + endpoint)
                    val con = url.openConnection() as HttpURLConnection

                    con.requestMethod = "GET"
                    con.doInput = true

                    val reader = BufferedReader(InputStreamReader(con.inputStream))
                    val response = reader.readText()
                    reader.close()

                    Log.d("API", "$tag -> $response")

                    JSONObject(response)

                } catch (e: Exception) {
                    Log.e("API", "ERROR $tag -> ${e.message}")
                    JSONObject().apply {
                        put("status", "error")
                        put("mensaje", "Error: ${e.message}")
                    }
                }
            }
        }

        // -----------------------------------------------------
        // MÉTODO GENERAL – POST
        // -----------------------------------------------------
        private suspend fun postRequest(
            endpoint: String,
            params: Map<String, String>,
            tag: String
        ): JSONObject {
            return withContext(Dispatchers.IO) {
                try {
                    val url = URL(BASE_URL + endpoint)
                    val con = url.openConnection() as HttpURLConnection

                    con.requestMethod = "POST"
                    con.setRequestProperty("Content-Type", "application/x-www-form-urlencoded")
                    con.doOutput = true

                    val postData = StringBuilder()
                    for ((key, value) in params) {
                        if (postData.isNotEmpty()) postData.append("&")
                        postData.append("${key}=${URLEncoder.encode(value, "UTF-8")}")
                    }

                    val writer = OutputStreamWriter(con.outputStream)
                    writer.write(postData.toString())
                    writer.flush()
                    writer.close()

                    val reader = BufferedReader(InputStreamReader(con.inputStream))
                    val response = reader.readText()
                    reader.close()

                    Log.d("API", "$tag -> $response")

                    JSONObject(response)

                } catch (e: Exception) {
                    Log.e("API", "ERROR $tag -> ${e.message}")
                    JSONObject().apply {
                        put("status", "error")
                        put("mensaje", "Error: ${e.message}")
                    }
                }
            }
        }
    }
}
