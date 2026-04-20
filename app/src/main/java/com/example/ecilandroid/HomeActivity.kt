package com.example.ecilandroid

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var tvEmailHome: TextView
    private lateinit var btnOpenMaps: Button
    private lateinit var btnOpenCamera: Button
    private lateinit var btnShareText: Button
    private lateinit var btnOpenNews: Button
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        tvWelcome = findViewById(R.id.tvWelcome)
        tvEmailHome = findViewById(R.id.tvEmailHome)
        btnOpenMaps = findViewById(R.id.btnOpenMaps)
        btnOpenCamera = findViewById(R.id.btnOpenCamera)
        btnShareText = findViewById(R.id.btnShareText)
        btnOpenNews = findViewById(R.id.btnOpenNews)
        btnLogout = findViewById(R.id.btnLogout)

        val email = intent.getStringExtra("EMAIL_USER")
        if (email != null) {
            tvEmailHome.text = "Email: $email"
        }

        btnOpenMaps.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:0,0?q=Jayapura")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")

            try {
                startActivity(mapIntent)
            } catch (e: Exception) {
                val fallbackIntent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.google.com/maps/search/?api=1&query=Jayapura")
                )
                startActivity(fallbackIntent)
            }
        }

        btnOpenCamera.setOnClickListener {
            val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            if (cameraIntent.resolveActivity(packageManager) != null) {
                startActivity(cameraIntent)
            } else {
                Toast.makeText(this, "Aplikasi kamera tidak tersedia", Toast.LENGTH_SHORT).show()
            }
        }

        btnShareText.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Pesan dari aplikasi")
            shareIntent.putExtra(
                Intent.EXTRA_TEXT,
                "Halo, saya mengirim teks ini dari aplikasi EcilAndroid."
            )
            startActivity(Intent.createChooser(shareIntent, "Kirim teks melalui"))
        }

        btnOpenNews.setOnClickListener {
            val newsIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://news.google.com/")
            )
            startActivity(newsIntent)
        }

        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}