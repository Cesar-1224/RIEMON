package com.example.riemon

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.riemon.databinding.ActivityMainBinding
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var drawerLayout: DrawerLayout

    // Variable para guardar el nombre de usuario
    private var username: String = "Usuario"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recibimos el nombre de usuario del Login/Registro
        username = intent.getStringExtra("USER_NAME_EXTRA") ?: "Usuario"

        // 1. Configurar la Toolbar
        setSupportActionBar(binding.appBarMain.toolbar)

        drawerLayout = binding.drawerLayout
        val navView: NavigationView = binding.navView

        // 2. Configurar el NavController (el gestor de fragmentos)
        navController = findNavController(R.id.nav_host_fragment_content_main)

        // 3. Configurar la AppBar para que muestre el ícono de menú (hamburguesa)
        appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.nav_home, R.id.nav_account, R.id.nav_sensors,
                R.id.nav_config, R.id.nav_ai_support, R.id.nav_tech_support
            ), drawerLayout
        )

        // Conecta la ActionBar (Toolbar) con el NavController
        setupActionBarWithNavController(navController, appBarConfiguration)

        // Conecta el NavigationView (menú) con el NavController
        navView.setupWithNavController(navController)

        // Añadimos un listener personalizado para manejar el "Cierre de Sesión"
        navView.setNavigationItemSelectedListener(this)

        // 4. Configurar el saludo de bienvenida en la cabecera del menú
        setupNavHeader()
    }

    private fun setupNavHeader() {
        val headerView = binding.navView.getHeaderView(0)
        val welcomeTextView = headerView.findViewById<TextView>(R.id.text_welcome_user)
        // Formatea el string "Bienvenido, %1$s" con el nombre de usuario
        welcomeTextView.text = getString(R.string.nav_header_subtitle, username)
    }

    // Maneja el clic en los ítems del menú
    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        // Manejar el clic de "Cierre de Sesión"
        if (item.itemId == R.id.nav_logout) {
            // Volver a la pantalla de Login
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
            return true
        }

        // Para todos los demás ítems, deja que NavigationUI maneje el clic
        val handled = androidx.navigation.ui.NavigationUI.onNavDestinationSelected(item, navController)
        if (handled) {
            // Cierra el menú si se seleccionó un destino
            drawerLayout.closeDrawer(GravityCompat.START)
        }
        return handled
    }

    // Permite que el botón de "atrás" y el ícono de menú funcionen correctamente
    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }

    // Cierra el menú si está abierto al presionar "atrás"
    override fun onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}
