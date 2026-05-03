package com.example.healthapp.ui

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.healthapp.R
import com.example.healthapp.adapter.HealthAdapter
import com.example.healthapp.data.DatabaseHelper
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HealthListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_health_list)

        val recyclerHealth =
            findViewById<RecyclerView>(
                R.id.recyclerHealth
            )

        val fabTambah =
            findViewById<FloatingActionButton>(
                R.id.fabTambah
            )

        val ivLogout =
            findViewById<ImageView>(
                R.id.ivLogout
            )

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

        recyclerHealth.layoutManager =
            LinearLayoutManager(this)

        val databaseHelper =
            DatabaseHelper(this)

        val listHealth =
            databaseHelper.getAllHealth(
                userId
            )

        val adapter =
            HealthAdapter(listHealth)

        recyclerHealth.adapter = adapter

        fabTambah.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    InputHealthActivity::class.java
                )
            )
        }

        ivLogout.setOnClickListener {

            sharedPreferences.edit()
                .clear()
                .apply()

            Toast.makeText(
                this,
                "Logout berhasil",
                Toast.LENGTH_SHORT
            ).show()

            startActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                )
            )

            finish()
        }
    }
}