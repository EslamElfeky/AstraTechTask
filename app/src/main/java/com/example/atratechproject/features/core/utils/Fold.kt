package com.example.atratechproject.features.core.utils

import com.example.atratechproject.features.core.RootError
import com.example.atratechproject.features.core.Result

inline fun <D, E : RootError, R> Result<D, E>.fold(
    onSuccess: (D) -> R,
    onFailure: (E) -> R
): R = when (this) {
    is Result.Success -> onSuccess(data)
    is Result.Error -> onFailure(error)
}