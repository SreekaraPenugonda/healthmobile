package com.example.idp.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SymptomDao {

    @Insert
    suspend fun insert(symptomRecord: SymptomRecord)

    @Query("SELECT * FROM symptom_records ORDER BY timestamp DESC")
    fun getAllRecordsFlow(): Flow<List<SymptomRecord>>

    @Query("SELECT * FROM symptom_records ORDER BY timestamp DESC")
    suspend fun getAllRecords(): List<SymptomRecord>
}