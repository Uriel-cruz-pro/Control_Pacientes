package com.example.control_pacientes.Presentador

import com.example.control_pacientes.Contratos.LoginContract
import com.example.control_pacientes.Modelo.LoginModels

class LoginPresenter(private var view: LoginContract.View?) : LoginContract.Presenter, LoginContract.Model.OnLoginResult {
    private val model = LoginModels()

    override fun validarDatos(correo: String, contrasena: String) {
        if (correo.isEmpty() || contrasena.isEmpty()) {
            view?.mostrarError("Llena todos los campos")
            return
        }
        view?.mostrarCargando()
        model.login(correo, contrasena, this)
    }

    override fun onSuccess(nombre: String, rol: String, id: Int) {
        view?.ocultarCargando()
        view?.loginExitoso(nombre, rol, id)
    }

    override fun onError(mensaje: String) {
        view?.ocultarCargando()
        view?.mostrarError(mensaje)
    }

    override fun onDestroy() {
        view = null
    }
}