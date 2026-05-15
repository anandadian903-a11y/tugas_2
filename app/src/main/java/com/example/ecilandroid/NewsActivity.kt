package com.example.ecilandroid

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class NewsActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var newsList: ArrayList<NewsModel>
    private lateinit var newsAdapter: NewsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_news)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)

        newsList = arrayListOf(
            NewsModel("Toyota Alphard", "MPV Premium", "Tersedia"),
            NewsModel("Toyota Innova", "MPV Keluarga", "Disewa"),
            NewsModel("Honda Brio", "City Car Hemat", "Tersedia"),
            NewsModel("Mitsubishi Pajero", "SUV Premium", "Tersedia"),
            NewsModel("Toyota Hiace", "Minibus Pariwisata", "Booking"),
            NewsModel("Daihatsu Xenia", "MPV Harian", "Tersedia"),
            NewsModel("Suzuki Ertiga", "MPV Irit", "Disewa"),
            NewsModel("Honda HR-V", "SUV Stylish", "Tersedia"),
            NewsModel("Toyota Fortuner", "SUV Tangguh", "Booking"),
            NewsModel("Avanza Veloz", "Mobil Keluarga", "Tersedia"),
            NewsModel("Nissan Livina", "MPV Nyaman", "Disewa"),
            NewsModel("Wuling Confero", "MPV Ekonomis", "Tersedia"),
            NewsModel("Isuzu Elf", "Minibus Besar", "Booking"),
            NewsModel("Toyota Camry", "Sedan Executive", "Tersedia"),
            NewsModel("Honda Civic", "Sedan Sporty", "Disewa"),
            NewsModel("Hyundai Stargazer", "MPV Modern", "Tersedia"),
            NewsModel("Kijang Innova Zenix", "Hybrid MPV", "Tersedia"),
            NewsModel("Toyota Raize", "Compact SUV", "Booking"),
            NewsModel("Honda Mobilio", "MPV Praktis", "Tersedia"),
            NewsModel("Suzuki XL7", "SUV Keluarga", "Disewa"),
            NewsModel("Mitsubishi Xpander", "MPV Favorit", "Tersedia"),
            NewsModel("Toyota Rush", "SUV Ringkas", "Booking"),
            NewsModel("Honda CR-V", "SUV Premium", "Tersedia"),
            NewsModel("Mazda CX-5", "SUV Mewah", "Disewa"),
            NewsModel("Daihatsu Terios", "SUV Harian", "Tersedia")
        )

        newsAdapter = NewsAdapter(newsList)
        recyclerView.adapter = newsAdapter
    }
}