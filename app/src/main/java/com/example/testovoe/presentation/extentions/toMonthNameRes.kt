package com.example.testovoe.presentation.extentions

import com.example.testovoe.R

fun Int.toMonthNameShortRes(): Int = when (this) {
    1 -> R.string.january_short
    2 -> R.string.february_short
    3 -> R.string.march_short
    4 -> R.string.april_short
    5 -> R.string.may_short
    6 -> R.string.june_short
    7 -> R.string.july_short
    8 -> R.string.august_short
    9 -> R.string.september_short
    10 -> R.string.october_short
    11 -> R.string.november_short
    12 -> R.string.december_short
    else -> R.string.unknown_month
}

fun Int.toMonthNameRes(): Int = when (this) {
    1 -> R.string.january
    2 -> R.string.february
    3 -> R.string.march
    4 -> R.string.april
    5 -> R.string.may
    6 -> R.string.june
    7 -> R.string.july
    8 -> R.string.august
    9 -> R.string.september
    10 -> R.string.october
    11 -> R.string.november
    12 -> R.string.december
    else -> R.string.unknown_month
}