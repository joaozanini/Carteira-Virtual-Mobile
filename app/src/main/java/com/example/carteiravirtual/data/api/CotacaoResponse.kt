package com.example.carteiravirtual.data.api

data class Cotacao(
    val bid: String
)

data class CotacaoResponse(
    val USDBRL: Cotacao,
    val EURBRL: Cotacao,
    val BTCBRL: Cotacao,
    val ETHBRL: Cotacao
)