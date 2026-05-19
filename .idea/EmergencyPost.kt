package com.example.sahanasub.model

data class EmergencyPost(
    val id: String,
    val bloodGroupNeeded: String,
    val hospitalName: String,
    val location: String,
    var isAcknowledged: Boolean = false
)
