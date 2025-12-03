package com.example.control_pacientes.Vista

import android.annotation.SuppressLint
import com.example.control_pacientes.adapters.PacienteAdapter
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.control_pacientes.Contratos.Paciente
import com.example.control_pacientes.R
import com.example.control_pacientes.api.RepositorioPaciente.fetchTodosLosPacientes
import kotlinx.coroutines.launch

class PacientesFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PacienteAdapter
    private val listaPacientes = mutableListOf<Paciente>()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_pacientes, container, false)
        recyclerView = view.findViewById(R.id.recyclerPacientes)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        adapter = PacienteAdapter(listaPacientes,
            onEditar = { paciente -> Toast.makeText(requireContext(), "Editar: ${paciente.nombreCompleto}", Toast.LENGTH_SHORT).show() },
            onEliminar = { paciente -> Toast.makeText(requireContext(), "Eliminar: ${paciente.nombreCompleto}", Toast.LENGTH_SHORT).show() }
        )

        recyclerView.adapter = adapter

        cargarPacientes()

        return view
    }

    private fun cargarPacientes() {
        viewLifecycleOwner.lifecycleScope.launch {
            val pacientes = fetchTodosLosPacientes() // función que consulta tu API
            listaPacientes.clear()
            listaPacientes.addAll(pacientes)
            adapter.notifyDataSetChanged()
        }
    }
}