package com.example.mathquizgame

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HighScoreActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_high_score)

        val backButton = findViewById<Button>(R.id.backButton)
        backButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // Optional: closes HighScoreActivity so it doesn't stay in the back stack
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
        // Retrieve and display top 5 scores
        val prefs = getSharedPreferences("scorePrefs", MODE_PRIVATE)
        val scoreList = prefs.getString("scoreList", "") ?: ""
        val scores = scoreList.split(",").filter { it.isNotEmpty() }

        val scoreViews = listOf(
            R.id.score1, R.id.score2, R.id.score3, R.id.score4, R.id.score5
        )

        for (i in scores.indices) {
            findViewById<TextView>(scoreViews[i]).text = "Score ${i + 1}: ${scores[i]}"
        }
    }
}