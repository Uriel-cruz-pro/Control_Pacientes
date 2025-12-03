package com.example.control_pacientes.Modelo

import com.example.control_pacientes.Contratos.LoginContract
import okhttp3.Call
import okhttp3.Callback
import okhttp3.FormBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import org.json.JSONObject
import java.io.IOException

class LoginModel : LoginContract.Model {

    private val client = OkHttpClient()

    override fun login(correo: String, contrasena: String, listener: LoginContract.Model.OnLoginResult) {

        val formBody = FormBody.Builder()
            .add("correo", correo)
            .add("contrasena", contrasena)
            .build()

        val request = Request.Builder()
            .url("https://equipo5uthh.grupoahost.com/api/login.php")
            .post(formBody)
            .build()

        client.newCall(request).enqueue(object : Callback {

            override fun onFailure(call: Call, e: IOException) {
                listener.onError("Error de conexión con servidor")
            }

            override fun onResponse(call: Call, response: Response) {
                val json = JSONObject(response.body!!.string())

                if (json.getString("status") == "ok") {
                    listener.onSuccess(
                        json.getString("nombre"),
                        json.getString("rol"),
                        json.getInt("id")
                    )
                } else {
                    listener.onError("Usuario o contraseña incorrectos")
                }
            }
        })
    }
}