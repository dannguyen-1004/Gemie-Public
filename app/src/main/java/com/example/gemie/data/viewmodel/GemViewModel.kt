package com.example.gemie.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gemie.data.model.Gem
import com.example.gemie.data.repository.GemRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GemViewModel(
    private val gemRepository: GemRepository = GemRepository()
) : ViewModel() {

    private val _gems = MutableStateFlow<List<Gem>>(emptyList())
    val gems: StateFlow<List<Gem>> = _gems.asStateFlow()

    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message.asStateFlow()

<<<<<<< Updated upstream
    fun addGem(gem: Gem) {
        viewModelScope.launch {
=======
    fun addGem(
        title: String,
        description: String,
        locationName: String,
        promotion: String
    ) {
        viewModelScope.launch {
            val gem = Gem(
                title = title,
                description = description,
                locationName = locationName,
                promotion = promotion
            )

>>>>>>> Stashed changes
            val result = gemRepository.addGem(gem)

            result.fold(
                onSuccess = {
                    _message.value = "Gem saved!"
                    loadGems()
                },
                onFailure = { e ->
                    _message.value = e.message ?: "Failed to save gem"
                }
            )
        }
    }

    fun loadGems() {
        viewModelScope.launch {
            val result = gemRepository.getGems()

            result.fold(
                onSuccess = { loadedGems ->
                    _gems.value = loadedGems
                },
                onFailure = { e ->
                    _message.value = e.message ?: "Failed to load gems"
                }
            )
        }
    }
}