package ru.itis.dairy.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import ru.itis.dairy.domain.SavePlanUseCase
import ru.itis.dairy.domain.model.Plan
import javax.inject.Inject

@HiltViewModel
class AddViewModel @Inject constructor(
    private val savePlanUseCase: SavePlanUseCase,
) : ViewModel() {

    fun savePlan(plan: Plan) {
        viewModelScope.launch {
            savePlanUseCase.savePlan(plan)
        }
    }
}