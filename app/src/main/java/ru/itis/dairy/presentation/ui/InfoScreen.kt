package ru.itis.dairy.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import ru.itis.dairy.R
import ru.itis.dairy.domain.model.Plan
import ru.itis.dairy.presentation.viewmodel.InfoViewModel

@Composable
fun InfoScreen(
    navController: NavController,
    infoViewModel: InfoViewModel = hiltViewModel()
) {
    val plan by infoViewModel.planStateFlow.collectAsState()
    InfoScreen(
        plan = plan
    )
}

@Composable
fun InfoScreen(
    plan: Plan?
) {
    Column {
        if (plan != null) {
            Text(
                text = plan.name,
                fontSize = 24.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                textAlign = TextAlign.Center,
            )
            Text(
                text = "${stringResource(R.string.description)}: ${plan.description}",
                fontSize = 16.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
            )
            Text(
                text = "${stringResource(R.string.start)}: ${
                    plan.dateStart.toString().replace("T", " ")
                }",
                fontSize = 12.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
            )
            Text(
                text = "${stringResource(R.string.finish)}: ${
                    plan.dateFinish.toString().replace("T", " ")
                }",
                fontSize = 12.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
            )
        }
    }
}