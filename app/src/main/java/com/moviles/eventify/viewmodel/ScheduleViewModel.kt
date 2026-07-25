package com.moviles.eventify.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.moviles.eventify.model.Conference
import com.moviles.eventify.network.FirestoreService
import com.moviles.eventify.network.Callback

class ScheduleViewModel: ViewModel() {
    val firestoreService = FirestoreService()
    var listSchedule: MutableLiveData<List<Conference>> = MutableLiveData()
    var isLoading = MutableLiveData<Boolean>()

    fun refresh(){
        isLoading.value = true
        getScheduleFromFirebase()
    }

    fun getScheduleFromFirebase(){
        firestoreService.getSchedule(object: Callback<List<Conference>>{
            override fun onSuccess(result : List<Conference>?){
                listSchedule.postValue(result ?:emptyList())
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