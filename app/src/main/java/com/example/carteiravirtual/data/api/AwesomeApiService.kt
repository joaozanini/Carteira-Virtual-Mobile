package com.example.carteiravirtual.data.api

import retrofit2.http.GET

interface AwesomeApiService {
    @GET("json/last/USD-BRL,EUR-BRL,BTC-BRL,ETH-BRL")
    suspend fun getCotacoes(): CotacaoResponse
}