package com.example.idp.logic

import com.example.idp.model.SafetyTier
import javax.inject.Inject

class LanguageProvider @Inject constructor() {

    fun getTitleFor(tier: SafetyTier): String {
        return when (tier) {
            SafetyTier.MILD -> "Results"
            SafetyTier.WARNING -> "Professional Advice Recommended"
            SafetyTier.CRITICAL -> "Immediate Medical Attention Recommended"
        }
    }

    fun getMessageFor(tier: SafetyTier): String {
        return when (tier) {
            SafetyTier.MILD -> "Here are your symptom categories:"
            SafetyTier.WARNING -> "Based on your inputs, we recommend consulting with a healthcare professional for further guidance. This application is not a substitute for professional medical advice."
            SafetyTier.CRITICAL -> "Your inputs suggest you may benefit from immediate professional care. Please contact your local emergency services or a healthcare provider without delay."
        }
    }
}