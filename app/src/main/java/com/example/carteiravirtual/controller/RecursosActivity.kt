package com.example.carteiravirtual.controller

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.carteiravirtual.R

import android.widget.ArrayAdapter
import android.widget.ListView
import com.example.carteiravirtual.data.dao.RecursoDAO

class RecursosActivity : AppCompatActivity() {
    private lateinit var lvRecursos: ListView
    private lateinit var recursoDAO: RecursoDAO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_recursos)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        lvRecursos = findViewById(R.id.lvRecursos)
        recursoDAO = RecursoDAO(this)
    }

    override fun onResume() {
        super.onResume()
        carregarRecursos()
    }

    private fun carregarRecursos() {
        val recursos = recursoDAO.getAllRecursos()

        val lista = recursos.map { recurso ->
            "${recurso.nome} (${recurso.moeda}): ${formatarValor(recurso.valor, recurso.moeda)}"
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, lista)
        lvRecursos.adapter = adapter
    }

    private fun formatarValor(valor: Double, codigo: String): String {
        return if (codigo == "BTC" || codigo == "ETH") {
            "%.8f".format(valor)
        } else {
            "%.2f".format(valor)
        }
    }
}
