package com.example.riemon

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.riemon.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Listener para el botón de Iniciar Sesión
        binding.buttonLogin.setOnClickListener {
            // Aquí iría tu lógica de validación de login

            val username = binding.inputEditUsername.text.toString()
            val name = binding.inputEditName.text.toString()

            val intent = Intent(this, MainActivity::class.java).apply {
                // Enviamos el nombre a la actividad principal para el saludo
                putExtra("USER_NAME_EXTRA", name.ifEmpty { username.ifEmpty { "Usuario" } })
            }
            startActivity(intent)
            finish() // Cierra LoginActivity para que no pueda volver atrás
        }

        // Listener para el texto de Registro
        binding.textGoToRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}
