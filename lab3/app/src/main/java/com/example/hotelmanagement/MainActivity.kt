package com.example.hotelmanagement

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etRoomNumber: EditText
    private lateinit var etFloor: EditText
    private lateinit var etPrice: EditText
    private lateinit var rgRoomType: RadioGroup
    private lateinit var btnAdd: Button
    private lateinit var tvResult: TextView

    private val hotelManager = HotelManager()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etRoomNumber = findViewById(R.id.etRoomNumber)
        etFloor = findViewById(R.id.etFloor)
        etPrice = findViewById(R.id.etPrice)
        rgRoomType = findViewById(R.id.rgRoomType)
        btnAdd = findViewById(R.id.btnAdd)
        tvResult = findViewById(R.id.tvResult)

        btnAdd.setOnClickListener { addRoom() }
    }

    private fun addRoom() {
        val roomNumber = etRoomNumber.text.toString()
        val floor = etFloor.text.toString()
        val price = etPrice.text.toString()

        val roomType = when (rgRoomType.checkedRadioButtonId) {
            R.id.rbEconomy -> "Эконом"
            R.id.rbStandard -> "Стандарт"
            R.id.rbLux -> "Люкс"
            else -> "Не выбран"
        }

        val errorMsg = hotelManager.addRoom(roomNumber, floor, price, roomType)

        if (errorMsg != null) {
            Toast.makeText(this, errorMsg, Toast.LENGTH_SHORT).show()
        } else {
            tvResult.text = hotelManager.getRoomsText()
            etRoomNumber.text.clear()
            etFloor.text.clear()
            etPrice.text.clear()
            rgRoomType.check(R.id.rbEconomy)
        }
    }
}