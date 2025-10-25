package com.example.testovoe.presentation.conference_screen.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.testovoe.R
import com.example.testovoe.presentation.components.CustomLoader
import com.example.testovoe.presentation.conference_screen.ConferenceEvent
import com.example.testovoe.presentation.conference_screen.ConferenceIntent
import com.example.testovoe.presentation.conference_screen.ConferenceState
import com.example.testovoe.presentation.conference_screen.ConferenceViewModel
import com.example.testovoe.presentation.extentions.toLocalDate
import com.example.testovoe.presentation.extentions.toMonthNameShortRes
import com.example.testovoe.presentation.theme.CardTitleSize
import com.example.testovoe.presentation.theme.ErrorColor
import com.example.testovoe.presentation.theme.Padding
import com.example.testovoe.presentation.theme.SpaserSize
import com.example.testovoe.presentation.theme.TextColor
import kotlinx.coroutines.flow.filterIsInstance
import org.koin.androidx.compose.koinViewModel

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ConferenceScreen(navController: NavController) {
    val conferenceViewModel: ConferenceViewModel = koinViewModel()
    val state by conferenceViewModel.state.collectAsStateWithLifecycle()
    val intent = remember { conferenceViewModel::processIntent }
    val event = conferenceViewModel.event

    LaunchedEffect(Unit) {
        event.filterIsInstance<ConferenceEvent.NavigateToConferenceDetails>().collect { event ->
            navController.navigate("conference_details/${event.conferenceId}")
        }
    }

    UI(state = state, intent = intent)
}


@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
private fun UI(
    state: ConferenceState = ConferenceState(),
    intent: (ConferenceIntent) -> Unit = {}
) {

    Column(modifier = Modifier.fillMaxSize()) {
        TopBar()

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            when {
                state.isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CustomLoader()
                    }
                }

                state.conference.isNotEmpty() -> {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        itemsIndexed(state.conference, key = { _, conf -> conf.id }) { _, conf ->
                            val startDate = conf.start_date.toLocalDate()

                            Text(
                                text = stringResource(id = R.string.month_date,
                                    stringResource(id = startDate.monthValue.toMonthNameShortRes()),
                                    startDate.year
                                    ),
                                fontSize = CardTitleSize,
                                fontWeight = FontWeight.SemiBold,
                                color = TextColor,
                                modifier = Modifier.padding(Padding)
                            )

                            ConferenceCard(
                                conf = conf,
                                onConferenceClick =  { id ->
                                    intent(ConferenceIntent.NavigateToConferenceDetailsScreen(conferenceId = id))
                                }
                                )

                            Spacer(modifier = Modifier.size(SpaserSize))
                        }
                    }
                }

                state.error != null -> {
                    Text(
                        text = stringResource(id = state.error),
                        color = ErrorColor,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                else -> {
                    Text(
                        text = stringResource(id = R.string.error_api)
                    )
                }
            }
        }
    }

}

