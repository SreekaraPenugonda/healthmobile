package com.example.idp.profile

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProfileRepository @Inject constructor(@ApplicationContext private val context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences("profile_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun saveProfile(profile: Profile) {
        val json = gson.toJson(profile)
        prefs.edit().putString("profile_data", json).apply()
    }

    fun getProfile(): Profile? {
        val json = prefs.getString("profile_data", null)
        return if (json != null) {
            gson.fromJson(json, Profile::class.java)
        } else {
            null
        }
    }
}