package com.example.nammaguru

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class GuruRegisterActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private var appLanguage: String = "en"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_guru_register)

        db = FirebaseFirestore.getInstance()

        appLanguage = getSharedPreferences("settings", MODE_PRIVATE)
            .getString("language", "en") ?: "en"

        val tvRegisterTitle = findViewById<TextView>(R.id.tvRegisterTitle)
        val etGuruName = findViewById<EditText>(R.id.etGuruName)
        val etVillage = findViewById<EditText>(R.id.etVillage)
        val etSkills = findViewById<EditText>(R.id.etSkills)
        val etFreeHours = findViewById<EditText>(R.id.etFreeHours)
        val etContact = findViewById<EditText>(R.id.etContact)
        val etLanguage = findViewById<EditText>(R.id.etLanguage)
        val btnSaveGuru = findViewById<Button>(R.id.btnSaveGuru)
        val tvRegisterStatus = findViewById<TextView>(R.id.tvRegisterStatus)

        if (appLanguage == "kn") {
            tvRegisterTitle.text = "ಗುರುವಾಗಿ ನೋಂದಣಿ ಮಾಡಿ"
            etGuruName.hint = "ಗುರುವಿನ ಹೆಸರು"
            etVillage.hint = "ಗ್ರಾಮ / ರಸ್ತೆ"
            etSkills.hint = "ಕೌಶಲ್ಯಗಳು ಉದಾ: Math, Science"
            etFreeHours.hint = "ಉಚಿತ ಸಮಯ ಉದಾ: ಭಾನುವಾರ 10 AM"
            etContact.hint = "ಸಂಪರ್ಕ ಸಂಖ್ಯೆ"
            etLanguage.hint = "ಭಾಷೆ ಉದಾ: ಕನ್ನಡ"
            btnSaveGuru.text = "ಗುರು ಪ್ರೊಫೈಲ್ ಉಳಿಸಿ"
        } else {
            tvRegisterTitle.text = "Register as Guru"
            etGuruName.hint = "Guru Name"
            etVillage.hint = "Village / Street"
            etSkills.hint = "Skills e.g. Math, Science"
            etFreeHours.hint = "Free hours e.g. Sunday 10 AM"
            etContact.hint = "Contact Number"
            etLanguage.hint = "Language e.g. Kannada"
            btnSaveGuru.text = "Save Guru Profile"
        }

        btnSaveGuru.setOnClickListener {
            val name = etGuruName.text.toString().trim()
            val village = etVillage.text.toString().trim()
            val skillsText = etSkills.text.toString().trim()
            val freeHours = etFreeHours.text.toString().trim()
            val contact = etContact.text.toString().trim()
            val language = etLanguage.text.toString().trim()

            if (name.isEmpty() || village.isEmpty() || skillsText.isEmpty()) {
                tvRegisterStatus.text = if (appLanguage == "kn") {
                    "ದಯವಿಟ್ಟು ಹೆಸರು, ಗ್ರಾಮ ಮತ್ತು ಕೌಶಲ್ಯಗಳನ್ನು ನಮೂದಿಸಿ"
                } else {
                    "Please enter name, village and skills"
                }
            } else {
                val skills = skillsText.split(",").map { it.trim() }

                val guru = Guru(name, village, skills, freeHours, contact, language)

                db.collection("gurus")
                    .add(guru)
                    .addOnSuccessListener {
                        tvRegisterStatus.text = if (appLanguage == "kn") {
                            "ಗುರು ಪ್ರೊಫೈಲ್ ಯಶಸ್ವಿಯಾಗಿ ಉಳಿಸಲಾಗಿದೆ"
                        } else {
                            "Guru profile saved successfully"
                        }

                        etGuruName.text.clear()
                        etVillage.text.clear()
                        etSkills.text.clear()
                        etFreeHours.text.clear()
                        etContact.text.clear()
                        etLanguage.text.clear()
                    }
                    .addOnFailureListener { e ->
                        tvRegisterStatus.text = "Error: ${e.message}"
                    }
            }
        }
    }
}
