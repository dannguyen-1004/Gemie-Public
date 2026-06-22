package com.example.gemie.data

import com.google.firebase.Firebase
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

/**
 * Source of truth for gems.
 *
 * Unlike the lecture's SavedCitiesRepository (which scoped cities under a
 * single user), gems live in their own top-level `gems` collection: one
 * document per gem, shared across every user so the whole app can discover,
 * map, and review the same gems. The repository is therefore NOT scoped to a
 * uid — a single instance serves everyone.
 */
class SavedGemsRepository {
    // Structure: gems / {gemDocument}  (top-level, shared across all users)
    private val collection = Firebase.firestore.collection("gems")

    fun observeGems(): Flow<List<SavedGem>> = callbackFlow {
        // Same callbackFlow pattern as AuthRepository — register a listener,
        // trySend on each event, unregister it in awaitClose. addSnapshotListener
        // fires immediately with current data, then again on any matching change,
        // giving us real-time sync across devices for free.
        val registration = collection.orderBy("destinationName", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                val gems = snapshot?.documents?.mapNotNull { doc ->
                    // Reconstruct the data class, then patch in the document id so
                    // the UI can hand it back to remove().
                    doc.toObject(SavedGem::class.java)?.copy(id = doc.id)
                }.orEmpty()

                trySend(gems)
            }
        awaitClose { registration.remove() }
    }

    suspend fun add(gem: SavedGem) {
        collection.add(gem).await()
    }

    suspend fun remove(gemId: String) {
        collection.document(gemId).delete().await()
    }
}
