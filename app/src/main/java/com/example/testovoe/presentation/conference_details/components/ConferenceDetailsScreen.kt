package com.example.testovoe.presentation.conference_details.components


import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.testovoe.R
import com.example.testovoe.domain.model.ConferenceDetailsDomainModel
import com.example.testovoe.presentation.components.CustomLoader
import com.example.testovoe.presentation.components.mockConferenceDetails
import com.example.testovoe.presentation.conference_details.ConferenceDetailsEvent
import com.example.testovoe.presentation.conference_details.ConferenceDetailsIntent
import com.example.testovoe.presentation.conference_details.ConferenceDetailsState
import com.example.testovoe.presentation.conference_details.ConferenceDetailsViewModel
import com.example.testovoe.presentation.extentions.toLocalDate
import com.example.testovoe.presentation.extentions.toMonthNameRes
import com.example.testovoe.presentation.theme.BackgroundCard
import com.example.testovoe.presentation.theme.BackgroundLight
import com.example.testovoe.presentation.theme.BlockSpacing
import com.example.testovoe.presentation.theme.CornerRadiusLarge
import com.example.testovoe.presentation.theme.CornerRadiusMedium
import com.example.testovoe.presentation.theme.CornerRadiusSmall
import com.example.testovoe.presentation.theme.DividerHeight
import com.example.testovoe.presentation.theme.ErrorColor
import com.example.testovoe.presentation.theme.IconColor
import com.example.testovoe.presentation.theme.IconSize
import com.example.testovoe.presentation.theme.ImageHeight
import com.example.testovoe.presentation.theme.PrimaryColor
import com.example.testovoe.presentation.theme.ScreenPadding
import com.example.testovoe.presentation.theme.SectionSpacing
import com.example.testovoe.presentation.theme.StarColor
import com.example.testovoe.presentation.theme.StarIconSize
import com.example.testovoe.presentation.theme.TagPaddingHorizontal
import com.example.testovoe.presentation.theme.TagPaddingVertical
import com.example.testovoe.presentation.theme.TagSpacing
import com.example.testovoe.presentation.theme.TagTextSize
import com.example.testovoe.presentation.theme.TextLarge
import com.example.testovoe.presentation.theme.TextMedium
import com.example.testovoe.presentation.theme.TextPrimary
import com.example.testovoe.presentation.theme.TextSecondary
import com.example.testovoe.presentation.theme.TextSecondaryLight
import com.example.testovoe.presentation.theme.TextSmall
import com.example.testovoe.presentation.theme.TextTitle
import com.example.testovoe.presentation.theme.TextXL
import com.example.testovoe.presentation.theme.TopBarIconSize
import kotlinx.coroutines.flow.filterIsInstance
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ConferenceDetailsScreen(
    navController: NavController,
    id: Int
) {
    val conferenceDetailsViewModel: ConferenceDetailsViewModel =
        koinViewModel(parameters = { parametersOf(id) })
    val state by conferenceDetailsViewModel.state.collectAsStateWithLifecycle()
    val intent = remember { conferenceDetailsViewModel::processIntent }
    val event = conferenceDetailsViewModel.event

    LaunchedEffect(Unit) {
        event.filterIsInstance<ConferenceDetailsEvent.NavigateToBack>().collect {
            navController.popBackStack()
        }
    }

    UI(state = state, intent = intent)
}


