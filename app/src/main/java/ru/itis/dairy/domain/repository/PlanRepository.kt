package ru.itis.dairy.domain.repository

import ru.itis.dairy.domain.model.Plan

interface PlanRepository {
    suspend fun getPlansByDate(timestamp: Long): List<Plan>
    suspend fun savePlan(plan: Plan): Unit
    suspend fun getPlanById(id: Long): Plan
}