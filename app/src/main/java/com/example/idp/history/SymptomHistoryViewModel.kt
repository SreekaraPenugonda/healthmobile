package com.example.idp.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.example.idp.database.SymptomDao
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SymptomHistoryViewModel @Inject constructor(
    symptomDao: SymptomDao
) : ViewModel() {

    val allRecords = symptomDao.getAllRecordsFlow().asLiveData()

}