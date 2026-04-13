package ru.itis.dairy.data.mapper

import ru.itis.dairy.data.database.entities.PlanEntity
import ru.itis.dairy.domain.model.Plan
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

fun PlanEntity.toPlan(): Plan {
    return Plan(
        id = id,
        dateStart = dateStart.toLocalDateTimeFromSeconds(),
        dateFinish = dateFinish.toLocalDateTimeFromSeconds(),
        name = name,
        description = description
    )
}

fun Long.toLocalDateTimeFromSeconds(zoneId: ZoneId = ZoneId.systemDefault()): LocalDateTime {
    return Instant.ofEpochSecond(this)
        .atZone(zoneId)
        .toLocalDateTime()
}

fun Plan.toPlanEntity(): PlanEntity {
    return PlanEntity(
        id = id,
        dateStart = dateStart.atZone(ZoneId.systemDefault()).toInstant().epochSecond,
        dateFinish = dateFinish.atZone(ZoneId.systemDefault()).toInstant().epochSecond,
        name = name,
        description = description
    )
}