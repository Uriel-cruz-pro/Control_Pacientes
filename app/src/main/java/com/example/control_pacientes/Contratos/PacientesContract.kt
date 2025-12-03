package com.example.control_pacientes.Contratos

import com.example.control_pacientes.Contratos.Paciente

interface PacientesContract {
    interface View {
        fun mostrarPacientes(lista: List<Paciente>)
        fun mostrarError(mensaje: String)
    }
    interface Presenter {
        fun cargarPacientes()
        fun onDestroy()
    }
    interface Model {
        fun getPacientes(callback: OnFinished)
        interface OnFinished {
            fun onSuccess(lista: List<Paciente>)
            fun onFailure(mensaje: String)
        }
    }
}