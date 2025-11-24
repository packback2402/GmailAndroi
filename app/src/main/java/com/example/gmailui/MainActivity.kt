package com.example.gmailui

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var rvEmails: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvEmails = findViewById(R.id.rvEmails)
        rvEmails.layoutManager = LinearLayoutManager(this)

        val data = createDummyEmails()
        rvEmails.adapter = EmailAdapter(data)
    }

    private fun createDummyEmails(): List<Email> {
        return listOf(
            Email(
                senderName = "Edurila.com",
                subject = "$19 Only (First 10 spots) - Bestselling...",
                preview = "Are you looking to learn Web Designing...",
                time = "12:34 PM",
                firstLetter = "E",
                circleColor = Color.parseColor("#3F51B5"),
                starred = true
            ),
            Email(
                senderName = "Chris Abad",
                subject = "Help make Campaign Monitor better",
                preview = "Let us know your thoughts! No Images...",
                time = "11:22 AM",
                firstLetter = "C",
                circleColor = Color.parseColor("#FF7043")
            ),
            Email(
                senderName = "Tuto.com",
                subject = "8h de formation gratuite...",
                preview = "Photoshop, SEO, Blender, CSS, WordPress...",
                time = "11:04 AM",
                firstLetter = "T",
                circleColor = Color.parseColor("#8BC34A")
            ),
            Email(
                senderName = "support",
                subject = "Société Ovh : suivi de vos services",
                preview = "SAS OVH - http://www.ovh.com...",
                time = "10:26 AM",
                firstLetter = "S",
                circleColor = Color.parseColor("#90A4AE")
            ),
            Email(
                senderName = "Matt from Ionic",
                subject = "The New Ionic Creator Is Here!",
                preview = "Announcing the all-new Creator, build ...",
                time = "10:01 AM",
                firstLetter = "M",
                circleColor = Color.parseColor("#AED581"),
                starred = true
            )
        )
    }
}