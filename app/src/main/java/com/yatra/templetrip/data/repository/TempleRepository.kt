package com.yatra.templetrip.data.repository

import com.yatra.templetrip.data.api.YatraApi
import com.yatra.templetrip.data.model.Temple
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String, val code: Int? = null) : Result<Nothing>()
    object Loading : Result<Nothing>()
}

@Singleton
class TempleRepository @Inject constructor(
    private val api: YatraApi
) {
    fun getTemples(): Flow<Result<List<Temple>>> = flow {
        emit(Result.Loading)
        try {
            val response = api.getTemples()
            if (response.isSuccessful) {
                emit(Result.Success(response.body() ?: emptyList()))
            } else {
                emit(Result.Error("Failed to fetch temples", response.code()))
            }
        } catch (e: Exception) {
            emit(Result.Error(e.message ?: "Unknown error"))
        }
    }
    
    suspend fun getTempleDetails(id: String): Result<Temple> {
        return try {
            val response = api.getTempleDetails(id)
            if (response.isSuccessful && response.body() != null) {
                // Map TempleDetail to Temple for now
                val detail = response.body()!!
                Result.Success(Temple(
                    id = detail.id,
                    name = detail.name,
                    location = detail.location,
                    state = detail.state,
                    description = detail.description,
                    imageUrl = detail.imageUrl,
                    rating = detail.rating,
                    timings = detail.timings,
                    timingDetails = detail.timingDetails,
                    darshanTime = detail.darshanTime,
                    bestTimeToVisit = detail.bestTimeToVisit,
                    lat = detail.lat,
                    lng = detail.lng,
                    deity = detail.deity,
                    significance = detail.significance,
                    crowd = detail.crowd,
                    uniqueness = detail.uniqueness,
                    dos = detail.dos,
                    donts = detail.donts,
                    crowdPattern = detail.crowdPattern
                ))
            } else {
                Result.Error("Failed to fetch temple details", response.code())
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }
}
