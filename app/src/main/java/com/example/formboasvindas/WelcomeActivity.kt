package com.example.formboasvindas

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.formboasvindas.databinding.ActivityWelcomeBinding

class WelcomeActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NAME = "EXTRA_NAME"
    }

    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nome = intent.getStringExtra(EXTRA_NAME).orEmpty()
        binding.tvSaudacao.text = if (nome.isNotBlank()) "Olá, $nome!" else "Olá!"
        // O avatar já está no layout (100dp x 100dp), logo abaixo da mensagem.
    }
}