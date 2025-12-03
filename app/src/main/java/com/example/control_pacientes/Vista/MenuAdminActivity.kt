package com.example.control_pacientes.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.example.control_pacientes.R
import com.google.android.material.navigation.NavigationView
import androidx.appcompat.app.ActionBarDrawerToggle
import com.example.control_pacientes.Vista.LoginActivity
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar

class MenuAdminActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private var idUsuarioLogueado: Int = 1 // 👈 aquí pon el ID real del usuario

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_admin)

        drawerLayout = findViewById(R.id.drawerLayout)
        val navigationView = findViewById<NavigationView>(R.id.navigationView)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)

        setSupportActionBar(toolbar)

        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // 🚩 Recuperamos el rol enviado desde LoginActivity
        val rol = intent.getStringExtra("rol")

        // 🚩 Ajustamos el menú según el rol
        val menu = navigationView.menu
        when (rol) {
            "Recepcionista" -> {
                menu.findItem(R.id.nav_usuarios).isVisible = false
                menu.findItem(R.id.nav_pacientes).isVisible = false
                menu.findItem(R.id.nav_consultas).isVisible = false
            }
            "Administrador", "Doctora" -> {
                // Ellos ven todo, no ocultamos nada
            }
        }

        // 🔹 Cargar Fragment inicial (Inicio) al abrir la app
        if (savedInstanceState == null) {
            loadFragment(InicioFragment())
            toolbar.title = "Inicio"
            navigationView.setCheckedItem(R.id.nav_inicio)
        }

        // 🔹 Navegación con Fragments
        navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_inicio -> {
                    loadFragment(InicioFragment())
                    toolbar.title = "Inicio"
                }
                R.id.nav_usuarios -> {
                    loadFragment(UsuariosFragment())
                    toolbar.title = "Usuarios"
                }
                R.id.nav_pacientes -> {
                    Toast.makeText(this, "Pacientes", Toast.LENGTH_SHORT).show()
                    toolbar.title = "Pacientes"

                    loadFragment(PacientesFragment()) // ✅ usa la función que ya tienes
                }
                R.id.nav_consultas -> {
                    toolbar.title = "Consultas"
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, ConsultasFragment())
                        .addToBackStack(null)
                        .commit()
                }
                R.id.nav_perfil -> {
                    loadFragment(PerfilFragment.newInstance(idUsuarioLogueado))
                    toolbar.title = "Perfil"
                }
                R.id.nav_logout -> {
                    val intent = Intent(this, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
            }
            drawerLayout.closeDrawers()
            true
        }
    }

    // 🔹 Función para cargar Fragments
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}