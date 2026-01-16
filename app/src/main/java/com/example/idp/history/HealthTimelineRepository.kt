package com.example.idp.history

import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.example.idp.database.SymptomDao
import com.example.idp.database.SymptomRecord
import com.example.idp.utils.OfflineCache
import javax.inject.Inject

class HealthTimelineRepository @Inject constructor(
    private val symptomDao: SymptomDao,
    private val offlineCache: OfflineCache,
    private val connectivityManager: ConnectivityManager
) {

    suspend fun getSymptomHistory(): List<SymptomRecord> {
        return if (isOnline()) {
            val history = symptomDao.getAllRecords()
            offlineCache.saveSymptomHistory(history)
            history
        } else {
            offlineCache.loadSymptomHistory()
        }
    }

    fun findSimilarSymptoms(currentSymptoms: String, history: List<SymptomRecord>): List<SymptomRecord> {
        val currentSymptomSet = currentSymptoms.split(",").map { it.trim().lowercase() }.toSet()
        return history.filter {
            val historicalSymptomSet = it.symptoms.split(",").map { s -> s.trim().lowercase() }.toSet()
            currentSymptomSet.any { current -> historicalSymptomSet.contains(current) }
        }
    }

    private fun isOnline(): Boolean {
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}