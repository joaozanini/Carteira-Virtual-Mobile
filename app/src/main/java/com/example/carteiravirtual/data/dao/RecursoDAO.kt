package com.example.carteiravirtual.data.dao

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import com.example.carteiravirtual.data.db.DBHelper
import com.example.carteiravirtual.model.Recurso

class RecursoDAO(private val context: Context) {

    private val dbHelper = DBHelper(context)

    fun getAllRecursos(): List<Recurso> {
        val db = dbHelper.readableDatabase
        val cursor: Cursor = db.query(DBHelper.TABLE_NAME, null, null,
            null, null, null, null)
        val recursos = mutableListOf<Recurso>()
        while (cursor.moveToNext()) {
            val moeda = cursor.getString(cursor.getColumnIndexOrThrow("moeda"))
            val nome = cursor.getString(cursor.getColumnIndexOrThrow("nome"))
            val valor = cursor.getDouble(cursor.getColumnIndexOrThrow("valor"))
            recursos.add(Recurso(moeda, nome, valor))
        }
        cursor.close()
        db.close()
        return recursos
    }

    fun getRecursoByMoeda(moeda: String): Recurso? {
        val db = dbHelper.readableDatabase
        val cursor: Cursor = db.query(DBHelper.TABLE_NAME, null,
            "moeda=?", arrayOf(moeda), null, null, null)

        var recurso: Recurso? = null
        if (cursor.moveToFirst()) {
            val nome = cursor.getString(cursor.getColumnIndexOrThrow("nome"))
            val valor = cursor.getDouble(cursor.getColumnIndexOrThrow("valor"))
            recurso = Recurso(moeda, nome, valor)
        }
        cursor.close()
        db.close()
        return recurso
    }

    fun updateValor(moeda: String, valor: Double): Int {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("valor", valor)
        }
        val rowsAffected = db.update(DBHelper.TABLE_NAME, values,
            "moeda=?", arrayOf(moeda))
        db.close()
        return rowsAffected
    }
}
