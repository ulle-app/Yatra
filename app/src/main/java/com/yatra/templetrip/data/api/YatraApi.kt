package com.yatra.templetrip.data.api

import com.yatra.templetrip.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface YatraApi {
    
    // ==================== AUTH ====================
    
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>
    
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>
    
    @GET("auth/me")
    suspend fun getCurrentUser(@Header("Authorization") token: String): Response<UserResponse>
    
    // ==================== TEMPLES ====================
    
    @GET("temples")
    suspend fun getTemples(): Response<List<Temple>>
    
    @GET("temples/{id}")
    suspend fun getTempleDetails(@Path("id") id: String): Response<TempleDetail>
    
    @GET("temples/{id}/forecast")
    suspend fun getCrowdForecast(@Path("id") id: String): Response<ForecastResponse>
    
    @GET("temples/calendar")
    suspend fun getCalendar(
        @Query("templeIds") templeIds: String,
        @Query("startDate") startDate: String,
        @Query("endDate") endDate: String
    ): Response<CalendarResponse>
    
    // ==================== PLANS ====================
    
    @GET("plans")
    suspend fun getPlans(@Header("Authorization") token: String): Response<List<Plan>>
    
    @POST("plans")
    suspend fun savePlan(
        @Header("Authorization") token: String,
        @Body request: SavePlanRequest
    ): Response<Plan>
    
    @DELETE("plans/{id}")
    suspend fun deletePlan(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): Response<Unit>
    
    // ==================== FAVORITES ====================
    
    @GET("favorites")
    suspend fun getFavorites(@Header("Authorization") token: String): Response<List<Temple>>
    
    @POST("favorites/{templeId}")
    suspend fun addFavorite(
        @Header("Authorization") token: String,
        @Path("templeId") id: String
    ): Response<Unit>
    
    @DELETE("favorites/{templeId}")
    suspend fun removeFavorite(
        @Header("Authorization") token: String,
        @Path("templeId") id: String
    ): Response<Unit>
    
    // ==================== VISITS ====================
    
    @GET("visits")
    suspend fun getVisits(@Header("Authorization") token: String): Response<List<Visit>>
    
    @POST("visits")
    suspend fun createVisit(
        @Header("Authorization") token: String,
        @Body request: CreateVisitRequest
    ): Response<VisitResponse>
    
    @PUT("visits/{id}")
    suspend fun updateVisit(
        @Header("Authorization") token: String,
        @Path("id") id: String,
        @Body request: UpdateVisitRequest
    ): Response<VisitResponse>
    
    @DELETE("visits/{id}")
    suspend fun deleteVisit(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): Response<Unit>
    
    // ==================== FESTIVALS ====================
    
    @GET("festivals")
    suspend fun getFestivals(): Response<List<Festival>>
    
    // ==================== RECOMMENDATIONS ====================
    
    @GET("recommendations")
    suspend fun getRecommendations(): Response<List<Temple>>
    
    // ==================== NOTIFICATIONS ====================
    
    @GET("notifications")
    suspend fun getNotifications(@Header("Authorization") token: String): Response<List<Notification>>
    
    @PUT("notifications/{id}/read")
    suspend fun markAsRead(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): Response<Unit>
    
    @PUT("notifications/read-all")
    suspend fun markAllAsRead(@Header("Authorization") token: String): Response<Unit>
    
    @DELETE("notifications/{id}")
    suspend fun deleteNotification(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): Response<Unit>
    
    // ==================== AI CHAT ====================
    
    @POST("chat")
    suspend fun chat(
        @Header("Authorization") token: String?,
        @Body request: ChatRequest
    ): Response<ChatResponse>
}

data class ChatRequest(
    val message: String,
    val history: List<ChatMessage>
)

data class ChatResponse(
    val response: String
)

data class ChatMessage(
    val role: String,
    val content: String
)
