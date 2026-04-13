package ru.itis.dairy.data.repository

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import ru.itis.dairy.data.database.dao.PlanDAO
import ru.itis.dairy.data.mapper.toPlan
import ru.itis.dairy.data.mapper.toPlanEntity
import ru.itis.dairy.data.repository.di.IoDispatcher
import ru.itis.dairy.domain.model.Plan
import ru.itis.dairy.domain.repository.PlanRepository
import javax.inject.Inject

class PlanRepositoryImpl @Inject constructor(
    private val planDAO: PlanDAO,
    @IoDispatcher val ioDispatcher: CoroutineDispatcher

) : PlanRepository {
    override suspend fun getPlansByDate(timestamp: Long): List<Plan> {
        return withContext(ioDispatcher){
            planDAO.getPlansByDate(timestamp)?.map {
                it.toPlan()
            }?: emptyList()
        }
    }

    override suspend fun savePlan(plan: Plan) {
        planDAO.savePlan(plan.toPlanEntity())
    }

    override suspend fun getPlanById(id: Long): Plan {
        return planDAO.getPlanById(id)!!.toPlan()
    }
}