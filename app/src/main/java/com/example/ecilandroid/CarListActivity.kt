package com.example.ecilandroid

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CarListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var carList: ArrayList<CarModel>
    private lateinit var carAdapter: CarAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_car_list)

        recyclerView = findViewById(R.id.recyclerViewCar)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)

        carList = ArrayList()

        carList.add(CarModel("Toyota Avanza", "MPV • Manual", "Rp350.000 / hari", "Tersedia"))
        carList.add(CarModel("Honda Brio", "City Car • Automatic", "Rp300.000 / hari", "Tersedia"))
        carList.add(CarModel("Toyota Innova Reborn", "MPV • Automatic", "Rp550.000 / hari", "Disewa"))
        carList.add(CarModel("Daihatsu Xenia", "MPV • Manual", "Rp340.000 / hari", "Tersedia"))
        carList.add(CarModel("Mitsubishi Xpander", "MPV • Automatic", "Rp500.000 / hari", "Tersedia"))
        carList.add(CarModel("Suzuki Ertiga", "MPV • Manual", "Rp360.000 / hari", "Tersedia"))
        carList.add(CarModel("Toyota Fortuner", "SUV • Automatic", "Rp900.000 / hari", "Disewa"))
        carList.add(CarModel("Pajero Sport", "SUV • Automatic", "Rp950.000 / hari", "Tersedia"))
        carList.add(CarModel("Honda Mobilio", "MPV • Manual", "Rp330.000 / hari", "Tersedia"))
        carList.add(CarModel("Toyota Agya", "City Car • Manual", "Rp250.000 / hari", "Tersedia"))
        carList.add(CarModel("Honda HR-V", "SUV • Automatic", "Rp700.000 / hari", "Disewa"))
        carList.add(CarModel("Toyota Alphard", "Luxury MPV • Automatic", "Rp1.800.000 / hari", "Tersedia"))
        carList.add(CarModel("Wuling Air EV", "Electric • Automatic", "Rp450.000 / hari", "Tersedia"))
        carList.add(CarModel("Nissan Livina", "MPV • Manual", "Rp345.000 / hari", "Tersedia"))
        carList.add(CarModel("Hyundai Stargazer", "MPV • Automatic", "Rp520.000 / hari", "Tersedia"))

        carAdapter = CarAdapter(carList)
        recyclerView.adapter = carAdapter
    }
}