package com.example.taxi.model


data class DriverProfile(
    val name: String = "Ahmed",
    val surname: String = "Zagnouni",
    val age: Int = 35,
    val licenseType: String = "Professional B",
    val taxiNumber: String = "20638|A|20",
    val phoneNumber: String = "+212 6 12 34 56 78"
) {
    fun toQRString(): String {
        return """
            Taxi Driver Profile
            Name: $name $surname
            Age: $age
            License: $licenseType
            Taxi #: $taxiNumber
            Phone: $phoneNumber
        """.trimIndent()
    }
}