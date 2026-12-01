package com.example.carteiravirtual.data.db

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "carteira.db"
        const val DATABASE_VERSION = 1
        const val TABLE_NAME = "recurso"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_NAME (
                moeda TEXT PRIMARY KEY,
                nome TEXT NOT NULL,
                valor REAL NOT NULL
            )
        """.trimIndent()
        db.execSQL(createTable)

        inserirMoeda(db, "BRL", "Real")
        inserirMoeda(db, "USD", "Dólar")
        inserirMoeda(db, "EUR", "Euro")
        inserirMoeda(db, "BTC", "Bitcoin")
        inserirMoeda(db, "ETH", "Ethereum")
    }

    private fun inserirMoeda(db: SQLiteDatabase, moeda: String, nome: String) {
        val values = ContentValues().apply {
            put("moeda", moeda)
            put("nome", nome)
            put("valor", 0.0)
        }
        db.insert(TABLE_NAME, null, values)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }
}
