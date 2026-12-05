package com.example.carteiravirtual.controller

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.carteiravirtual.R
import com.example.carteiravirtual.data.dao.RecursoDAO

class DepositoActivity : AppCompatActivity() {
    private lateinit var etValor: EditText
    private lateinit var recursoDAO: RecursoDAO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_deposito)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etValor = findViewById(R.id.etValor)
        recursoDAO = RecursoDAO(this)
    }

    fun depositar(view: View) {
        if (etValor.text.isNotEmpty()) {
            try {
                val valor: Double = etValor.text.toString().replace(",", ".").toDouble()

                if (valor > 0) {
                    val real = recursoDAO.getRecursoByMoeda("BRL")

                    if (real != null) {
                        recursoDAO.updateValor("BRL", real.valor + valor)
                        Toast.makeText(this, "Depósito realizado", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                } else {
                    Toast.makeText(this, "Informe um valor maior que zero", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this, "Valor inválido", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Informe o valor do depósito", Toast.LENGTH_SHORT).show()
        }
    }
}
