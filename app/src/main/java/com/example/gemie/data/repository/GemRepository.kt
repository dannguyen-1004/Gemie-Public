package com.example.gemie.data.repository

import com.example.gemie.data.model.Gem
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class GemRepository(
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val gemsCollection = db.collection("gems")

    suspend fun addGem(gem: Gem): Result<Unit> {
        return try {
            val doc = gemsCollection.document()
            val gemWithId = gem.copy(id = doc.id)

            doc.set(gemWithId).await()

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getGems(): Result<List<Gem>> {
        return try {
            val snapshot = gemsCollection.get().await()

            val gems = snapshot.documents.mapNotNull { document ->
                document.toObject(Gem::class.java)
            }

            Result.success(gems)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getGemById(gemId: String): Result<Gem?> {
        return try {
            val snapshot = gemsCollection.document(gemId).get().await()
            val gem = snapshot.toObject(Gem::class.java)

            Result.success(gem)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}