package com.example.nammaguru

data class Guru(
    val name: String = "",
    val village: String = "",
    val skills: List<String> = emptyList(),
    val freeHours: String = "",
    val contact: String = "",
    val language: String = ""
)
