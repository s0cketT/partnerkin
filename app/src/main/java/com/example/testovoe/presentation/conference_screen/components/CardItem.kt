package com.example.testovoe.presentation.conference_screen.components

import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.testovoe.R
import com.example.testovoe.domain.model.ConferenceDomainModel
import com.example.testovoe.presentation.components.mockConference
import com.example.testovoe.presentation.extentions.toLocalDate
import com.example.testovoe.presentation.extentions.toMonthNameShortRes
import com.example.testovoe.presentation.theme.BackgroundCardColor
import com.example.testovoe.presentation.theme.BetweenBlocksSpace
import com.example.testovoe.presentation.theme.CanceledTagBorderColor
import com.example.testovoe.presentation.theme.CanceledTagTextColor
import com.example.testovoe.presentation.theme.CardCanceledColor
import com.example.testovoe.presentation.theme.CardContentPadding
import com.example.testovoe.presentation.theme.CardDateSize
import com.example.testovoe.presentation.theme.CardIconSize
import com.example.testovoe.presentation.theme.CardInnerCornerRadius
import com.example.testovoe.presentation.theme.CardInnerImageHeight
import com.example.testovoe.presentation.theme.CardInnerImageWidth
import com.example.testovoe.presentation.theme.CardMonthSize
import com.example.testovoe.presentation.theme.CardOuterPadding
import com.example.testovoe.presentation.theme.CardRounding
import com.example.testovoe.presentation.theme.CardTitleSize
import com.example.testovoe.presentation.theme.DateTextColor
import com.example.testovoe.presentation.theme.SecondaryCardBackground
import com.example.testovoe.presentation.theme.SpaserSize
import com.example.testovoe.presentation.theme.TagCornerRadius
import com.example.testovoe.presentation.theme.TagIconSize
import com.example.testovoe.presentation.theme.TagPaddingHorizontal
import com.example.testovoe.presentation.theme.TagPaddingVertical
import com.example.testovoe.presentation.theme.TagSpacing
import com.example.testovoe.presentation.theme.TagTextSize
import com.example.testovoe.presentation.theme.TextLocation
import com.example.testovoe.presentation.theme.TitleTextColor

@SuppressLint("DefaultLocale")
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ConferenceCard(
    conf: ConferenceDomainModel.Conference = mockConference,
    onConferenceClick: (Int) -> Unit = { _ ->}
) {
    val startDate = conf.start_date.toLocalDate()
    val endDate = conf.end_date.toLocalDate()

    val isCanceled = conf.status.equals("canceled", ignoreCase = true)

    val backgroundColor =
        if (isCanceled) CardCanceledColor.copy(alpha = 0.1f)
        else BackgroundCardColor

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(backgroundColor, shape = RoundedCornerShape(CardRounding))
            .padding(CardOuterPadding)
            .clickable {
                onConferenceClick(conf.id)
            }
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start
        ) {
            if (isCanceled) {
                CanceledTag()
                Spacer(modifier = Modifier.height(SpaserSize / 2))
            }

            Text(
                text = conf.title,
                fontSize = CardTitleSize,
                fontWeight = FontWeight.SemiBold,
                color = TitleTextColor,
            )

            Spacer(modifier = Modifier.height(BetweenBlocksSpace))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (isCanceled)
                        CardCanceledColor.copy(alpha = 0.06f)
                    else
                        SecondaryCardBackground.copy(alpha = 0.04f)
                ),
                shape = RoundedCornerShape(CardInnerCornerRadius),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(CardContentPadding),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AsyncImage(
                        model = conf.img,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(
                                width = CardInnerImageWidth,
                                height = CardInnerImageHeight
                            )
                            .clip(RoundedCornerShape(CardInnerCornerRadius))
                    )

                    Spacer(modifier = Modifier.width(SpaserSize))

                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        if (conf.oneDay == 0) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        String.format("%02d", startDate.dayOfMonth),
                                        fontSize = CardDateSize,
                                        fontWeight = FontWeight.Light,
                                        color = DateTextColor
                                    )
                                    Text(
                                        "-",
                                        fontSize = CardDateSize,
                                        fontWeight = FontWeight.Light,
                                        color = DateTextColor
                                    )
                                    Text(
                                        String.format("%02d", endDate.dayOfMonth),
                                        fontSize = CardDateSize,
                                        fontWeight = FontWeight.Light,
                                        color = DateTextColor
                                    )
                                }
                                Row {
                                    Text(
                                        text = stringResource(id = startDate.monthValue.toMonthNameShortRes()),
                                        fontSize = CardMonthSize,
                                        color = DateTextColor.copy(alpha = 0.6f)
                                    )
                                    Spacer(modifier = Modifier.width(SpaserSize))
                                    Text(
                                        text = stringResource(id = endDate.monthValue.toMonthNameShortRes()),
                                        fontSize = CardMonthSize,
                                        color = DateTextColor.copy(alpha = 0.6f)
                                    )
                                }
                            }
                        } else {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = startDate.year.toString(),
                                    fontSize = 32.sp,
                                    fontWeight = FontWeight.Light,
                                    color = DateTextColor
                                )
                                Text(
                                    text = stringResource(id = startDate.monthValue.toMonthNameShortRes()),
                                    fontSize = 16.sp,
                                    color = DateTextColor.copy(alpha = 0.6f),
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(BetweenBlocksSpace))

            if (conf.categories.isNotEmpty()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    conf.categories.forEachIndexed { index, category ->
                        TagChip(text = category.name)
                        if (index != conf.categories.lastIndex)
                            Spacer(modifier = Modifier.width(SpaserSize / 2))
                    }
                }
                Spacer(modifier = Modifier.height(SpaserSize / 2))
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(id = R.drawable.location),
                    contentDescription = null,
                    tint = DateTextColor,
                    modifier = Modifier.size(CardIconSize)
                )
                Spacer(modifier = Modifier.width(SpaserSize / 2))
                Text(
                    text = getConferenceLocation(conf),
                    fontSize = TextLocation,
                    color = TitleTextColor
                )
            }
        }
    }
}

@Composable
fun CanceledTag() {
    Row(
        modifier = Modifier
            .border(
                width = 1.dp,
                color = CanceledTagBorderColor,
                shape = RoundedCornerShape(TagCornerRadius)
            )
            .padding(horizontal = TagPaddingHorizontal, vertical = TagPaddingVertical),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = R.drawable.location),
            contentDescription = null,
            tint = CanceledTagTextColor,
            modifier = Modifier.size(TagIconSize)
        )
        Spacer(modifier = Modifier.width(TagSpacing))
        Text(
            text = stringResource(id = R.string.canceled),
            fontSize = TagTextSize,
            fontWeight = FontWeight.SemiBold,
            color = CanceledTagTextColor
        )
    }
}



@Composable
fun getConferenceLocation(conf: ConferenceDomainModel.Conference): String {
    return if (conf.format.equals("online", ignoreCase = true)) {
        stringResource(id = R.string.online)
    } else {
        stringResource(id = R.string.card_location,
            conf.city,
            conf.country
            )
    }
}



@Composable
fun TagChip(text: String) {
    Box(
        modifier = Modifier
            .background(Color.White, shape = RoundedCornerShape(60.dp))
            .padding(horizontal = 10.dp)
            .clickable {},
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF060A3C)
        )
    }
}

