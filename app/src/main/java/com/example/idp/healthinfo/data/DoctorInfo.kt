package com.example.idp.healthinfo.data

data class DoctorCategory(
    val name: String,
)

data class Doctor(
    val name: String,
    val description: String,
    val categories: List<DoctorCategory>
)
