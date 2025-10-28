package com.example.riemon

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.riemon.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Listener para el botón de Registrarse
        binding.buttonRegister.setOnClickListener {
            // Aquí iría tu lógica de registro

            val username = binding.inputEditRegUsername.text.toString()
            val name = binding.inputEditRegName.text.toString()

            val intent = Intent(this, MainActivity::class.java).apply {
                // Enviamos el nombre a la actividad principal
                putExtra("USER_NAME_EXTRA", name.ifEmpty { username.ifEmpty { "Usuario" } })
            }
            // Limpiamos las actividades anteriores (Login) y vamos a Main
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // Listener para el texto de Iniciar Sesión
        binding.textGoToLogin.setOnClickListener {
            finish() // Cierra esta actividad y vuelve a Login
        }
    }
}
