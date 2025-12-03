package com.example.control_pacientes.Modelo

import com.example.control_pacientes.Contratos.LoginContract
import com.example.control_pacientes.api.ApiService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class LoginModels : LoginContract.Model {

    override fun login(correo: String, contrasena: String, listener: LoginContract.Model.OnLoginResult) {

        CoroutineScope(Dispatchers.IO).launch {
            val response = ApiService.Companion.login(correo, contrasena)

            val status = response.optString("status", "")

            if (status == "ok") {
                listener.onSuccess(
                    response.optString("nombre", ""),
                    response.optString("rol", ""),
                    response.optInt("id", 0)
                )
            } else {
                listener.onError(response.optString("mensaje", "Error desconocido"))
            }
        }
    }
}