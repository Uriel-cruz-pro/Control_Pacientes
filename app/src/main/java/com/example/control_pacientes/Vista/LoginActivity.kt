package com.example.control_pacientes.Vista

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.control_pacientes.Contratos.LoginContract
import com.example.control_pacientes.Presentador.LoginPresenter
import com.example.control_pacientes.R

class LoginActivity : AppCompatActivity(), LoginContract.View {
    private lateinit var presenter: LoginPresenter
    private var mostrar = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        presenter = LoginPresenter(this)

        val txtCorreo = findViewById<EditText>(R.id.txtCorreo)
        val txtContra = findViewById<EditText>(R.id.txtContrasena)
        val btnMostrar = findViewById<ImageView>(R.id.btnMostrar)
        val btnIniciar = findViewById<Button>(R.id.btnIniciar)

        btnMostrar.setOnClickListener {
            mostrar = !mostrar
            if (mostrar) {
                txtContra.inputType = InputType.TYPE_CLASS_TEXT
                btnMostrar.setImageResource(R.drawable.ic_eye_open)
            } else {
                txtContra.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                btnMostrar.setImageResource(R.drawable.ic_eye)
            }
            txtContra.setSelection(txtContra.text.length)
        }

        btnIniciar.setOnClickListener {
            presenter.validarDatos(txtCorreo.text.toString(), txtContra.text.toString())
        }
    }

    override fun mostrarError(mensaje: String) {
        runOnUiThread { Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show() }
    }

    override fun loginExitoso(nombre: String, rol: String, id: Int) {
        runOnUiThread {
            Toast.makeText(this, "Bienvenido $nombre", Toast.LENGTH_LONG).show()

            // 🚩 Enviamos el rol y el id_usuario al menú
            val intent = Intent(this, MenuAdminActivity::class.java)
            intent.putExtra("rol", rol)
            intent.putExtra("id_usuario", id)   // 👈 ahora sí mandamos el id
            intent.putExtra("nombre", nombre)   // opcional: para mostrar en header
            startActivity(intent)
            finish() // opcional: cerrar LoginActivity para que no regrese atrás
        }
    }

    override fun mostrarCargando() { /* opcional: mostrar progress */ }
    override fun ocultarCargando() { /* opcional: ocultar progress */ }
    override fun onDestroy() { presenter.onDestroy(); super.onDestroy() }
}