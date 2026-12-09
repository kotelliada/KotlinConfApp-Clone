package io.kotelliada.kotlinconf.appinitialization

data class UiState(
    val isLoading: Boolean = false,

    val isError: Boolean = false,
    val errorMessage: String = ""
)
