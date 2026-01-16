package com.example.idp.healthinfo.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MedicinalGenre(
    val name: String,
    val medicines: List<Medicine>
) : Parcelable

@Parcelize
data class Medicine(
    val name: String,
    val description: String,
    val uses: String,
    val howToUse: String,
    val whenToUse: String
) : Parcelable
