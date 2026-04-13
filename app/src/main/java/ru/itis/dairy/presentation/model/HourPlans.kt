package ru.itis.dairy.presentation.model

import ru.itis.dairy.domain.model.Plan

data class HourPlans (
    val plans: List<Plan>,
    val startHour: Int,
    val endHour: Int
)