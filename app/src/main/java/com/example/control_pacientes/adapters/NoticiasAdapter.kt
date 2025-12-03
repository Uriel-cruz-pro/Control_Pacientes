package com.example.control_pacientes.adapters

import android.R.attr.onClick
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.control_pacientes.R
import com.example.control_pacientes.Vista.Noticia


class NoticiasAdapter(
    private val lista: List<Noticia>
) : RecyclerView.Adapter<NoticiasAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgNoticia: ImageView = view.findViewById(R.id.imgNoticia)
        val tvTitulo: TextView = view.findViewById(R.id.tvTitulo)
        val tvFecha: TextView = view.findViewById(R.id.tvFecha)
        val tvDescripcion: TextView = view.findViewById(R.id.tvDescripcion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_noticia, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = lista.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val noticia = lista[position]

        holder.tvTitulo.text = noticia.titulo
        holder.tvFecha.text = noticia.fechaPublicacion
        holder.tvDescripcion.text = noticia.descripcion

        // Cargar imagen con Glide
        Glide.with(holder.itemView.context)
            .load("https://equipo5uthh.grupoahost.com/" + noticia.imagen) // Ajusta según tu servidor
            .placeholder(R.drawable.ic_placeholder)
            .error(R.drawable.ic_error)
            .into(holder.imgNoticia)

        holder.itemView.setOnClickListener { onClick(noticia) }
    }
}

private fun NoticiasAdapter.onClick(noticia: Noticia) {
    TODO("Not yet implemented")
}
