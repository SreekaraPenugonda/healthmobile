package com.example.idp.history

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.idp.database.SymptomRecord
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HealthTimelineViewModel @Inject constructor(
    private val healthTimelineRepository: HealthTimelineRepository
) : ViewModel() {

    private val _similarSymptoms = MutableLiveData<List<SymptomRecord>>()
    val similarSymptoms: LiveData<List<SymptomRecord>> = _similarSymptoms

    fun checkForSimilarSymptoms(currentSymptoms: String) {
        viewModelScope.launch {
            val history = healthTimelineRepository.getSymptomHistory()
            val similar = healthTimelineRepository.findSimilarSymptoms(currentSymptoms, history)
            _similarSymptoms.postValue(similar)
        }
    }
}