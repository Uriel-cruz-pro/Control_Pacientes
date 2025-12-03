package com.example.control_pacientes.Contratos

interface LoginContract {
    interface View {
        fun mostrarError(mensaje: String)
        fun loginExitoso(nombre: String, rol: String, id: Int)
        fun mostrarCargando()
        fun ocultarCargando()
    }
    interface Presenter {
        fun validarDatos(correo: String, contrasena: String)
        fun onDestroy()
    }
    interface Model {
        fun login(correo: String, contrasena: String, listener: OnLoginResult)
        interface OnLoginResult {
            fun onSuccess(nombre: String, rol: String, id: Int)
            fun onError(mensaje: String)
        }
    }
}