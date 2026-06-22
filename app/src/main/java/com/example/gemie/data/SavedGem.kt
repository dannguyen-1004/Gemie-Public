package com.example.gemie.data
/**
 * One saved-gem document. The default values matter — Firestore's
 * `toObject` requires a no-arg constructor (Java POJO convention) and uses
 * the defaults when a field is missing from the document.
 *
 *  - `id` is the Firestore document id, copied in after the snapshot read.
 */
data class SavedGem(
    val id:                 String = "",
    val destinationName:    String = "",
    val reviews:            List<SavedReview> = listOf(),
    val pointCount:         Int = 0
)