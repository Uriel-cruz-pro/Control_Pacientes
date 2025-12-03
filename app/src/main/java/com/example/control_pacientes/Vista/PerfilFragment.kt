package com.example.control_pacientes.Vista

import android.annotation.SuppressLint
import android.os.Bundle
import android.text.InputType
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.control_pacientes.R
import com.example.control_pacientes.api.fetchPerfil
import kotlinx.coroutines.launch

class PerfilFragment : Fragment() {

    private lateinit var edtNombre: EditText
    private lateinit var edtCorreo: EditText
    private lateinit var edtRol: EditText
    private lateinit var edtContrasena: EditText
    private lateinit var btnMostrarContra: ImageView
    private lateinit var btnEditar: Button
    private var mostrar = false
    private var editMode = false

    @SuppressLint("MissingInflatedId")
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_perfil, container, false)

        edtNombre = view.findViewById(R.id.edtNombre)
        edtCorreo = view.findViewById(R.id.edtCorreo)
        edtRol = view.findViewById(R.id.edtRol)
        edtContrasena = view.findViewById(R.id.edtContrasena)
        btnMostrarContra = view.findViewById(R.id.btnMostrarContra)
        btnEditar = view.findViewById(R.id.btnEditar)

        val idUsuario = arguments?.getInt("id") ?: -1
        Log.d("PerfilFragment", "ID recibido: $idUsuario")

        viewLifecycleOwner.lifecycleScope.launch {
            val perfil = fetchPerfil(idUsuario)
            Log.d("PerfilFragment", "Perfil recibido: $perfil")
            if (perfil != null) {
                edtNombre.setText("${perfil.nombre} ${perfil.apellidoPaterno} ${perfil.apellidoMaterno}")
                edtCorreo.setText(perfil.correo)
                edtRol.setText(perfil.rol)
                edtContrasena.setText(perfil.contrasena)
            } else {
                Toast.makeText(requireContext(), "Perfil no encontrado", Toast.LENGTH_SHORT).show()
            }
        }

        btnMostrarContra.setOnClickListener {
            mostrar = !mostrar
            if (mostrar) {
                edtContrasena.inputType = InputType.TYPE_CLASS_TEXT
                btnMostrarContra.setImageResource(R.drawable.ic_eye_open)
            } else {
                edtContrasena.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                btnMostrarContra.setImageResource(R.drawable.ic_eye)
            }
            // ✅ Evita crash si está vacío
            if (edtContrasena.text.isNotEmpty()) {
                edtContrasena.setSelection(edtContrasena.text.length)
            }
        }

        btnEditar.setOnClickListener {
            editMode = !editMode
            if (editMode) {
                edtNombre.isEnabled = true
                edtCorreo.isEnabled = true
                edtContrasena.isEnabled = true
                btnEditar.text = "Guardar"
            } else {
                edtNombre.isEnabled = false
                edtCorreo.isEnabled = false
                edtContrasena.isEnabled = false
                btnEditar.text = "Editar"
                Toast.makeText(requireContext(), "Cambios guardados (simulado)", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }

    companion object {
        fun newInstance(id: Int): PerfilFragment {
            val fragment = PerfilFragment()
            val args = Bundle()
            args.putInt("id", id)
            fragment.arguments = args
            return fragment
        }
    }
}