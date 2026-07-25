package com.moviles.eventify.network

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreSettings
import com.moviles.eventify.model.Conference
import com.moviles.eventify.model.Speaker

const val SPEAKERS_COLLECTION_NAME = "speakers"
const val CONFERENCES_COLLECTION_NAME = "conferences"

class FirestoreService {
    private val firebaseFirestore = FirebaseFirestore.getInstance()
    private val settings = FirebaseFirestoreSettings.Builder().setPersistenceEnabled(true).build()

    init {
        firebaseFirestore.firestoreSettings = settings
    }

    fun getSpeakers(callback: Callback<List<Speaker>>) {
        firebaseFirestore.collection(SPEAKERS_COLLECTION_NAME)
            .orderBy("category")
            .get()
            .addOnSuccessListener { result ->
                val list = result.toObjects(Speaker::class.java)
                Log.d("FirestoreService", "Speakers loaded: ${list.size}")
                callback.onSuccess(list)
            }
            .addOnFailureListener { exception ->
                Log.e("FirestoreService", "Error loading speakers", exception)
                callback.onFailed(exception)
            }
    }

    fun getSchedule(callback: Callback<List<Conference>>) {
        firebaseFirestore.collection(CONFERENCES_COLLECTION_NAME)
            .orderBy("datetime") // Ordenamos por fecha/hora que sí existe
            .get()
            .addOnSuccessListener { result ->
                val list = result.toObjects(Conference::class.java)
                Log.d("FirestoreService", "Conferences loaded: ${list.size}")
                callback.onSuccess(list)
            }
            .addOnFailureListener { exception ->
                Log.e("FirestoreService", "Error loading conferences", exception)
                callback.onFailed(exception)
            }
    }
}
