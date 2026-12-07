package io.kotelliada.kotlinconf.info

import io.kotelliada.kotlinconf.ConferenceImages

data class UiState(
    val isLoading: Boolean = false,

    val isError: Boolean = false,
    val errorMessage: String = "",

    val venueAddress: String = "",
    val images: ConferenceImages = ConferenceImages(
        "https://kotlinconf-app-prod.labs.jb.gg/2026/partner-logos/kotlinconf-light.svg",
        "https://kotlinconf-app-prod.labs.jb.gg/2026/partner-logos/kotlinconf-dark.svg"
    )
)
