package com.example.control_pacientes.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.control_pacientes.Contratos.Paciente
import com.example.control_pacientes.R


class PacienteAdapter(
    private val lista: List<Paciente>,
    private val onEditar: (Paciente) -> Unit,
    private val onEliminar: (Paciente) -> Unit
) : RecyclerView.Adapter<PacienteAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNombre = view.findViewById<TextView>(R.id.tvNombre)
        val tvMatricula = view.findViewById<TextView>(R.id.tvMatricula)
        val tvCarrera = view.findViewById<TextView>(R.id.tvCarrera)
        val tvGrupo = view.findViewById<TextView>(R.id.tvGrupo)
        val btnEditar = view.findViewById<Button>(R.id.btnEditar)
        val btnEliminar = view.findViewById<Button>(R.id.btnEliminar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_paciente, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = lista.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val paciente = lista[position]
        holder.tvNombre.text = paciente.nombreCompleto
        holder.tvMatricula.text = "Matrícula: ${paciente.matricula_o_numero_trabajador}"
        holder.tvCarrera.text = "Carrera: ${paciente.carrera}"
        holder.tvGrupo.text = "Grupo: ${paciente.grupo}"

        holder.btnEditar.setOnClickListener { onEditar(paciente) }
        holder.btnEliminar.setOnClickListener { onEliminar(paciente) }
    }
}