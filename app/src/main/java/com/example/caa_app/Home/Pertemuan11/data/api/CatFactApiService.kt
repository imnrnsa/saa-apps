package com.example.caa_app.Home.Pertemuan11.data.api

import com.example.caa_app.Home.Pertemuan11.data.model.CatFactModel
import retrofit2.http.GET

interface CatFactApiService {
    @GET("fact")
    suspend fun getCatFact(): CatFactModel
}