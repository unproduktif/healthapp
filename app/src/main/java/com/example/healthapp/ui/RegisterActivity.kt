package com.example.healthapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import com.example.healthapp.R
import com.example.healthapp.data.DatabaseHelper

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_register)

        val etNama =
            findViewById<EditText>(R.id.etNama)

        val etEmail =
            findViewById<EditText>(R.id.etEmail)

        val etPassword =
            findViewById<EditText>(R.id.etPassword)

        val btnRegister =
            findViewById<AppCompatButton>(R.id.btnRegister)

        val databaseHelper =
            DatabaseHelper(this)

        btnRegister.setOnClickListener {

            val nama =
                etNama.text.toString()

            val email =
                etEmail.text.toString()

            val password =
                etPassword.text.toString()

            if (
                nama.isEmpty() ||
                email.isEmpty() ||
                password.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Input tidak boleh kosong",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val result =
                    databaseHelper.registerUser(
                        nama,
                        email,
                        password
                    )

                if (result) {

                    Toast.makeText(
                        this,
                        "Registrasi berhasil",
                        Toast.LENGTH_SHORT
                    ).show()

                    startActivity(
                        Intent(
                            this,
                            LoginActivity::class.java
                        )
                    )

                    finish()

                } else {

                    Toast.makeText(
                        this,
                        "Email sudah digunakan",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}