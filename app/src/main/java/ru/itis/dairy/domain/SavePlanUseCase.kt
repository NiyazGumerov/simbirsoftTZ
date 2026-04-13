package ru.itis.dairy.domain

import ru.itis.dairy.domain.model.Plan
import ru.itis.dairy.domain.repository.PlanRepository
import javax.inject.Inject

class SavePlanUseCaseImpl @Inject constructor(
    private val repository: PlanRepository
) : SavePlanUseCase {

    override suspend fun savePlan(plan: Plan): Unit {
        return repository.savePlan(plan)
    }
}

interface SavePlanUseCase {
    suspend fun savePlan(plan: Plan): Unit
}