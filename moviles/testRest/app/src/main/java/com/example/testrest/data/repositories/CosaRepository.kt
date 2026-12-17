package com.example.testrest.data.repositories

import android.util.Log
import com.example.testrest.data.commons.DataConstantes
import com.example.testrest.data.commons.ErrorHandler
import com.example.testrest.data.commons.NetworkResult
import com.example.testrest.data.remote.api.CosasApi
import com.example.testrest.domain.model.Cosa
import retrofit2.HttpException
import javax.inject.Inject

class CosaRepository @Inject constructor(
    private val cosasApi: CosasApi
){
    suspend fun getAllCosas(): NetworkResult<List<Cosa>> {
        return try{
            val response = cosasApi.getAllCosas()
            NetworkResult.Success(response)
        }catch (e: HttpException){
            Log.d(DataConstantes.TAG_DEVILFRUIT_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        }catch (e: Exception){
            Log.d(DataConstantes.TAG_DEVILFRUIT_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }
}