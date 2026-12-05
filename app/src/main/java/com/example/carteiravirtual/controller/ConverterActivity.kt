package com.example.carteiravirtual.controller

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.carteiravirtual.R
import com.example.carteiravirtual.data.dao.RecursoDAO
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import com.example.carteiravirtual.data.api.CotacaoResponse
import com.example.carteiravirtual.data.api.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ConverterActivity : AppCompatActivity() {

    private lateinit var spOrigem : Spinner;
    private lateinit var spDestino : Spinner;
    private lateinit var etValor : EditText;
    private lateinit var btnConverter : Button;
    private lateinit var progressBar : ProgressBar;
    private lateinit var tvResultado : TextView;
    private lateinit var recursoDAO: RecursoDAO;

    private val codigosMoedas = listOf("BRL", "USD", "EUR", "BTC", "ETH")
    private val nomesMoedas = listOf("Real (BRL)", "Dólar (USD)", "Euro (EUR)", "Bitcoin (BTC)", "Ethereum (ETH)")



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        enableEdgeToEdge()
        setContentView(R.layout.activity_converter)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        spOrigem = findViewById(R.id.spOrigem);
        spDestino = findViewById(R.id.spDestino);
        etValor = findViewById(R.id.etValor);
        btnConverter = findViewById(R.id.btnConverter);
        progressBar = findViewById(R.id.progressBar);
        tvResultado = findViewById(R.id.tvResultado);

        recursoDAO = RecursoDAO(this);

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nomesMoedas)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spOrigem.adapter = adapter
        spDestino.adapter = adapter
        spDestino.setSelection(1)

    }

    fun converter(view: View){

        val valor = etValor.text.toString().trim().replace(",", ".").toDoubleOrNull();

        if (valor == null || valor <= 0.00) {
            etValor.error = "Erro ao tentar converter, informe um valor válido!";
            return;
        }

        val codigoOrigem = codigosMoedas[spOrigem.selectedItemPosition];
        val codigoDestino = codigosMoedas[spDestino.selectedItemPosition];

        if (codigoOrigem == codigoDestino) {
            Toast.makeText(this, "Escolha moedas diferentes", Toast.LENGTH_SHORT).show();
            return;
        }

        val recursoOrigem = recursoDAO.getRecursoByMoeda(codigoOrigem);

        if (recursoOrigem == null || valor > recursoOrigem.valor) {
            etValor.error = "Saldo insuficiente!";
            Toast.makeText(this, "Saldo insuficiente em $codigoOrigem", Toast.LENGTH_SHORT).show()
            return;
        }

        mostrarCarregando()

        lifecycleScope.launch {
            try {
                val resposta = withContext(Dispatchers.IO) {
                    RetrofitClient.service.getCotacoes()
                }

                val cotacaoOrigem = cotacaoEmReal(codigoOrigem, resposta)
                val cotacaoDestino = cotacaoEmReal(codigoDestino, resposta)
                val valorConvertido = valor * cotacaoOrigem / cotacaoDestino


                val recursoDestino = recursoDAO.getRecursoByMoeda(codigoDestino)
                val novoSaldoOrigem = recursoOrigem.valor - valor
                val novoSaldoDestino = (recursoDestino?.valor ?: 0.0) + valorConvertido

                recursoDAO.updateValor(codigoOrigem, novoSaldoOrigem)
                recursoDAO.updateValor(codigoDestino, novoSaldoDestino)


                val resultadoFormatado = formatarValor(valorConvertido, codigoDestino)
                tvResultado.text = "Valor convertido: $resultadoFormatado $codigoDestino"
            } catch (e: Exception) {
                Toast.makeText(
                    this@ConverterActivity,
                    "Erro ao consultar cotações. Verifique sua internet.",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                esconderCarregando()
            }
        }


    }

    private fun mostrarCarregando(){
        progressBar.visibility = View.VISIBLE;
        btnConverter.isEnabled = false;
    }

    private fun esconderCarregando(){
        progressBar.visibility = View.GONE;
        btnConverter.isEnabled = true;
    }

    private fun cotacaoEmReal(codigo: String, resposta: CotacaoResponse): Double {
        return when (codigo) {
            "BRL" -> 1.0
            "USD" -> resposta.USDBRL.bid.toDouble()
            "EUR" -> resposta.EURBRL.bid.toDouble()
            "BTC" -> resposta.BTCBRL.bid.toDouble()
            "ETH" -> resposta.ETHBRL.bid.toDouble()
            else -> 1.0
        }
    }

    private fun formatarValor(valor: Double, codigo: String): String {
        return if (codigo == "BTC" || codigo == "ETH") {
            "%.8f".format(valor)
        } else {
            "%.2f".format(valor)
        }
    }







}