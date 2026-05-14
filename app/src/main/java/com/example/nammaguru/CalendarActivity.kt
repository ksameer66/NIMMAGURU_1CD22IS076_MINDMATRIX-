package com.example.nammaguru

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CalendarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calendar)

        val tvCalendarTitle = findViewById<TextView>(R.id.tvCalendarTitle)
        val tvClassList = findViewById<TextView>(R.id.tvClassList)

        val language = getSharedPreferences("settings", MODE_PRIVATE)
            .getString("language", "en")

        if (language == "kn") {
            tvCalendarTitle.text = "ತರಗತಿ ವೇಳಾಪಟ್ಟಿ"

            tvClassList.text = """
                ಮುಂದಿನ ಸ್ಥಳೀಯ ತರಗತಿಗಳು

                ಗಣಿತ ತರಗತಿ
                ಗುರು: Suresh Sir
                ಸ್ಥಳ: ಸಮುದಾಯ ಭವನ, Mysuru
                ಸಮಯ: ಭಾನುವಾರ 10 AM - 12 PM

                ----------------------

                ವಿಜ್ಞಾನ ತರಗತಿ
                ಗುರು: Ramesh Sir
                ಸ್ಥಳ: ಸಮುದಾಯ ಭವನ, Mandya
                ಸಮಯ: ಶನಿವಾರ 4 PM - 6 PM

                ----------------------

                ಇಂಗ್ಲಿಷ್ ತರಗತಿ
                ಗುರು: Lakshmi Ma'am
                ಸ್ಥಳ: Community Hall, Bengaluru
                ಸಮಯ: ಭಾನುವಾರ 4 PM - 5 PM
            """.trimIndent()
        } else {
            tvCalendarTitle.text = "Class Calendar"

            tvClassList.text = """
                Upcoming Local Sessions

                Math Class
                Guru: Suresh Sir
                Place: Samudaya Bhavana, Mysuru
                Time: Sunday 10 AM - 12 PM

                ----------------------

                Science Class
                Guru: Ramesh Sir
                Place: Samudaya Bhavana, Mandya
                Time: Saturday 4 PM - 6 PM

                ----------------------

                English Class
                Guru: Lakshmi Ma'am
                Place: Community Hall, Bengaluru
                Time: Sunday 4 PM - 5 PM
            """.trimIndent()
        }
    }
}
