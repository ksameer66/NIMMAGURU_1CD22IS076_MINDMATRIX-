package com.example.nammaguru

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class AppreciationActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var tvWallOfFame: TextView
    private var language: String = "en"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_appreciation)

        db = FirebaseFirestore.getInstance()

        language = getSharedPreferences("settings", MODE_PRIVATE)
            .getString("language", "en") ?: "en"

        val tvAppreciationTitle = findViewById<TextView>(R.id.tvAppreciationTitle)
        val tvAppreciationSubtitle = findViewById<TextView>(R.id.tvAppreciationSubtitle)
        val etStudentName = findViewById<EditText>(R.id.etStudentName)
        val etGuruName = findViewById<EditText>(R.id.etGuruName)
        val etThankYouMessage = findViewById<EditText>(R.id.etThankYouMessage)
        val btnGenerateNote = findViewById<Button>(R.id.btnGenerateNote)
        val btnSaveAppreciation = findViewById<Button>(R.id.btnSaveAppreciation)
        val tvAppreciationStatus = findViewById<TextView>(R.id.tvAppreciationStatus)
        tvWallOfFame = findViewById(R.id.tvWallOfFame)

        if (language == "kn") {
            tvAppreciationTitle.text = "ಕೃತಜ್ಞತೆ / ಗೌರವ ಗೋಡೆ"
            tvAppreciationSubtitle.text = "ಸಮುದಾಯಕ್ಕೆ ಸಹಾಯ ಮಾಡಿದ ಗುರುಗಳಿಗೆ ಧನ್ಯವಾದ ತಿಳಿಸಿ."
            etStudentName.hint = "ವಿದ್ಯಾರ್ಥಿಯ ಹೆಸರು"
            etGuruName.hint = "ಗುರುವಿನ ಹೆಸರು"
            etThankYouMessage.hint = "ಧನ್ಯವಾದ ಸಂದೇಶ ಬರೆಯಿರಿ"
            btnGenerateNote.text = "AI ಧನ್ಯವಾದ ರಚಿಸಿ"
            btnSaveAppreciation.text = "ಕೃತಜ್ಞತೆ ಪೋಸ್ಟ್ ಮಾಡಿ"
            tvWallOfFame.text = "ಗೌರವ ಗೋಡೆ ಟಿಪ್ಪಣಿಗಳು ಇಲ್ಲಿ ಕಾಣಿಸುತ್ತವೆ"
        } else {
            tvAppreciationTitle.text = "Appreciation / Wall of Fame"
            tvAppreciationSubtitle.text = "Thank your Guru for helping the community."
            etStudentName.hint = "Student Name"
            etGuruName.hint = "Guru Name"
            etThankYouMessage.hint = "Write thank you note"
            btnGenerateNote.text = "Generate AI Thank You"
            btnSaveAppreciation.text = "Post Appreciation"
            tvWallOfFame.text = "Wall of Fame notes will appear here"
        }

        loadAppreciations()

        btnGenerateNote.setOnClickListener {
            val guruName = etGuruName.text.toString().trim()

            if (guruName.isEmpty()) {
                tvAppreciationStatus.text = if (language == "kn") {
                    "ಮೊದಲು ಗುರುವಿನ ಹೆಸರು ನಮೂದಿಸಿ"
                } else {
                    "Enter Guru name first"
                }
            } else {
                etThankYouMessage.setText(
                    if (language == "kn") {
                        "ಧನ್ಯವಾದಗಳು, $guruName, ನಿಮ್ಮ ಜ್ಞಾನವನ್ನು ಹಂಚಿಕೊಂಡು ವಿದ್ಯಾರ್ಥಿಗಳಿಗೆ ಸಹನೆಯಿಂದ ಕಲಿಯಲು ಸಹಾಯ ಮಾಡಿದಕ್ಕಾಗಿ."
                    } else {
                        "Thank you, $guruName, for sharing your knowledge and helping students learn with patience and care."
                    }
                )
            }
        }

        btnSaveAppreciation.setOnClickListener {
            val studentName = etStudentName.text.toString().trim()
            val guruName = etGuruName.text.toString().trim()
            val message = etThankYouMessage.text.toString().trim()

            if (studentName.isEmpty() || guruName.isEmpty() || message.isEmpty()) {
                tvAppreciationStatus.text = if (language == "kn") {
                    "ದಯವಿಟ್ಟು ಎಲ್ಲಾ ವಿವರಗಳನ್ನು ಭರ್ತಿ ಮಾಡಿ"
                } else {
                    "Please fill all fields"
                }
            } else {
                val appreciation = hashMapOf(
                    "studentName" to studentName,
                    "guruName" to guruName,
                    "message" to message
                )

                db.collection("appreciations")
                    .add(appreciation)
                    .addOnSuccessListener {
                        tvAppreciationStatus.text = if (language == "kn") {
                            "ಕೃತಜ್ಞತೆ ಯಶಸ್ವಿಯಾಗಿ ಪೋಸ್ಟ್ ಆಯಿತು"
                        } else {
                            "Appreciation posted successfully"
                        }

                        etStudentName.text.clear()
                        etGuruName.text.clear()
                        etThankYouMessage.text.clear()

                        loadAppreciations()
                    }
                    .addOnFailureListener { e ->
                        tvAppreciationStatus.text = "Error: ${e.message}"
                    }
            }
        }
    }

    private fun loadAppreciations() {
        db.collection("appreciations")
            .get()
            .addOnSuccessListener { result ->
                if (result.isEmpty) {
                    tvWallOfFame.text = if (language == "kn") {
                        "ಇನ್ನೂ ಯಾವುದೇ ಕೃತಜ್ಞತೆ ಟಿಪ್ಪಣಿಗಳಿಲ್ಲ"
                    } else {
                        "No appreciation notes yet"
                    }
                } else {
                    val builder = StringBuilder()

                    if (language == "kn") {
                        builder.append("ಗೌರವ ಗೋಡೆ\n\n")
                    } else {
                        builder.append("Wall of Fame Notes\n\n")
                    }

                    for (document in result) {
                        val studentName = document.getString("studentName") ?: ""
                        val guruName = document.getString("guruName") ?: ""
                        val message = document.getString("message") ?: ""

                        if (language == "kn") {
                            builder.append("ಗುರು: $guruName\n")
                            builder.append("ವಿದ್ಯಾರ್ಥಿ: $studentName\n")
                            builder.append("ಟಿಪ್ಪಣಿ: $message\n")
                        } else {
                            builder.append("Guru: $guruName\n")
                            builder.append("From: $studentName\n")
                            builder.append("Note: $message\n")
                        }

                        builder.append("\n----------------------\n\n")
                    }

                    tvWallOfFame.text = builder.toString()
                }
            }
            .addOnFailureListener { e ->
                tvWallOfFame.text = "Error: ${e.message}"
            }
    }
}
