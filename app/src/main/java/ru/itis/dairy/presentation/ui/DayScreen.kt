package ru.itis.dairy.presentation.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import ru.itis.dairy.R
import ru.itis.dairy.presentation.model.HourPlans
import ru.itis.dairy.presentation.ui.navigate.Route
import ru.itis.dairy.presentation.viewmodel.DayViewModel
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.ZoneId
import java.util.Calendar
import java.util.Date
import java.util.Locale

private const val BASE_LOCALE = "ru"
private const val DATE_FORMAT = "yyyy-MM-dd"

@Composable
fun DayScreen(
    navController: NavController,
    dayViewModel: DayViewModel = hiltViewModel()
) {
    val plansList by dayViewModel.plansListStateFlow.collectAsState()
    val calendar by dayViewModel.calendarStateFlow.collectAsState()
    DayScreen(
        plansList,
        calendar,
        { dayViewModel.getPlansByDate(it) },
        { navController.navigate(Route.ADD_ROUTE.destination) },
        { planId ->
            navController.navigate("${Route.INFO_ROUTE.destination}/$planId")
        },
        { dayViewModel.setCalendar(it) }
    )
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun DayScreen(
    plans: List<HourPlans>,
    calendar: Calendar,
    onDateChoose: (LocalDate) -> Unit,
    onAddClick: () -> Unit,
    onPlanClick: (Long) -> Unit,
    onCalendarChange: (Calendar) -> Unit
) {
    var showDatePicker by remember { mutableStateOf(false) }
    val formatter = SimpleDateFormat(DATE_FORMAT, Locale(BASE_LOCALE))
    var date by remember { mutableStateOf(calendar.time) }
    val formattedDate = remember { derivedStateOf { (formatter.format(date) )} }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { onAddClick() }) {
                Icon(Icons.Filled.Add, stringResource(R.string.add))
            }
        }
    ) {
        Column {
            Text(
                text = formattedDate.value,
                fontSize = 24.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                textAlign = TextAlign.Center,
            )

            Button(
                onClick = {
                    showDatePicker = true
                },
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
            ) {
                Text(stringResource(R.string.button_choose_date))
            }

            if (showDatePicker) {
                DatePickerModal(
                    { pickedDate ->
                        if (pickedDate != null) {
                            val calendarDate = Date(pickedDate)
                            val localDate =
                                calendarDate.toInstant().atZone(ZoneId.systemDefault())
                                    .toLocalDate()
                            val newCalendar = Calendar.getInstance()
                            newCalendar.time = calendarDate
                            onCalendarChange(newCalendar)
                            date = calendarDate
                            onDateChoose(localDate)
                            showDatePicker = false
                        }
                    },
                    { showDatePicker = false }
                )
            }
            LazyColumn {
                items(plans) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, Color.Black, RoundedCornerShape(8.dp))
                            .padding(12.dp)
                    ) {
                        Text(
                            text = "${it.startHour}:00 - ${it.endHour}:00",
                            fontSize = 24.sp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 4.dp),
                            textAlign = TextAlign.Center
                        )
                        it.plans.forEach { plan ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                                    .padding(vertical = 4.dp, horizontal = 4.dp)
                                    .clickable( onClick = { onPlanClick(plan.id) })
                            ) {
                                Text(
                                    text = plan.name,
                                    fontSize = 16.sp
                                )
                                Text(
                                    text = "${plan.dateStart.hour}:${if (plan.dateStart.minute == 0) "00" else plan.dateStart.minute} - ${plan.dateFinish.hour}:${if (plan.dateFinish.minute == 0) "00" else plan.dateFinish.minute}",
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}