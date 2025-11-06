package com.example.taxi.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class DriverProfile(
    val name: String = "Mohamed",
    val surname: String = "Alami",
    val age: Int = 35,
    val licenseType: String = "Permis B",
    val licenseNumber: String = "TXB123456",
    val vehicleNumber: String = "12345-ب-16",
    val phoneNumber: String = "+212 6 12 34 56 78",
    val experience: String = "10 ans"
) : Parcelable {
    fun toQRString(): String {
        return """
            Chauffeur: $name $surname
            Âge: $age ans
            Permis: $licenseType
            N° Permis: $licenseNumber
            Véhicule: $vehicleNumber
            Téléphone: $phoneNumber
            Expérience: $experience
        """.trimIndent()
    }
}