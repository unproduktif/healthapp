package com.example.healthapp.ui

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.healthapp.R
import com.example.healthapp.data.DatabaseHelper

class InputHealthActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_input_health)

        val etPenyakit =
            findViewById<EditText>(R.id.etPenyakit)

        val etDeskripsi =
            findViewById<EditText>(R.id.etDeskripsi)

        val spRisiko =
            findViewById<Spinner>(R.id.spRisiko)

        val btnSimpan =
            findViewById<Button>(R.id.btnSimpan)

        val databaseHelper =
            DatabaseHelper(this)

        val sharedPreferences: SharedPreferences =
            getSharedPreferences(
                "LOGIN_SESSION",
                MODE_PRIVATE
            )

        val userId =
            sharedPreferences.getInt(
                "user_id",
                -1
            )

        val dataRisiko = arrayOf(
            "Risiko Rendah",
            "Risiko Sedang",
            "Risiko Tinggi"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            dataRisiko
        )

        spRisiko.adapter = adapter

        btnSimpan.setOnClickListener {

            val penyakit =
                etPenyakit.text.toString()

            val deskripsi =
                etDeskripsi.text.toString()

            val risiko =
                spRisiko.selectedItem.toString()

            if (
                penyakit.isEmpty() ||
                deskripsi.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Input tidak boleh kosong",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val result =
                    databaseHelper.insertHealth(
                        userId,
                        penyakit,
                        deskripsi,
                        risiko
                    )

                if (result) {

                    Toast.makeText(
                        this,
                        "Data berhasil disimpan",
                        Toast.LENGTH_SHORT
                    ).show()

                    startActivity(
                        Intent(
                            this,
                            HealthListActivity::class.java
                        )
                    )

                    finish()
                }
            }
        }
    }
}