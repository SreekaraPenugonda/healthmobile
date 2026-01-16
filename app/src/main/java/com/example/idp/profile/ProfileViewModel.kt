package com.example.idp.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(private val profileRepository: ProfileRepository) : ViewModel() {

    private val _profile = MutableLiveData<Profile?>()
    val profile: LiveData<Profile?> = _profile

    init {
        loadProfile()
    }

    fun loadProfile() {
        viewModelScope.launch {
            _profile.postValue(profileRepository.getProfile())
        }
    }

    fun saveProfile(name: String, age: Int, gender: String, conditions: String) {
        val profile = Profile(name, age, gender, conditions)
        profileRepository.saveProfile(profile)
        _profile.postValue(profile)
    }
}