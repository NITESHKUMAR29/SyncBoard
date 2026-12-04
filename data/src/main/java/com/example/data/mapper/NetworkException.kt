package com.example.data.mapper

import com.example.data.network.NetworkException
import com.example.domain.error.AppError

 fun NetworkException.toAppError(): AppError {

    return when (this) {

        is NetworkException.NoInternet ->
            AppError.NoInternet()

        is NetworkException.Timeout ->
            AppError.Timeout()

        is NetworkException.Unauthorized ->
            AppError.Unauthorized()

        is NetworkException.Forbidden ->
            AppError.Forbidden()

        is NetworkException.NotFound ->
            AppError.NotFound()

        is NetworkException.ServerError ->
            AppError.ServerError()

        is NetworkException.EmptyResponse ->
            AppError.Unknown()

        is NetworkException.Unknown ->
            AppError.Unknown()
    }
}