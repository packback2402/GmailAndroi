package com.example.gmailui

data class Email(
    val senderName: String,
    val subject: String,
    val preview: String,
    val time: String,
    val firstLetter: String,
    val circleColor: Int,
    val starred: Boolean = false
)