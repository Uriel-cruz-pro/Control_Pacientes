package com.example.control_pacientes.Vista

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.control_pacientes.R
import com.example.control_pacientes.adapters.UsuariosAdapter
import com.example.control_pacientes.api.ApiService
import kotlinx.coroutines.launch

class UsuariosFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_usuarios, container, false)

        recyclerView = view.findViewById(R.id.recyclerUsuarios)
        progressBar = view.findViewById(R.id.progressBar)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        cargarUsuarios()

        return view
    }

    private fun cargarUsuarios() {
        progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                Log.d("UsuariosFragment", "Iniciando petición a getUsuarios()...")

                val response = ApiService.getUsuarios()

                Log.d("UsuariosFragment", "Respuesta completa: $response")

                progressBar.visibility = View.GONE

                val status = response.optString("status", "")
                Log.d("UsuariosFragment", "Status: $status")

                if (status == "success") {
                    // ✅ ahora buscamos "usuarios"
                    if (response.has("usuarios")) {
                        val usuariosArray = response.getJSONArray("usuarios")
                        Log.d("UsuariosFragment", "Total usuarios: ${usuariosArray.length()}")

                        val listaUsuarios = mutableListOf<Usuario>()

                        for (i in 0 until usuariosArray.length()) {
                            val obj = usuariosArray.getJSONObject(i)

                            val usuario = Usuario(
                                id = obj.getInt("id_usuarios"),
                                nombre = obj.getString("nombre"),
                                correo = obj.getString("correo"),
                                rol = obj.getString("rol")
                            )

                            Log.d("UsuariosFragment", "Usuario $i: ${usuario.nombre}")
                            listaUsuarios.add(usuario)
                        }

                        recyclerView.adapter = UsuariosAdapter(listaUsuarios)

                        Toast.makeText(
                            requireContext(),
                            "✅ ${listaUsuarios.size} usuarios cargados",
                            Toast.LENGTH_SHORT
                        ).show()

                    } else {
                        Log.e("UsuariosFragment", "No existe el campo 'usuarios' en la respuesta")
                        Toast.makeText(
                            requireContext(),
                            "Error: Formato de respuesta incorrecto",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } else {
                    val mensaje = response.optString("mensaje", "Error desconocido")
                    Log.e("UsuariosFragment", "Error del servidor: $mensaje")

                    Toast.makeText(
                        requireContext(),
                        "❌ $mensaje",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {
                progressBar.visibility = View.GONE
                Log.e("UsuariosFragment", "Excepción: ${e.message}", e)

                Toast.makeText(
                    requireContext(),
                    "Error: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    data class Usuario(
        val id: Int,
        val nombre: String,
        val correo: String,
        val rol: String
    )
}