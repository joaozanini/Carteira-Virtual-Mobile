package com.example.carteiravirtual.controller

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.carteiravirtual.R

import android.widget.TextView
import com.example.carteiravirtual.data.dao.RecursoDAO

import android.content.Intent
import android.view.View

class MainActivity : AppCompatActivity() {
    private lateinit var tvSaldo: TextView
    private lateinit var recursoDAO: RecursoDAO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvSaldo = findViewById(R.id.tvSaldo)
        recursoDAO = RecursoDAO(this)
    }

    override fun onResume() {
        super.onResume()
        mostrarSaldo()
    }

    private fun mostrarSaldo() {
        val real = recursoDAO.getRecursoByMoeda("BRL")

        if(real != null) {
            tvSaldo.text = "R$ %.2f".format(real.valor)
        }
    }

    fun abrirDeposito(view: View) {
        val intent = Intent(this, DepositoActivity::class.java)
        startActivity(intent)
    }

    fun abrirRecursos(view: View) {
        val intent = Intent(this, RecursosActivity::class.java)
        startActivity(intent)
    }

    fun abrirConverter(view: View) {
        val intent = Intent(this, ConverterActivity::class.java)
        startActivity(intent)
    }
}
