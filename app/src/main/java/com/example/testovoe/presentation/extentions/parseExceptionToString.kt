package com.example.testovoe.presentation.extentions

import com.example.testovoe.R
import com.example.testovoe.domain.model.ExceptionDomainModel


fun ExceptionDomainModel.parseToString(): Int {
    return when (this) {
        is ExceptionDomainModel.NoInternet -> R.string.error_no_internet
        is ExceptionDomainModel.Other -> R.string.error_api
    }
}