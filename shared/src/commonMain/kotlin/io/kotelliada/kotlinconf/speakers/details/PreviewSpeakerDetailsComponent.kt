package io.kotelliada.kotlinconf.speakers.details

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PreviewSpeakerDetailsComponent(uiState: UiState) : SpeakerDetailsComponent {

    override val uiState: StateFlow<UiState> = MutableStateFlow(uiState)

    override fun onBackClicked() {
    }

    override fun onRetryToLoadClicked() {
    }
}
