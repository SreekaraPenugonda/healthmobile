package com.example.idp.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "symptom_records")
data class SymptomRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val ageGroup: String,
    val symptoms: String,
    val categories: String,
    val severity: String,
    val duration: String,
    val notes: String, 
    val disease: String,
    val timestamp: Long = System.currentTimeMillis()
)