package ru.itis.dairy.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import ru.itis.dairy.R
import ru.itis.dairy.domain.model.Plan
import ru.itis.dairy.presentation.viewmodel.AddViewModel
import java.text.SimpleDateFormat
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.util.Calendar
import java.util.Date
import java.util.Locale

private const val BASE_LOCALE = "ru"
private const val DATE_FORMAT = "yyyy-MM-dd"

@Composable
fun AddScreen(
    navController: NavController,
    addViewModel: AddViewModel = hiltViewModel()
) {
    AddScreen(
        { addViewModel.savePlan(it) },
        { navController.popBackStack() }
    )
}

@Composable
fun AddScreen(
    onSave: (Plan) -> Unit,
    popBackStack: () -> Unit
) {
    var showDatePicker by remember { mutableStateOf(false) }
    var localDate by remember { mutableStateOf(LocalDate.now()) }
    val formatter = SimpleDateFormat(DATE_FORMAT, Locale(BASE_LOCALE))
    val calendar = Calendar.getInstance()
    var date by remember { mutableStateOf(calendar.time) }
    val formattedDate = remember { derivedStateOf { formatter.format(date) } }
    var startTime by remember { mutableStateOf("") }
    var endTime by remember { mutableStateOf("") }
    var taskName by remember { mutableStateOf("") }
    var taskDescription by remember { mutableStateOf("") }
    val timeRegex = remember { Regex("^([0-1]?[0-9]|2[0-3]):[0-5][0-9]$") }
    var isFinishDateError by remember { mutableStateOf(false) }

    if (showDatePicker) {
        DatePickerModal(
            { pickedDate ->
                if (pickedDate != null) {
                    val calendarDate = Date(pickedDate)
                    localDate =
                        (pickedDate.toLong() / 1000).toLocalDateFromSeconds()
                    date = calendarDate

                    showDatePicker = false
                }
            },
            { showDatePicker = false }
        )
    }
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

        OutlinedTextField(
            value = startTime,
            onValueChange = { newValue ->
                val digitsOnly = newValue.filter { it.isDigit() }

                when {
                    digitsOnly.isEmpty() -> startTime = ""

                    digitsOnly.length == 1 -> startTime = digitsOnly

                    digitsOnly.length == 2 -> startTime = "${digitsOnly.take(2)}:"

                    digitsOnly.length > 2 -> {
                        val hours = digitsOnly.take(2)
                        val minutes = digitsOnly.drop(2).take(2)
                        startTime = "$hours:$minutes"
                    }
                }

                if (startTime.length > 5) {
                    startTime = startTime.take(5)
                }
            },
            label = { Text(stringResource(R.string.start)) },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            placeholder = { Text("12:15") },
            isError = startTime.isNotEmpty() && !startTime.matches(timeRegex)
        )

        OutlinedTextField(
            value = endTime,
            onValueChange = { newValue ->
                val digitsOnly = newValue.filter { it.isDigit() }

                when {
                    digitsOnly.isEmpty() -> endTime = ""

                    digitsOnly.length == 1 -> endTime = digitsOnly

                    digitsOnly.length == 2 -> endTime = "${digitsOnly.take(2)}:"

                    digitsOnly.length > 2 -> {
                        val hours = digitsOnly.take(2)
                        val minutes = digitsOnly.drop(2).take(2)
                        endTime = "$hours:$minutes"
                    }
                }

                if (endTime.length > 5) {
                    endTime = endTime.take(5)
                }
            },
            label = { Text(stringResource(R.string.finish)) },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            placeholder = { Text("18:00") },
            isError = endTime.isNotEmpty() && !endTime.matches(timeRegex) || isFinishDateError
        )

        OutlinedTextField(
            value = taskName,
            onValueChange = { taskName = it },
            label = { Text(stringResource(R.string.plan_name)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = taskDescription,
            onValueChange = { taskDescription = it },
            label = { Text(stringResource(R.string.description)) },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            maxLines = 5
        )
        Button(
            onClick = {
                fun isValidTimeFormat(time: String): Boolean {
                    val parts = time.split(":")
                    if (parts.size != 2) return false
                    return try {
                        val hours = parts[0].toInt()
                        val minutes = parts[1].toInt()
                        hours in 0..23 && minutes in 0..59
                    } catch (e: NumberFormatException) {
                        false
                    }
                }

                if (!isValidTimeFormat(startTime) || !isValidTimeFormat(endTime)) {
                    isFinishDateError = true
                    return@Button
                }

                val partsStart = startTime.split(":")
                val startLocalDateTime = try {
                    localDate.atTime(partsStart[0].toInt(), partsStart[1].toInt())
                } catch (e: Exception) {
                    isFinishDateError = true
                    return@Button
                }

                val partsFinish = endTime.split(":")
                val finishLocalDateTime = try {
                    localDate.atTime(partsFinish[0].toInt(), partsFinish[1].toInt())
                } catch (e: Exception) {
                    isFinishDateError = true
                    return@Button
                }

                if (startLocalDateTime.isAfter(finishLocalDateTime)) {
                    isFinishDateError = true
                } else {
                    onSave(
                        Plan(
                            name = taskName,
                            description = taskDescription,
                            dateStart = startLocalDateTime,
                            dateFinish = finishLocalDateTime,
                        )
                    )
                    popBackStack()
                }
            },
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
        ) {
            Text(stringResource(R.string.button_save))
        } //в идеале избавиться от этих if else и юзать валидацию, но пока так
    }
}

fun Long.toLocalDateFromSeconds(zoneId: ZoneId = ZoneId.systemDefault()): LocalDate {
    return Instant.ofEpochSecond(this)
        .atZone(zoneId)
        .toLocalDate()
}

fun String.isValidTimeFormat(): Boolean {
    val parts = split(":")
    return parts.size == 2 && parts.all { it.toIntOrNull() in 0..59 }
}

