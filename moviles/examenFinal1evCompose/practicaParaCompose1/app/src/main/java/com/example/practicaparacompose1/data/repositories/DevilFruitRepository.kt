package com.example.practicaparacompose1.data.repositories

import android.util.Log
import com.example.practicaparacompose1.data.commons.ErrorHandler
import com.example.practicaparacompose1.data.commons.NetworkResult
import com.example.practicaparacompose1.data.remote.api.OnePieceApi
import com.example.practicaparacompose1.domain.model.onePieceModels.DevilFruit
import com.example.primeraapp.data.commons.DataConstantes
import retrofit2.HttpException
import javax.inject.Inject

class DevilFruitRepository @Inject constructor(
    private val onePieceApi: OnePieceApi
){
    suspend fun getAllDevilFruits(): NetworkResult<List<DevilFruit>> {
        return try{
            val response = onePieceApi.getAllDevilFruits()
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