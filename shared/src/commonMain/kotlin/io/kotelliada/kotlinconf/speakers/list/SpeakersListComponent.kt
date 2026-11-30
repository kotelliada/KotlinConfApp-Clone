package io.kotelliada.kotlinconf.speakers.list

import io.kotelliada.kotlinconf.Speaker
import io.kotelliada.kotlinconf.utils.AppError
import kotlinx.coroutines.flow.StateFlow

interface SpeakersListComponent {
    val uiState: StateFlow<UiState>

    fun onSearchClicked()

    fun onSearchValueChanged(newSearchValue: String)

    fun onCloseSearchClicked()

    fun onRetryToLoadClicked()

    fun onSpeakerClicked(speaker: SpeakerWithHighlights)

    sealed interface Action

    sealed interface UiAction : Action {
        class RetryToLoadSpeakers : UiAction

        class SearchIconClicked : UiAction

        class SearchValueChanged(val newSearchValue: String) : UiAction

        class CloseSearchClicked : UiAction
    }

    sealed interface InternalAction : Action {
        class LoadSpeakers : InternalAction

        class LoadSpeakersStarted : InternalAction

        class LoadSpeakersSuccess(
            val speakers: List<Speaker>
        ) : InternalAction

        class LoadSpeakersFailed(
            val error: AppError
        ) : InternalAction

        class SearchedSpeakers(
            val speakers: List<SpeakerWithHighlights>
        ): InternalAction
    }

    sealed interface Effect
}
