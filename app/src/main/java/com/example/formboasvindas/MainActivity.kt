package com.example.formboasvindas

import android.os.Bundle
import android.content.Intent
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.formboasvindas.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnEntrar.setOnClickListener {
            val nome = binding.etNome.text?.toString()?.trim().orEmpty()
            if (nome.isEmpty()) {
                binding.etNome.error = "Por favor, digite seu nome"
                return@setOnClickListener
            }

            val intent = Intent(this, WelcomeActivity::class.java)
            intent.putExtra(WelcomeActivity.EXTRA_NAME, nome)
            startActivity(intent)
        }
    }
}