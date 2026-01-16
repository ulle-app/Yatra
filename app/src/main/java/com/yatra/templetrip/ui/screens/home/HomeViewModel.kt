package com.yatra.templetrip.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yatra.templetrip.data.model.Temple
import com.yatra.templetrip.data.repository.Result
import com.yatra.templetrip.data.repository.TempleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val temples: List<Temple> = emptyList(),
    val filteredTemples: List<Temple> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val crowdFilter: String = "all"
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val templeRepository: TempleRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    
    init {
        fetchTemples()
    }
    
    fun fetchTemples() {
        viewModelScope.launch {
            templeRepository.getTemples().collect { result ->
                when (result) {
                    is Result.Loading -> {
                        _uiState.update { it.copy(isLoading = true, error = null) }
                    }
                    is Result.Success -> {
                        _uiState.update { 
                            it.copy(
                                temples = result.data,
                                filteredTemples = result.data,
                                isLoading = false,
                                error = null
                            )
                        }
                        applyFilters()
                    }
                    is Result.Error -> {
                        _uiState.update { 
                            it.copy(
                                isLoading = false,
                                error = result.message
                            )
                        }
                    }
                }
            }
        }
    }
    
    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        applyFilters()
    }
    
    fun setCrowdFilter(filter: String) {
        _uiState.update { it.copy(crowdFilter = filter) }
        applyFilters()
    }
    
    private fun applyFilters() {
        val state = _uiState.value
        var filtered = state.temples
        
        if (state.searchQuery.isNotBlank()) {
            val query = state.searchQuery.lowercase()
            filtered = filtered.filter { temple ->
                temple.name.lowercase().contains(query) ||
                temple.location.lowercase().contains(query) ||
                temple.state.lowercase().contains(query)
            }
        }
        
        if (state.crowdFilter != "all") {
            filtered = filtered.filter { temple ->
                temple.crowd?.crowdLevel == state.crowdFilter
            }
        }
        
        _uiState.update { it.copy(filteredTemples = filtered) }
    }
    
    fun refresh() {
        fetchTemples()
    }
}
