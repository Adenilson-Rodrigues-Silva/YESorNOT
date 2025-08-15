package com.example.yesornot


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView


class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val tvAttempts = findViewById<TextView>(R.id.tvAttempts)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val attempts = intent.getIntExtra("NO_CLICK_COUNT", 0)
        tvAttempts.text = "Você tentou $attempts vezes no NÃO"

        btnBack.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
