package com.example.ecilandroid

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailNewsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_news)

        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvDescription = findViewById<TextView>(R.id.tvDescription)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)

        tvTitle.text = intent.getStringExtra("title")
        tvDescription.text = intent.getStringExtra("description")
        tvStatus.text = intent.getStringExtra("status")
    }
}