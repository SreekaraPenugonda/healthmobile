package com.example.idp.symptominput

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.idp.database.SymptomDao
import com.example.idp.database.SymptomRecord
import com.example.idp.logic.ClarificationEngine
import com.example.idp.logic.LanguageProvider
import com.example.idp.logic.SymptomCategorizer
import com.example.idp.model.SafetyTier
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SymptomInputViewModel @Inject constructor(
    private val categorizer: SymptomCategorizer,
    private val clarificationEngine: ClarificationEngine,
    private val languageProvider: LanguageProvider,
    private val symptomDao: SymptomDao
) : ViewModel() {

    private val _categorizationResult = MutableLiveData<List<SymptomCategorizer.CategorizationResult>>()
    val categorizationResult: LiveData<List<SymptomCategorizer.CategorizationResult>> = _categorizationResult

    private val _engineResult = MutableLiveData<ClarificationEngine.EngineResult>()
    val engineResult: LiveData<ClarificationEngine.EngineResult> = _engineResult

    private val _clarificationQuestion = MutableLiveData<String?>()
    val clarificationQuestion: LiveData<String?> = _clarificationQuestion

    fun processSymptoms(
        ageGroup: String,
        symptoms: String,
        severity: String,
        duration: String,
        notes: String,
        disease: String,
        preExistingConditions: String
    ) {
        val firstSymptom = symptoms.split(",")[0].trim()
        val result = clarificationEngine.getClarification(firstSymptom, severity, ageGroup, duration, preExistingConditions)
        _engineResult.postValue(result)

        if (result.safetyTier == SafetyTier.MILD && result.followupQuestion == null) {
            val categorization = categorizer.categorize(symptoms)
            viewModelScope.launch {
                val record = SymptomRecord(
                    ageGroup = ageGroup,
                    symptoms = symptoms,
                    categories = categorization.joinToString { "${it.category} (${it.confidence})" },
                    severity = severity,
                    duration = duration,
                    notes = notes,
                    disease = disease
                )
                symptomDao.insert(record)
                _categorizationResult.postValue(categorization)
            }
        }
    }
}