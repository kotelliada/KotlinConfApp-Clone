package io.kotelliada.kotlinconf.speakers.details

import io.kotelliada.kotlinconf.Speaker

data class UiState(
    val isLoading: Boolean = false,

    val isError: Boolean = false,
    val errorMessage: String = "",

    val speaker: Speaker? = null
)
