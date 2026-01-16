package com.yatra.templetrip.data.model

import com.google.gson.annotations.SerializedName

// ==================== AUTH MODELS ====================

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String
)

data class AuthResponse(
    val token: String,
    val user: User
)

data class UserResponse(
    val user: User
)

data class User(
    @SerializedName("_id") val id: String,
    val name: String,
    val email: String,
    val createdAt: String? = null
)

// ==================== TEMPLE MODELS ====================

// ==================== TEMPLE MODELS ====================

data class Temple(
    @SerializedName("_id") val id: String,
    val name: String,
    val location: String,
    val state: String,
    val description: String? = null,
    val imageUrl: String? = null,
    val rating: Double? = null,
    val timings: String? = null,
    val timingDetails: List<String>? = null,
    val darshanTime: String? = null,
    val bestTimeToVisit: String? = null,
    val lat: Double? = null,
    val lng: Double? = null,
    val deity: String? = null,
    val significance: String? = null,
    val crowd: CrowdInfo? = null,
    val uniqueness: Uniqueness? = null,
    val dos: List<String>? = null,
    val donts: List<String>? = null,
    val crowdPattern: CrowdPattern? = null
)

data class CrowdInfo(
    val crowdLevel: String,  // "low", "medium", "high"
    val crowdPercentage: Int,
    val waitTime: String? = null,
    val bestTimeToday: String? = null,
    val festival: String? = null
)

data class Uniqueness(
    val spiritual: String? = null,
    val scientific: String? = null,
    val history: String? = null
)

data class CrowdPattern(
    val type: String // "pilgrimage", "tourist", "high_traffic", "general"
)

data class TempleDetail(
    @SerializedName("_id") val id: String,
    val name: String,
    val location: String,
    val state: String,
    val description: String? = null,
    val imageUrl: String? = null,
    val rating: Double? = null,
    val timings: String? = null,
    val timingDetails: List<String>? = null,
    val darshanTime: String? = null,
    val bestTimeToVisit: String? = null,
    val lat: Double? = null,
    val lng: Double? = null,
    val deity: String? = null,
    val significance: String? = null,
    val crowd: CrowdInfo? = null,
    val hourlyForecast: List<HourlyForecast>? = null,
    val uniqueness: Uniqueness? = null,
    val dos: List<String>? = null,
    val donts: List<String>? = null,
    val crowdPattern: CrowdPattern? = null
)

data class HourlyForecast(
    val hour: Int,
    val crowdLevel: String,
    val crowdPercentage: Int
)

data class ForecastResponse(
    val templeId: String,
    val forecast: List<HourlyForecast>
)

// ==================== PLAN MODELS ====================

data class Plan(
    @SerializedName("_id") val id: String,
    val name: String,
    val date: String,
    val temples: List<Temple>? = null,
    val createdAt: String? = null
)

data class SavePlanRequest(
    val name: String,
    val date: String,
    val templeIds: List<String>
)

// ==================== VISIT MODELS ====================

data class Visit(
    @SerializedName("_id") val id: String,
    val temple: Temple? = null,
    val visitDate: String,
    val rating: Int? = null,
    val notes: String? = null,
    val crowdLevel: String? = null,
    val createdAt: String? = null
)

data class CreateVisitRequest(
    val templeId: String,
    val visitDate: String,
    val rating: Int? = null,
    val notes: String? = null,
    val crowdLevel: String? = null
)

data class UpdateVisitRequest(
    val rating: Int? = null,
    val notes: String? = null,
    val crowdLevel: String? = null
)

data class VisitResponse(
    val visit: Visit
)

// ==================== FESTIVAL MODELS ====================

data class Festival(
    @SerializedName("_id") val id: String,
    val name: String,
    val startDate: String,
    val crowdMultiplier: Double,
    val description: String? = null
)

// ==================== NOTIFICATION MODELS ====================

data class Notification(
    @SerializedName("_id") val id: String,
    val title: String,
    val message: String,
    val type: String,  // "alert", "info", "success", "warning"
    val read: Boolean,
    val createdAt: String
)

// ==================== CALENDAR MODELS ====================

data class CalendarResponse(
    val comparison: Map<String, DayCrowdInfo>
)

data class DayCrowdInfo(
    val temples: List<TempleDayCrowd>
)

data class TempleDayCrowd(
    val templeId: String,
    val templeName: String,
    val crowdLevel: String,
    val crowdPercentage: Int
)

// ==================== CHAT MODELS ====================

data class ChatRequest(
    val message: String,
    val history: List<ChatMessage>? = null
)

data class ChatMessage(
    val role: String,  // "user" or "assistant"
    val content: String
)

data class ChatResponse(
    val response: String
)
