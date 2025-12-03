package com.example.control_pacientes.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.control_pacientes.Contratos.Consulta
import com.example.control_pacientes.Contratos.LoginContract
import com.example.control_pacientes.R

class ConsultaAdapter : ListAdapter<Consulta, ConsultaAdapter.ViewHolder>(DiffCallback()) {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val id = itemView.findViewById<TextView>(R.id.txtId)
        val paciente = itemView.findViewById<TextView>(R.id.txtPaciente)
        val fecha = itemView.findViewById<TextView>(R.id.txtFecha)
        val hora = itemView.findViewById<TextView>(R.id.txtHora)
        val motivo = itemView.findViewById<TextView>(R.id.txtMotivo)
        val salida = itemView.findViewById<TextView>(R.id.txtSalida)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_consulta, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val consulta = getItem(position)
        holder.id.text = consulta.id
        holder.paciente.text = consulta.paciente
        holder.fecha.text = consulta.fecha
        holder.hora.text = consulta.hora
        holder.motivo.text = consulta.motivo
        holder.salida.text = consulta.salida
    }

    class DiffCallback : DiffUtil.ItemCallback<Consulta>() {
        override fun areItemsTheSame(oldItem: Consulta, newItem: Consulta) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Consulta, newItem: Consulta) = oldItem == newItem
    }
}