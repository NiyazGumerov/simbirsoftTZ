package ru.itis.dairy.domain

import ru.itis.dairy.domain.model.Plan
import ru.itis.dairy.domain.repository.PlanRepository
import java.time.LocalDate
import java.time.ZoneId
import javax.inject.Inject

class GetPlansByDateUseCaseImpl @Inject constructor(
    private val repository: PlanRepository
) : GetPlansByDateUseCase {

    override suspend fun getPlansByDate(date: LocalDate): List<Plan> {
        val timestamp = date.atStartOfDay(ZoneId.systemDefault()).toInstant().epochSecond
        return repository.getPlansByDate(timestamp)
    }
}

interface GetPlansByDateUseCase {
    suspend fun getPlansByDate(date: LocalDate): List<Plan>
}