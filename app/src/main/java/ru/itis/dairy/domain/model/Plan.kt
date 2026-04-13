package ru.itis.dairy.domain.model

import java.time.LocalDateTime

data class Plan (
    val id: Long = 0L,
    val dateStart: LocalDateTime,
    val dateFinish: LocalDateTime,
    val name: String,
    val description: String,
)