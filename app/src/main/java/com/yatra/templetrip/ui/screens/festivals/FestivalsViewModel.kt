package com.yatra.templetrip.ui.screens.festivals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yatra.templetrip.data.api.YatraApi
import com.yatra.templetrip.data.model.Festival
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FestivalsUiState(
    val festivals: List<Festival> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class FestivalsViewModel @Inject constructor(
    private val api: YatraApi
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(FestivalsUiState())
    val uiState: StateFlow<FestivalsUiState> = _uiState.asStateFlow()
    
    init {
        fetchFestivals()
    }
    
    private fun fetchFestivals() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                val response = api.getFestivals()
                if (response.isSuccessful) {
                    _uiState.update { 
                        it.copy(
                            festivals = response.body() ?: emptyList(),
                            isLoading = false
                        )
                    }
                } else {
                    _uiState.update { 
                        it.copy(
                            isLoading = false,
                            error = "Failed to load festivals"
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Unknown error"
                    )
                }
            }
        }
    }
    
    fun refresh() {
        fetchFestivals()
    }
}
