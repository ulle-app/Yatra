package com.yatra.templetrip.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yatra.templetrip.data.local.AuthPreferences
import com.yatra.templetrip.data.model.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * UI state for the Profile screen
 */
data class ProfileUiState(
    val user: User? = null,
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val savedPlansCount: Int = 0,
    val visitsCount: Int = 0,
    val favoritesCount: Int = 0
)

/**
 * ViewModel for Profile screen
 */
@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authPreferences: AuthPreferences
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        checkLoginStatus()
    }

    /**
     * Check if user is logged in
     */
    private fun checkLoginStatus() {
        viewModelScope.launch {
            authPreferences.token.collect { token ->
                val isLoggedIn = !token.isNullOrEmpty()
                _uiState.value = _uiState.value.copy(
                    isLoggedIn = isLoggedIn,
                    // Mock data for now - would come from repository
                    savedPlansCount = if (isLoggedIn) 3 else 0,
                    visitsCount = if (isLoggedIn) 12 else 0,
                    favoritesCount = if (isLoggedIn) 8 else 0
                )
            }
        }
    }

    /**
     * Load user profile data
     */
    fun loadProfile() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            // TODO: Fetch user profile from API
            _uiState.value = _uiState.value.copy(isLoading = false)
        }
    }

    /**
     * Log out the user
     */
    fun logout() {
        viewModelScope.launch {
            authPreferences.clearAuthData()
            _uiState.value = ProfileUiState(isLoggedIn = false)
        }
    }
}
