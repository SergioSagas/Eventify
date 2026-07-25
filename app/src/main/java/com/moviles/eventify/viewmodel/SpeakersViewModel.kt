package com.moviles.eventify.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.moviles.eventify.model.Speaker
import com.moviles.eventify.network.FirestoreService
import com.moviles.eventify.network.Callback

class SpeakersViewModel: ViewModel() {
    val firestoreService = FirestoreService()
    var listSpeakers: MutableLiveData<List<Speaker>> = MutableLiveData()
    var isLoading = MutableLiveData<Boolean>()

    fun refresh(){
        isLoading.value = true
        getSpeakersFromFirebase()
    }

    fun getSpeakersFromFirebase(){
        firestoreService.getSpeakers(object: Callback<List<Speaker>>{
            override fun onSuccess(result : List<Speaker>?){
                listSpeakers.postValue(result ?:emptyList())
                processFinished()
            }
            override fun onFailed(exception: Exception){
                processFinished()
            }
        })
    }

    fun processFinished(){
        isLoading.value = false
    }
}
