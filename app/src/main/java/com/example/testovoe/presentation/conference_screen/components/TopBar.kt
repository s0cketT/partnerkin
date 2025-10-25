package com.example.testovoe.presentation.conference_screen.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.testovoe.R
import com.example.testovoe.presentation.theme.IconColor
import com.example.testovoe.presentation.theme.Padding
import com.example.testovoe.presentation.theme.TextColor
import com.example.testovoe.presentation.theme.TopBarIconSize
import com.example.testovoe.presentation.theme.TopBarTextSize


@Preview
@Composable
fun TopBar() {

    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(Padding),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        IconButton(onClick = { },
            modifier = Modifier.size(TopBarIconSize).align(Alignment.CenterVertically),
            ) {
            Icon(
                painter = painterResource(id = R.drawable.back),
                contentDescription = "",
                modifier = Modifier.fillMaxSize(),
                tint = IconColor,
            )
        }

        Text(
            text = stringResource(id = R.string.top_bar_name),
            color = TextColor,
            fontSize = TopBarTextSize
        )

        IconButton(onClick = { },
            modifier = Modifier.size(TopBarIconSize).align(Alignment.CenterVertically),
        ) {
            Icon(
                painter = painterResource(R.drawable.headphones),
                contentDescription = "",
                modifier = Modifier.fillMaxSize(),
                tint = IconColor
            )
        }
    }
}