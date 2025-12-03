package com.example.control_pacientes.Vista

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.control_pacientes.Contratos.Consulta
import com.example.control_pacientes.R
import com.example.control_pacientes.adapters.ConsultaAdapter
import com.example.control_pacientes.api.ApiService.Companion.getConsultas
import kotlinx.coroutines.launch
import org.json.JSONObject

class ConsultasFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ConsultaAdapter

    @SuppressLint("MissingInflatedId")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_consultas, container, false)
        recyclerView = view.findViewById(R.id.recyclerConsultas)
        recyclerView.layoutManager = LinearLayoutManager(context)
        adapter = ConsultaAdapter()
        recyclerView.adapter = adapter

        obtenerConsultas()

        return view
    }

    private fun obtenerConsultas() {
        lifecycleScope.launch {
            try {
                val json = getConsultas()
                val lista = parseConsultas(json)
                adapter.submitList(lista as List<Consulta?>?)
            } catch (e: Exception) {
                Toast.makeText(context, "Error al cargar consultas", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun parseConsultas(json: JSONObject): List<Consulta> {
        val lista = mutableListOf<Consulta>()
        val array = json.getJSONArray("consultas")
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            lista.add(
                Consulta(
                    id = obj.getString("id"),
                    paciente = obj.getString("paciente"),
                    fecha = obj.getString("fecha"),
                    hora = obj.getString("hora"),
                    motivo = obj.getString("motivo"),
                    salida = obj.getString("salida")
                )
            )
        }
        return lista
    }
}