package com.example.dreamcycle

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import com.example.dreamcycle.databinding.ActivityAuthBinding
import com.google.android.material.textfield.TextInputEditText

class AuthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAuthBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Bouton de connexion
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            if (validateInputs(email, password)) {
                // Simulation de connexion réussie
                loginUser(email, password)
            }
        }

        // Bouton création de compte
        binding.btnSignUp.setOnClickListener {
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
        }

        // Mot de passe oublié
        binding.tvForgotPassword.setOnClickListener {
            Toast.makeText(this, "Fonctionnalité à venir", Toast.LENGTH_SHORT).show()
        }
    }

    private fun validateInputs(email: String, password: String): Boolean {
        if (email.isEmpty()) {
            binding.etEmail.error = "L'email est requis"
            return false
        }

        if (password.isEmpty()) {
            binding.etPassword.error = "Le mot de passe est requis"
            return false
        }

        if (password.length < 6) {
            binding.etPassword.error = "Le mot de passe doit contenir au moins 6 caractères"
            return false
        }

        return true
    }

    private fun loginUser(email: String, password: String) {
        // Pour l'instant, simulation de connexion
        // Plus tard: appel API ou vérification base de données

        Toast.makeText(this, "Connexion en cours...", Toast.LENGTH_SHORT).show()

        // Simulation réussie après 1 seconde
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }, 1000)
    }
}