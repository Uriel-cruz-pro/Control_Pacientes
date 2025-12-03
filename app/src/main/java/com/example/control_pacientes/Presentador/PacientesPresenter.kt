/*package com.example.control_pacientes.Presentador

import com.example.control_pacientes.Contratos.Paciente
import com.example.control_pacientes.Modelo.PacienteModel
import com.example.control_pacientes.Contratos.PacientesContract

class PacientesPresenter(private var view: PacientesContract.View?) : PacientesContract.Presenter, PacientesContract.Model.OnFinished {
    private val model = PacienteModel()
    override fun cargarPacientes() {
        model.getPacientes(this)
    }
    override fun onSuccess(lista: List<Paciente>) {
        view?.mostrarPacientes(lista)
    }
    override fun onFailure(mensaje: String) {
        view?.mostrarError(mensaje)
    }
    override fun onDestroy() { view = null }
}*/