package ru.itis.dairy.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import ru.itis.dairy.domain.GetPlansByDateUseCase
import ru.itis.dairy.domain.model.Plan
import ru.itis.dairy.presentation.model.HourPlans
import java.time.LocalDate
import java.util.Calendar
import javax.inject.Inject

@HiltViewModel
class DayViewModel @Inject constructor(
    private val getPlansByDateUseCase: GetPlansByDateUseCase,
) : ViewModel() {

    private val _plansListStateFlow = MutableStateFlow<List<HourPlans>>(emptyList())
    val plansListStateFlow: StateFlow<List<HourPlans>> = _plansListStateFlow

    private val _calendarStateFlow = MutableStateFlow<Calendar>(Calendar.getInstance())
    val calendarStateFlow: StateFlow<Calendar> = _calendarStateFlow

    fun getPlansByDate(date: LocalDate) {
        viewModelScope.launch {
            _plansListStateFlow.value =
                groupPlansByHours(getPlansByDateUseCase.getPlansByDate(date))
        }
    }

    fun setCalendar(calendar: Calendar){
        viewModelScope.launch {
            _calendarStateFlow.value = calendar
        }
    }

    init {
        getPlansByDate(LocalDate.now())
    }
}

fun groupPlansByHours(plans: List<Plan>): List<HourPlans> {
    val hourMap = mutableMapOf<Int, MutableList<Plan>>()

    (0..23).forEach { hour ->
        hourMap[hour] = mutableListOf()
    }

    plans.forEach { plan ->
        val startHour = plan.dateStart.hour
        val endHour = plan.dateFinish.hour

        for (hour in startHour..endHour) {
            hourMap[hour]?.add(plan)
        }
    }

    return hourMap.map { (hour, plans) ->
        HourPlans(
            startHour = hour,
            endHour = if (hour == 23) 0 else hour + 1,
            plans = plans.distinct().sortedBy { it.dateStart }
        )
    }
        .sortedBy { it.startHour }
        .filter { it.plans.isNotEmpty() }
}