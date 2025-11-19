package com.example.dreamcycle

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.viewpager2.widget.ViewPager2
import com.example.dreamCycle.R
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator

class OnboardingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.fragment_onboarding) // On va créer ce fichier

        // Ici tu configureras le ViewPager plus tard
    }
}
private fun setupClickListeners() {
    binding.btnGetStarted.setOnClickListener {
        val intent = Intent(this, AuthActivity::class.java) // Au lieu de MainActivity
        startActivity(intent)
        finish()
    }
}