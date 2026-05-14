package com.example.nammaguru

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val tvAppTitle = findViewById<TextView>(R.id.tvAppTitle)
        val tvSubtitle = findViewById<TextView>(R.id.tvSubtitle)

        val btnEnglish = findViewById<Button>(R.id.btnEnglish)
        val btnKannada = findViewById<Button>(R.id.btnKannada)

        val btnFindGuru = findViewById<Button>(R.id.btnFindGuru)
        val btnRegisterGuru = findViewById<Button>(R.id.btnRegisterGuru)
        val btnCalendar = findViewById<Button>(R.id.btnCalendar)
        val btnAppreciation = findViewById<Button>(R.id.btnAppreciation)

        btnEnglish.setOnClickListener {
            getSharedPreferences("settings", MODE_PRIVATE)
                .edit()
                .putString("language", "en")
                .apply()

            tvAppTitle.text = "Nimma-Guru"
            tvSubtitle.text = "Community Mentorship App"
            btnFindGuru.text = "Find Guru"
            btnRegisterGuru.text = "Register as Guru"
            btnCalendar.text = "Class Calendar"
            btnAppreciation.text = "Appreciation / Wall of Fame"
        }

        btnKannada.setOnClickListener {
            getSharedPreferences("settings", MODE_PRIVATE)
                .edit()
                .putString("language", "kn")
                .apply()

            tvAppTitle.text = "ನಿಮ್ಮ ಗುರು"
            tvSubtitle.text = "ಸಮುದಾಯ ಮಾರ್ಗದರ್ಶನ ಅಪ್ಲಿಕೇಶನ್"
            btnFindGuru.text = "ಗುರು ಹುಡುಕಿ"
            btnRegisterGuru.text = "ಗುರುವಾಗಿ ನೋಂದಣಿ ಮಾಡಿ"
            btnCalendar.text = "ತರಗತಿ ವೇಳಾಪಟ್ಟಿ"
            btnAppreciation.text = "ಕೃತಜ್ಞತೆ / ಗೌರವ ಗೋಡೆ"
        }

        btnFindGuru.setOnClickListener {
            startActivity(Intent(this, GuruSearchActivity::class.java))
        }

        btnRegisterGuru.setOnClickListener {
            startActivity(Intent(this, GuruRegisterActivity::class.java))
        }

        btnCalendar.setOnClickListener {
            startActivity(Intent(this, CalendarActivity::class.java))
        }

        btnAppreciation.setOnClickListener {
            startActivity(Intent(this, AppreciationActivity::class.java))
        }
    }
}
