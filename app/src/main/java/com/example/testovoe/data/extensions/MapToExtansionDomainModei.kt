package com.example.testovoe.data.extensions

import com.example.testovoe.domain.model.ExceptionDomainModel

fun Throwable.mapToExceptionDomainModel(): ExceptionDomainModel = when (this) {

    is java.net.UnknownHostException,
    is java.net.SocketTimeoutException -> ExceptionDomainModel.NoInternet(this)


    is ExceptionDomainModel -> this
    else -> ExceptionDomainModel.Other(this)
}