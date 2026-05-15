package com.example.ecilandroid

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailCarActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_car)

        val tvDetailCarName = findViewById<TextView>(R.id.tvDetailCarName)
        val tvDetailCarType = findViewById<TextView>(R.id.tvDetailCarType)
        val tvDetailCarPrice = findViewById<TextView>(R.id.tvDetailCarPrice)
        val tvDetailCarStatus = findViewById<TextView>(R.id.tvDetailCarStatus)

        val name = intent.getStringExtra("name")
        val type = intent.getStringExtra("type")
        val price = intent.getStringExtra("price")
        val status = intent.getStringExtra("status")

        tvDetailCarName.text = name
        tvDetailCarType.text = type
        tvDetailCarPrice.text = price
        tvDetailCarStatus.text = status
    }
}