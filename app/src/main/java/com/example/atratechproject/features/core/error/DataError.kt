package com.example.atratechproject.features.core.error

sealed interface DataError{
    enum class Network: DataError {
        NO_CONNECTION,
        REQUEST_TIMEOUT,
        HOST_UNREACHABLE,

        BAD_REQUEST,
        UNAUTHORIZED,
        FORBIDDEN,
        NOT_FOUND,
        PAYLOAD_TOO_LARGE,

        SERVER_ERROR,
        BAD_GATEWAY,
        SERVICE_UNAVAILABLE,
        GATEWAY_TIMEOUT,


        UNKNOWN_ERROR
    }
}