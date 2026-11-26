package com.example.lab4

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.OnBackPressedCallback

class RoomListActivity : AppCompatActivity() {

    private lateinit var lvRooms: ListView
    private lateinit var tvHeader: TextView
    private var roomsChanged = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_room_list)

        lvRooms = findViewById(R.id.lvRooms)
        tvHeader = findViewById(R.id.tvRoomListHeader)
        val btnBack = findViewById<Button>(R.id.btnBack)

        refreshList()

        lvRooms.setOnItemClickListener { _, _, position, _ ->
            val room = HotelManager.getRooms()[position]
            val bookAction = if (room.isBooked) "Освободить" else "Забронировать"

            AlertDialog.Builder(this)
                .setTitle("Номер ${room.number}")
                .setMessage(
                    "Этаж: ${room.floor}\nТип: ${room.type}\n" +
                            "Цена: ${room.price} ${HotelManager.currency}\n" +
                            "Статус: ${if (room.isBooked) "забронирован" else "свободен"}"
                )
                .setPositiveButton(bookAction) { _, _ ->
                    HotelManager.toggleBooked(room.number)
                    roomsChanged = true
                    refreshList()
                }
                .setNeutralButton("Удалить") { _, _ ->
                    confirmDelete(room.number)
                }
                .setNegativeButton("Отмена", null)
                .show()
        }

        btnBack.setOnClickListener { finishWithResult() }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                finishWithResult()
            }
        })
    }

    private fun confirmDelete(roomNumber: String) {
        AlertDialog.Builder(this)
            .setTitle("Удаление номера")
            .setMessage("Удалить номер $roomNumber? Действие необратимо.")
            .setPositiveButton("Да, удалить") { _, _ ->
                HotelManager.removeRoom(roomNumber)
                roomsChanged = true
                refreshList()
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun refreshList() {
        val rooms = HotelManager.getRooms()
        tvHeader.text = if (rooms.isEmpty()) {
            "Номеров пока нет. Вернитесь и добавьте номера."
        } else {
            "Список номеров отеля «${HotelManager.hotelName}» (нажмите, чтобы изменить)"
        }

        val displayStrings = rooms.map {
            val status = if (it.isBooked) "Забронирован" else "Свободен"
            "Номер ${it.number}  Этаж ${it.floor}  ${it.type}  ${it.price} ${HotelManager.currency}  $status"
        }

        lvRooms.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, displayStrings)
    }

    private fun finishWithResult() {
        val resultIntent = Intent().apply {
            putExtra("extra_rooms_changed", roomsChanged)
        }
        setResult(RESULT_OK, resultIntent)
        finish()
    }
}