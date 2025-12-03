package com.example.control_pacientes.Vista

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.control_pacientes.R

class RegistrarFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        // Layout con formulario de registro
        return inflater.inflate(R.layout.fragment_registrar_paciente, container, false)
    }
}