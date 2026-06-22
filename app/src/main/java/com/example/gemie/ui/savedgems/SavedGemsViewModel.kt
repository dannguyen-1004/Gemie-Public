package com.example.gemie.ui.savedgems

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gemie.auth.AuthRepository
import com.example.gemie.auth.FirebaseAuthRepository
import com.example.gemie.data.SavedGem
import com.example.gemie.data.SavedGemsRepository
import com.example.gemie.data.SavedReview
import com.example.gemie.data.SavedReviewsRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 *  who: gem-related ui screens (Map, Gem Details)
 *  what: exposes the shared gems list and lets users create gems and add / remove reviews
 *  when: any screen that reads or mutates gems
 */
class SavedGemsViewModel(
    private val auth: AuthRepository = FirebaseAuthRepository(),
    private val gemsRepo: SavedGemsRepository = SavedGemsRepository()
) : ViewModel() {

    private val _gems = MutableStateFlow<List<SavedGem>>(emptyList())
    val gems: StateFlow<List<SavedGem>> = _gems.asStateFlow()

    private var observeJob: Job? = null

    init {
        // Gems live in a shared, top-level collection (not scoped per user), so
        // unlike the lecture's SavedCitiesViewModel we don't rebuild the repo on
        // auth changes — we just observe the one shared list.
        observeJob = viewModelScope.launch {
            gemsRepo.observeGems().collect { _gems.value = it }
        }
    }

    // who: user
    // what: creates a brand-new gem in the shared collection
    // when: the add-gem (FAB) action on the Map screen
    fun createGem(destinationName: String) {
        if (destinationName.isBlank()) return
        viewModelScope.launch {
            gemsRepo.add(SavedGem(destinationName = destinationName.trim()))
        }
    }

    // who: user
    // what: adds a review to a gem's reviews subcollection
    // when: the user reviews / verifies a visit on the Gem Details screen
    fun addReview(gemId: String, description: String, pointCount: Int = 1) {
        if (gemId.isBlank() || description.isBlank()) return
        viewModelScope.launch {
            // Attribute the review to the signed-in user, and denormalize the gem
            // name so a review is readable without re-fetching its gem.
            val reviewerName = auth.getCurrentUser()?.email ?: "Anonymous"
            val gemName = _gems.value.firstOrNull { it.id == gemId }?.destinationName ?: ""
            val review = SavedReview(
                gemId = gemId,
                destinationName = gemName,
                reviewerName = reviewerName,
                description = description.trim(),
                pointCount = pointCount
            )
            SavedReviewsRepository(gemId).add(review)
        }
    }

    // who: user
    // what: removes a review from a gem's reviews subcollection
    // when: the user deletes their review on the Gem Details screen
    fun removeReview(gemId: String, reviewId: String) {
        if (gemId.isBlank() || reviewId.isBlank()) return
        viewModelScope.launch {
            SavedReviewsRepository(gemId).remove(reviewId)
        }
    }
}
