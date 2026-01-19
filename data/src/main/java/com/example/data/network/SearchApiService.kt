package com.example.data.network

import com.example.data.dto.SearchResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface SearchApiService {

    @GET("uc")
    fun search(
        @Query("id") fieldId: String = "15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q",
        @Query("export") exportType: String = "download"
    ): Call<SearchResponse>
}