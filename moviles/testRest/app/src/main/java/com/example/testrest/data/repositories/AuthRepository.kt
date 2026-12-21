package com.example.testrest.data.repositories

import com.example.testrest.data.remote.api.CosasApi
import com.example.testrest.domain.model.Login
import okhttp3.ResponseBody

import retrofit2.Response
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val cosasApi: CosasApi
){
    suspend fun login(login: Login): Response<ResponseBody> = cosasApi.login(login)

}