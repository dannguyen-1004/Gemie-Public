package com.example.gemie.data

import com.google.firebase.Firebase
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

/**
 * Source of truth for the reviews belonging to a single gem.
 *
 * Reviews live as a subcollection of their gem in the top-level `gems`
 * collection, so every user sees the same reviews for a gem. The repository is
 * therefore scoped to one [gemId] — build a fresh instance per gem (e.g. when
 * the Gem Details screen opens).
 */
class SavedReviewsRepository(private val gemId: String) {
    private val collection = Firebase.firestore.collection("gems")
        .document(gemId).collection("reviews")

    fun observeReviews(): Flow<List<SavedReview>> = callbackFlow {
        // Same callbackFlow pattern as AuthRepository — register a listener,
        // trySend on each event, unregister it in awaitClose.
        val registration = collection.orderBy("addedAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                val reviews = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(SavedReview::class.java)?.copy(id = doc.id)
                }.orEmpty()

                trySend(reviews)
            }
        awaitClose { registration.remove() }
    }

    suspend fun add(review: SavedReview) {
        collection.add(review).await()
    }

    suspend fun remove(reviewId: String) {
        collection.document(reviewId).delete().await()
    }
}
