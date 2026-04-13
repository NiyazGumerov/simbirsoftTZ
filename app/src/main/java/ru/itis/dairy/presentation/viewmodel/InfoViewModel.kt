package ru.itis.dairy.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import ru.itis.dairy.domain.GetPlanByIdUseCase
import ru.itis.dairy.domain.model.Plan
import javax.inject.Inject

@HiltViewModel
class InfoViewModel @Inject constructor(
    private val getPlanByIdUseCase: GetPlanByIdUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _planStateFlow = MutableStateFlow<Plan?>(null)
    val planStateFlow: StateFlow<Plan?> = _planStateFlow

    private val id = savedStateHandle.get<Long>("planId")?: 0L

    init {
        getPlanById(id = id)
    }

    fun getPlanById(id: Long) {
        viewModelScope.launch {
            _planStateFlow.value =
                getPlanByIdUseCase.getPlanById(id)
        }
    }
}