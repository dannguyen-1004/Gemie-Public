package com.example.gemie.data

/**
 * One saved-review document — a user's review / verified visit for a gem.
 *
 * Like [SavedGem], every field has a default value because Firestore's
 * `toObject` requires a no-arg constructor (Java POJO convention) and falls
 * back to these defaults when a field is missing from the document.
 *
 *  - `id` is the Firestore document id, copied in after the snapshot read.
 *  - `gemId` links this review back to the gem it belongs to, so we can query
 *    all reviews for a single gem.
 *  - `addedAt` lets us order reviews by the time they were written.
 */
data class SavedReview(
    val id:              String = "",
    val gemId:           String = "",
    val destinationName: String = "",
    val reviewerName:    String = "",
    val description:     String = "",
    val pointCount:      Int    = 0,
    val addedAt:         Long   = System.currentTimeMillis()
)
