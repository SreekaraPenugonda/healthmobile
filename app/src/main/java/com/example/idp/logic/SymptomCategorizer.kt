package com.example.idp.logic

import android.os.Build
import android.os.Parcelable
import com.example.idp.logic.nlp.SymptomNLP
import kotlinx.parcelize.Parcelize
import javax.inject.Inject

class SymptomCategorizer @Inject constructor(
    private val symptomNLP: SymptomNLP
) {

    @Parcelize
    data class CategorizationResult(val category: String, val confidence: Double) : Parcelable

    val allSymptoms: List<String>
        get() = symptomCategoryMap.keys.toList()

    private val symptomCategoryMap = mapOf(
        // Respiratory Conditions
        "runny nose" to "Respiratory",
        "sore throat" to "Respiratory",
        "cough" to "Respiratory",
        "congestion" to "Respiratory",
        "mucus" to "Respiratory",
        "shortness of breath" to "Respiratory",
        "wheezing" to "Respiratory",
        "chest pain" to "Respiratory",
        "pleurisy" to "Respiratory",
        "bronchitis" to "Respiratory",
        "pneumonia" to "Respiratory",
        "asthma" to "Respiratory",
        "flu" to "Respiratory",
        "common cold" to "Respiratory",

        // Cardiovascular Conditions
        "dizziness" to "Cardiovascular",
        "fainting" to "Cardiovascular",
        "fluttering in chest" to "Cardiovascular",
        "swollen legs" to "Cardiovascular",
        "high blood pressure" to "Cardiovascular",
        "low blood pressure" to "Cardiovascular",
        "palpitations" to "Cardiovascular",
        "coronary artery disease" to "Cardiovascular",
        "heart failure" to "Cardiovascular",

        // Neurological Conditions
        "migraine" to "Neurological",
        "severe headache" to "Neurological",
        "sensitivity to light" to "Neurological",
        "dull, aching head pain" to "Neurological",
        "spinning sensation" to "Neurological",
        "seizures" to "Neurological",
        "numbness" to "Neurological",
        "confusion" to "Neurological",
        "trouble speaking" to "Neurological",
        "vertigo" to "Neurological",
        "epilepsy" to "Neurological",
        "stroke" to "Neurological",
        "alzheimer's disease" to "Neurological",
        "parkinson's disease" to "Neurological",
        "multiple sclerosis" to "Neurological",

        // Digestive (Gastrointestinal) Conditions
        "heartburn" to "Digestive",
        "stomach ache" to "Digestive",
        "stomach cramps" to "Digestive",
        "bloating" to "Digestive",
        "difficulty passing stool" to "Digestive",
        "nausea" to "Digestive",
        "vomiting" to "Digestive",
        "diarrhea" to "Digestive",
        "acid reflux" to "Digestive",
        "gastritis" to "Digestive",
        "food poisoning" to "Digestive",
        "irritable bowel syndrome" to "Digestive",
        "constipation" to "Digestive",
        "gallstones" to "Digestive",
        "celiac disease" to "Digestive",
        "crohn's disease" to "Digestive",

        // Infectious Conditions
        "fever" to "Infectious",
        "body aches" to "Infectious",
        "chills" to "Infectious",
        "rash" to "Infectious",
        "sweats" to "Infectious",
        "loss of taste or smell" to "Infectious",
        "viral fever" to "Infectious",
        "bacterial infection" to "Infectious",
        "dengue fever" to "Infectious",
        "malaria" to "Infectious",
        "covid-19" to "Infectious",
        "tuberculosis" to "Infectious",
        "hiv/aids" to "Infectious",
        "chickenpox" to "Infectious",
        "measles" to "Infectious",

        // Musculoskeletal Conditions
        "joint pain" to "Musculoskeletal",
        "stiffness" to "Musculoskeletal",
        "back pain" to "Musculoskeletal",
        "neck pain" to "Musculoskeletal",
        "muscle pain" to "Musculoskeletal",
        "swelling" to "Musculoskeletal",
        "arthritis" to "Musculoskeletal",
        "muscle strain" to "Musculoskeletal",
        "osteoporosis" to "Musculoskeletal",
        "gout" to "Musculoskeletal",
        "fibromyalgia" to "Musculoskeletal",
        "carpal tunnel syndrome" to "Musculoskeletal",

        // Metabolic & Hormonal Conditions
        "frequent urination" to "Metabolic & Hormonal",
        "increased thirst" to "Metabolic & Hormonal",
        "unexplained weight loss" to "Metabolic & Hormonal",
        "weight gain" to "Metabolic & Hormonal",
        "cold intolerance" to "Metabolic & Hormonal",
        "rapid heartbeat" to "Metabolic & Hormonal",
        "diabetes mellitus" to "Metabolic & Hormonal",
        "hypothyroidism" to "Metabolic & Hormonal",
        "hyperthyroidism" to "Metabolic & Hormonal",
        "obesity" to "Metabolic & Hormonal",
        "polycystic ovary syndrome" to "Metabolic & Hormonal",
        "adrenal insufficiency" to "Metabolic & Hormonal",

        // Skin & Dermatological Conditions
        "acne" to "Skin & Dermatological",
        "eczema" to "Skin & Dermatological",
        "psoriasis" to "Skin & Dermatological",
        "fungal skin infection" to "Skin & Dermatological",
        "allergic rash" to "Skin & Dermatological",
        "hives" to "Skin & Dermatological",
        "rosacea" to "Skin & Dermatological",
        "shingles" to "Skin & Dermatological",

        // Eye, Ear, Nose & Throat (ENT) Conditions
        "sinusitis" to "ENT",
        "allergic rhinitis" to "ENT",
        "tonsillitis" to "ENT",
        "ear infection" to "ENT",
        "conjunctivitis" to "ENT",
        "tinnitus" to "ENT",
        "strep throat" to "ENT",
        "laryngitis" to "ENT",

        // Blood & Immune Conditions
        "iron deficiency anemia" to "Blood & Immune",
        "vitamin b12 deficiency" to "Blood & Immune",
        "autoimmune disorders" to "Blood & Immune",
        "seasonal allergies" to "Blood & Immune",
        "weak immune response" to "Blood & Immune",
        "lupus" to "Blood & Immune",
        "leukemia" to "Blood & Immune",
        "lymphoma" to "Blood & Immune",

        // Mental & Cognitive Health (Awareness Only)
        "stress" to "Mental & Cognitive Health",
        "anxiety" to "Mental & Cognitive Health",
        "depression" to "Mental & Cognitive Health",
        "insomnia" to "Mental & Cognitive Health",
        "burnout" to "Mental & Cognitive Health",
        "panic attacks" to "Mental & Cognitive Health",
        "ptsd" to "Mental & Cognitive Health",
        "ocd" to "Mental & Cognitive Health",

        // General & Systemic Conditions
        "chronic fatigue syndrome" to "General & Systemic",
        "dehydration" to "General & Systemic",
        "heat exhaustion" to "General & Systemic",
        "heat stroke" to "General & Systemic",
        "general weakness" to "General & Systemic",
        "unexplained fever" to "General & Systemic",
        "loss of appetite" to "General & Systemic",

        // Child-Specific & Developmental Conditions
        "childhood fever" to "Child-Specific & Developmental",
        "growth delay" to "Child-Specific & Developmental",
        "nutritional deficiency in children" to "Child-Specific & Developmental",
        "childhood asthma" to "Child-Specific & Developmental",
        "frequent infections in children" to "Child-Specific & Developmental",
        "colic" to "Child-Specific & Developmental",
        "teething pain" to "Child-Specific & Developmental",
        "developmental delays" to "Child-Specific & Developmental"
    )

    fun categorize(symptoms: String): List<CategorizationResult> {
        val categoryScores = mutableMapOf<String, Int>()
        val normalizedSymptoms = symptomNLP.normalizeSymptom(symptoms)
        val symptomList = normalizedSymptoms.split(",").map { it.trim().lowercase() }

        for (symptom in symptomList) {
            for ((keyword, category) in symptomCategoryMap) {
                if (symptom.contains(keyword)) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                        categoryScores[category] = categoryScores.getOrDefault(category, 0) + 1
                    }
                }
            }
        }

        if (categoryScores.isEmpty()) {
            return listOf(CategorizationResult("Other", 0.5))
        }

        val totalMatches = categoryScores.values.sum()
        return categoryScores.map { (category, score) ->
            CategorizationResult(category, score.toDouble() / totalMatches)
        }
    }
}