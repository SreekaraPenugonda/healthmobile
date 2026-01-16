package com.example.idp.utils

import android.content.Context
import com.example.idp.database.SymptomRecord
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OfflineCache @Inject constructor(@ApplicationContext private val context: Context) {

    private val cacheFile = File(context.cacheDir, "symptom_history_cache.json")
    private val gson = Gson()

    fun saveSymptomHistory(history: List<SymptomRecord>) {
        val json = gson.toJson(history)
        cacheFile.writeText(json)
    }

    fun loadSymptomHistory(): List<SymptomRecord> {
        if (!cacheFile.exists()) {
            return emptyList()
        }
        val json = cacheFile.readText()
        val type = object : TypeToken<List<SymptomRecord>>() {}.type
        return gson.fromJson(json, type)
    }
}