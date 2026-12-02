package io.kotelliada.kotlinconf.speakers.details

import io.kotelliada.kotlinconf.Speaker
import io.kotelliada.kotlinconf.utils.AppError
import kotlinx.coroutines.flow.StateFlow

interface SpeakerDetailsComponent {
    val uiState: StateFlow<UiState>

    fun onBackClicked()

    fun onRetryToLoadClicked()

    sealed interface Action

    sealed interface UiAction : Action {
        class RetryToLoadSpeaker : Action
    }

    sealed interface InternalAction : Action {
        class LoadSpeaker : InternalAction

        class LoadSpeakerSuccess(val speaker: Speaker) : InternalAction

        class LoadSpeakerFailed(val appError: AppError) : InternalAction
    }

    sealed interface Effect
}
