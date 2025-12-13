package com.burhanudinal.apipmob7.network

import com.burhanudinal.apipmob7.model.Book
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface PotterApiService {
    @GET("en/books")
    suspend fun getBooks(): List<Book>

    companion object {
        fun create(): PotterApiService {
            return Retrofit.Builder()
                .baseUrl("https://potterapi-fedeperin.vercel.app/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(PotterApiService::class.java)
        }
    }
}