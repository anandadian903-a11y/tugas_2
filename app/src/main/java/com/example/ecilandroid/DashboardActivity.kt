package com.example.ecilandroid

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val btnMaps = findViewById<Button>(R.id.btnMaps)
        val btnCamera = findViewById<Button>(R.id.btnCamera)
        val btnShare = findViewById<Button>(R.id.btnShare)
        val btnNews = findViewById<Button>(R.id.btnNews)
        val btnRecycler = findViewById<Button>(R.id.btnRecycler)

        btnMaps.setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=Jakarta")))
        }

        btnCamera.setOnClickListener {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            }
        }

        btnShare.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Halo, saya memakai aplikasi Mepsel")
            startActivity(Intent.createChooser(shareIntent, "Kirim teks melalui"))
        }

        btnNews.setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://news.google.com")))
        }

        btnRecycler.setOnClickListener {
            startActivity(Intent(this, NewsActivity::class.java))
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_home -> {
                startActivity(Intent(this, HomeActivity::class.java))
                true
            }
            R.id.menu_logout -> {
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}