@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
private fun UI(
    state: ConferenceDetailsState = ConferenceDetailsState(),
    intent: (ConferenceDetailsIntent) -> Unit = {}
) {
    Column(modifier = Modifier.fillMaxSize()) {
        when {
            state.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CustomLoader()
                }
            }

            state.error != null -> {
                Text(
                    text = stringResource(id = state.error),
                    color = ErrorColor
                )
            }

            else -> {
                ContentConferenceDetails(
                    conference = state.conference,
                    onBackClick = { intent(ConferenceDetailsIntent.NavigateToBack) }
                )
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ContentConferenceDetails(
    conference: ConferenceDetailsDomainModel? = mockConferenceDetails,
    onBackClick: () -> Unit = {}
) {
    val startDate = conference?.startDate?.toLocalDate()
    val endDate = conference?.endDate?.toLocalDate()

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundLight)
                .padding(horizontal = ScreenPadding, vertical = ScreenPadding)
        ) {
            item {

                IconButton(
                    onClick = { onBackClick() },
                    modifier = Modifier.size(TopBarIconSize)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.back),
                        contentDescription = "",
                        modifier = Modifier.fillMaxSize(),
                        tint = IconColor,
                    )
                }

                Spacer(modifier = Modifier.height(SectionSpacing))

                Column {
                    Text(
                        text = stringResource(R.string.conference),
                        fontSize = TextMedium,
                        fontWeight = FontWeight.Normal,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    conference?.name?.let {
                        Text(
                            text = it,
                            fontSize = TextTitle,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    AsyncImage(
                        model = conference?.img,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(ImageHeight)
                            .clip(RoundedCornerShape(CornerRadiusMedium)),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.height(SectionSpacing))

                Row(horizontalArrangement = Arrangement.spacedBy(TagSpacing)) {
                    conference?.categories?.forEach { category ->
                        Box(
                            modifier = Modifier
                                .background(BackgroundCard, RoundedCornerShape(CornerRadiusLarge))
                                .padding(horizontal = TagPaddingHorizontal, vertical = TagPaddingVertical)
                        ) {
                            Text(
                                text = category.name,
                                fontSize = TagTextSize,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(BlockSpacing))

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(id = R.drawable.kalendar),
                            contentDescription = null,
                            tint = PrimaryColor,
                            modifier = Modifier.size(IconSize)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(id = R.string.date_info,
                                startDate?.dayOfMonth.toString(),
                                stringResource(id = startDate?.dayOfMonth?.toMonthNameRes()!!),
                                startDate.year,
                                endDate?.dayOfMonth.toString()
                                ),
                            fontSize = TextLarge,
                            fontWeight = FontWeight.Medium,
                            color = TextSecondary
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(id = R.drawable.location),
                            contentDescription = null,
                            tint = PrimaryColor,
                            modifier = Modifier.size(IconSize)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.month_date,
                                conference?.city.toString(),
                                conference?.country.toString()
                                ),
                            fontSize = TextLarge,
                            fontWeight = FontWeight.Medium,
                            color = TextSecondary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(BlockSpacing))

                Button(
                    onClick = {  },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryColor),
                    shape = RoundedCornerShape(CornerRadiusMedium),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(id = R.string.registration),
                        color = BackgroundLight,
                        fontSize = TextLarge,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.height(BlockSpacing))
                Text(
                    text = stringResource(R.string.related_events),
                    fontSize = TextLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(SectionSpacing))

                RelatedEventsSection()

                Spacer(modifier = Modifier.height(BlockSpacing))
                Text(
                    text = stringResource(R.string.about_event_title),
                    fontSize = TextXL,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = stringResource(R.string.about_event_text),
                    fontSize = TextMedium,
                    lineHeight = 24.sp,
                    color = TextPrimary
                )

                Spacer(modifier = Modifier.height(BlockSpacing))

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = stringResource(R.string.key_features_title),
                        fontSize = TextLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = stringResource(R.string.key_features_text),
                        fontSize = TextMedium,
                        lineHeight = 24.sp,
                        color = TextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(BlockSpacing))

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = stringResource(R.string.audience_title),
                        fontSize = TextLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = stringResource(R.string.audience_text),
                        fontSize = TextMedium,
                        lineHeight = 24.sp,
                        color = TextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(BlockSpacing))

                Text(
                    text = stringResource(R.string.invitation_text),
                    fontSize = TextMedium,
                    lineHeight = 24.sp,
                    color = TextPrimary
                )

                Spacer(modifier = Modifier.height(64.dp))
            }
        }
    }
}

// 🔹 Related Events Section
@Composable
private fun RelatedEventsSection() {
    val events = listOf(
        RelatedEvent(title = "ЛАС-ВЕГАС ЯНВ ‘24", rating = null, isNew = true),
        RelatedEvent(title = "ЛАС-ВЕГАС ЯНВ ‘23", rating = "5.0", isNew = false),
        RelatedEvent(title = "ЛАС-ВЕГАС ЯНВ ‘22", rating = "8.3", isNew = false)
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        events.forEachIndexed { index, event ->
            RelatedEventItem(event)
            if (index < events.lastIndex) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(DividerHeight)
                        .background(BackgroundCard)
                )
            }
        }
    }
}

@SuppressLint("ResourceType")
@Composable
private fun RelatedEventItem(event: RelatedEvent) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (event.isNew) {
                Box(
                    modifier = Modifier
                        .background(BackgroundCard, RoundedCornerShape(CornerRadiusSmall))
                        .padding(horizontal = 5.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = stringResource(R.string.new_tag),
                        fontSize = TextSmall,
                        fontWeight = FontWeight.Medium,
                        color = PrimaryColor
                    )
                }
            }

            Text(
                text = event.title,
                fontSize = TextMedium,
                fontWeight = FontWeight.SemiBold,
                color = if (event.isNew) PrimaryColor else TextSecondaryLight
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            event.rating?.let {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.star),
                        contentDescription = null,
                        tint = StarColor,
                        modifier = Modifier.size(StarIconSize)
                    )
                    Text(
                        text = it,
                        fontSize = TextMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = TextSecondary.copy(alpha = 0.7f)
                    )
                }
            }

            Text(
                text = stringResource(id = R.string.right_arrow),
                fontSize = 20.sp,
                color = if (event.isNew) PrimaryColor else TextSecondaryLight
            )
        }
    }
}

data class RelatedEvent(
    val title: String,
    val rating: String?,
    val isNew: Boolean
)