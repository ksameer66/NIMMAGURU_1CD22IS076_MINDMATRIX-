package com.example.nammaguru

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class GuruSearchActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private var language: String = "en"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_guru_search)

        db = FirebaseFirestore.getInstance()

        language = getSharedPreferences("settings", MODE_PRIVATE)
            .getString("language", "en") ?: "en"

        val tvSearchTitle = findViewById<TextView>(R.id.tvSearchTitle)
        val etSkillSearch = findViewById<EditText>(R.id.etSkillSearch)
        val btnSearchGuru = findViewById<Button>(R.id.btnSearchGuru)
        val tvGuruResults = findViewById<TextView>(R.id.tvGuruResults)

        if (language == "kn") {
            tvSearchTitle.text = "ಗುರು ಹುಡುಕಿ"
            etSkillSearch.hint = "ಕೌಶಲ್ಯ ಹುಡುಕಿ ಉದಾ: Math"
            btnSearchGuru.text = "ಹುಡುಕಿ"
            tvGuruResults.text = "ಗುರು ಫಲಿತಾಂಶಗಳು ಇಲ್ಲಿ ಕಾಣಿಸುತ್ತವೆ"
        } else {
            tvSearchTitle.text = "Find Guru"
            etSkillSearch.hint = "Search skill e.g. Math"
            btnSearchGuru.text = "Search"
            tvGuruResults.text = "Guru results will appear here"
        }

        btnSearchGuru.setOnClickListener {
            val skill = etSkillSearch.text.toString().trim()

            if (skill.isEmpty()) {
                tvGuruResults.text = if (language == "kn") {
                    "ದಯವಿಟ್ಟು ಕೌಶಲ್ಯ ನಮೂದಿಸಿ"
                } else {
                    "Please enter a skill"
                }
            } else {
                searchGurus(skill, tvGuruResults)
            }
        }
    }

    private fun searchGurus(skill: String, tvGuruResults: TextView) {
        db.collection("gurus")
            .whereArrayContains("skills", skill)
            .get()
            .addOnSuccessListener { result ->
                if (result.isEmpty) {
                    tvGuruResults.text = if (language == "kn") {
                        "$skill ಗೆ ಗುರುಗಳು ಸಿಗಲಿಲ್ಲ"
                    } else {
                        "No gurus found for $skill"
                    }
                } else {
                    val builder = StringBuilder()

                    for (document in result) {
                        val guru = document.toObject(Guru::class.java)

                        if (language == "kn") {
                            builder.append("ಹೆಸರು: ${guru.name}\n")
                            builder.append("ಗ್ರಾಮ: ${guru.village}\n")
                            builder.append("ಕೌಶಲ್ಯಗಳು: ${guru.skills.joinToString(", ")}\n")
                            builder.append("ಉಚಿತ ಸಮಯ: ${guru.freeHours}\n")
                            builder.append("ಸಂಪರ್ಕ: ${guru.contact}\n")
                            builder.append("ಭಾಷೆ: ${guru.language}\n")
                        } else {
                            builder.append("Name: ${guru.name}\n")
                            builder.append("Village: ${guru.village}\n")
                            builder.append("Skills: ${guru.skills.joinToString(", ")}\n")
                            builder.append("Free Hours: ${guru.freeHours}\n")
                            builder.append("Contact: ${guru.contact}\n")
                            builder.append("Language: ${guru.language}\n")
                        }

                        builder.append("\n----------------------\n\n")
                    }

                    tvGuruResults.text = builder.toString()
                }
            }
            .addOnFailureListener { e ->
                tvGuruResults.text = "Error: ${e.message}"
            }
    }
}
