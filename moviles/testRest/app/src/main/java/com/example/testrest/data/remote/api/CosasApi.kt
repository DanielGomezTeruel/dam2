package com.example.testrest.data.remote.api

import com.example.testrest.domain.model.Cosa
import com.example.testrest.domain.model.Login
import retrofit2.Response
import okhttp3.ResponseBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST


interface CosasApi {

    @POST("api/auth/login")
    suspend fun login(
        @Body login: Login
    ): Response<ResponseBody>

    @GET("rest/cosas")
    suspend fun getAllCosas(): List<Cosa>


}