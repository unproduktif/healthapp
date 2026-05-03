package com.example.healthapp.data

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(
        context,
        DATABASE_NAME,
        null,
        DATABASE_VERSION
    ) {

    companion object {

        private const val DATABASE_NAME =
            "health.db"

        private const val DATABASE_VERSION = 2

        // USER TABLE

        private const val TABLE_USER =
            "users"

        private const val COLUMN_USER_ID =
            "user_id"

        private const val COLUMN_NAMA =
            "nama"

        private const val COLUMN_EMAIL =
            "email"

        private const val COLUMN_PASSWORD =
            "password"

        // HEALTH TABLE

        private const val TABLE_HEALTH =
            "health_data"

        private const val COLUMN_ID =
            "id"

        private const val COLUMN_HEALTH_USER_ID =
            "health_user_id"

        private const val COLUMN_PENYAKIT =
            "penyakit"

        private const val COLUMN_DESKRIPSI =
            "deskripsi"

        private const val COLUMN_RISIKO =
            "risiko"
    }

    override fun onCreate(db: SQLiteDatabase) {

        val createUserTable = """
            CREATE TABLE $TABLE_USER (

                $COLUMN_USER_ID INTEGER PRIMARY KEY AUTOINCREMENT,

                $COLUMN_NAMA TEXT,

                $COLUMN_EMAIL TEXT UNIQUE,

                $COLUMN_PASSWORD TEXT

            )
        """.trimIndent()

        val createHealthTable = """
            CREATE TABLE $TABLE_HEALTH (

                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,

                $COLUMN_HEALTH_USER_ID INTEGER,

                $COLUMN_PENYAKIT TEXT,

                $COLUMN_DESKRIPSI TEXT,

                $COLUMN_RISIKO TEXT

            )
        """.trimIndent()

        db.execSQL(createUserTable)

        db.execSQL(createHealthTable)
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {

        db.execSQL(
            "DROP TABLE IF EXISTS $TABLE_USER"
        )

        db.execSQL(
            "DROP TABLE IF EXISTS $TABLE_HEALTH"
        )

        onCreate(db)
    }

    // REGISTER USER

    fun registerUser(
        nama: String,
        email: String,
        password: String
    ): Boolean {

        val db = writableDatabase

        val values = ContentValues()

        values.put(COLUMN_NAMA, nama)

        values.put(COLUMN_EMAIL, email)

        values.put(COLUMN_PASSWORD, password)

        val result = db.insert(
            TABLE_USER,
            null,
            values
        )

        return result != -1L
    }

    // LOGIN USER

    fun loginUser(
        email: String,
        password: String
    ): Int {

        val db = readableDatabase

        val query = """
            SELECT * FROM $TABLE_USER
            WHERE $COLUMN_EMAIL=?
            AND $COLUMN_PASSWORD=?
        """.trimIndent()

        val cursor = db.rawQuery(
            query,
            arrayOf(email, password)
        )

        var userId = -1

        if (cursor.moveToFirst()) {

            userId =
                cursor.getInt(
                    cursor.getColumnIndexOrThrow(
                        COLUMN_USER_ID
                    )
                )
        }

        cursor.close()

        return userId
    }

    // INSERT HEALTH

    fun insertHealth(
        userId: Int,
        penyakit: String,
        deskripsi: String,
        risiko: String
    ): Boolean {

        val db = writableDatabase

        val values = ContentValues()

        values.put(
            COLUMN_HEALTH_USER_ID,
            userId
        )

        values.put(
            COLUMN_PENYAKIT,
            penyakit
        )

        values.put(
            COLUMN_DESKRIPSI,
            deskripsi
        )

        values.put(
            COLUMN_RISIKO,
            risiko
        )

        val result = db.insert(
            TABLE_HEALTH,
            null,
            values
        )

        return result != -1L
    }

    // GET USER HEALTH DATA

    fun getAllHealth(
        userId: Int
    ): ArrayList<HealthEntity> {

        val listHealth =
            arrayListOf<HealthEntity>()

        val db = readableDatabase

        val query = """
            SELECT * FROM $TABLE_HEALTH
            WHERE $COLUMN_HEALTH_USER_ID=?
        """.trimIndent()

        val cursor = db.rawQuery(
            query,
            arrayOf(userId.toString())
        )

        if (cursor.moveToFirst()) {

            do {

                val penyakit =
                    cursor.getString(
                        cursor.getColumnIndexOrThrow(
                            COLUMN_PENYAKIT
                        )
                    )

                val deskripsi =
                    cursor.getString(
                        cursor.getColumnIndexOrThrow(
                            COLUMN_DESKRIPSI
                        )
                    )

                val risiko =
                    cursor.getString(
                        cursor.getColumnIndexOrThrow(
                            COLUMN_RISIKO
                        )
                    )

                val data = HealthEntity(
                    penyakit,
                    risiko,
                    deskripsi
                )

                listHealth.add(data)

            } while (cursor.moveToNext())
        }

        cursor.close()

        return listHealth
    }
}