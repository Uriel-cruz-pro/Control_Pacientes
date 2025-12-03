package com.example.control_pacientes.Vista


import android.os.Bundle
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
import com.example.control_pacientes.adapters.NoticiasAdapter
import com.example.control_pacientes.api.ApiService
import kotlinx.coroutines.launch

class InicioFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_inicio, container, false)

        recyclerView = view.findViewById(R.id.recyclerNoticias)
        progressBar = view.findViewById(R.id.progressBar)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        cargarNoticias()

        return view
    }

    private fun cargarNoticias() {
        progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val response = ApiService.getNoticias()

                progressBar.visibility = View.GONE

                if (response.getString("status") == "success") {
                    val noticiasArray = response.getJSONArray("data")
                    val listaNoticias = mutableListOf<Noticia>()

                    for (i in 0 until noticiasArray.length()) {
                        val obj = noticiasArray.getJSONObject(i)
                        listaNoticias.add(
                            Noticia(
                                id = obj.getInt("id_noticia"),
                                titulo = obj.getString("titulo"),
                                descripcion = obj.getString("descripcion"),
                                fechaPublicacion = obj.optString("fecha_publicacion", ""),
                                imagen = obj.optString("imagen", ""),
                                enlace = obj.optString("enlace", "")
                            )
                        )
                    }

                    recyclerView.adapter = NoticiasAdapter(listaNoticias)

                } else {
                    Toast.makeText(
                        requireContext(),
                        "No se pudieron cargar las noticias",
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } catch (e: Exception) {
                progressBar.visibility = View.GONE
                Toast.makeText(
                    requireContext(),
                    "Error: ${e.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}

data class Noticia(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val fechaPublicacion: String,
    val imagen: String,
    val enlace: String
)