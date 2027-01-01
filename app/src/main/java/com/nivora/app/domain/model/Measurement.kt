package com.nivora.app.domain.model

data class Measurement(
    val id: String,
    val userId: String,
    val weightKg: Double,
    val waistCm: Double?,
    val hipCm: Double?,
    val measuredAtEpochMs: Long,
    val notes: String?
)
