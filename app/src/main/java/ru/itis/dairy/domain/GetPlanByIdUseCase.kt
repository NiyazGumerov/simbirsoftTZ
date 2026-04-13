package ru.itis.dairy.domain

import ru.itis.dairy.domain.model.Plan
import ru.itis.dairy.domain.repository.PlanRepository
import javax.inject.Inject

class GetPlanByIdUseCaseImpl @Inject constructor(
    private val repository: PlanRepository
) : GetPlanByIdUseCase {

    override suspend fun getPlanById(id: Long): Plan {
        return repository.getPlanById(id)
    }
}

interface GetPlanByIdUseCase {
    suspend fun getPlanById(id: Long): Plan
}