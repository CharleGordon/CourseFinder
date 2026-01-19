package com.example.data.network

import android.content.Context
import com.example.data.dto.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RetrofitClient(context: Context) : NetworkClient {

    private val retrofit = Retrofit.Builder()
        .baseUrl(COURSES_BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val searchApiService = retrofit.create(SearchApiService::class.java)

    override fun doRequest(): Response {

        val response = searchApiService.search().execute()
        val body = response.body()

        return body?.apply { isSuccessful = response.isSuccessful } ?: Response().apply { isSuccessful = false }
    }

    companion object {
        private const val COURSES_BASE_URL = "https://drive.usercontent.google.com/u/0/"
    }
}