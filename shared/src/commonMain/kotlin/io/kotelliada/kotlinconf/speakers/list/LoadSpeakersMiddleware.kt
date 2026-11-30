package io.kotelliada.kotlinconf.speakers.list

import io.kotelliada.kotlinconf.ConferenceService
import io.kotelliada.kotlinconf.utils.Result
import io.kotelliada.mvi.Middleware
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow

@OptIn(ExperimentalCoroutinesApi::class)
class LoadSpeakersMiddleware(
    private val conferenceService: ConferenceService
) : Middleware<SpeakersListComponent.Action, UiState, SpeakersListComponent.Effect> {

    override fun bind(
        actions: Flow<SpeakersListComponent.Action>,
        state: StateFlow<UiState>,
        emitEffect: (SpeakersListComponent.Effect) -> Unit
    ): Flow<SpeakersListComponent.Action> {
        return actions
            .filter { action ->
                action is SpeakersListComponent.InternalAction.LoadSpeakers ||
                        action is SpeakersListComponent.UiAction.RetryToLoadSpeakers
            }
            .flatMapLatest {
                flow {
                    emit(SpeakersListComponent.InternalAction.LoadSpeakersStarted())

                    val speakersResult = conferenceService.fetchSpeakers()

                    if (speakersResult is Result.Success) {
                        emit(SpeakersListComponent.InternalAction.LoadSpeakersSuccess(speakersResult.value))
                    } else {
                        val result = speakersResult as Result.Failure
                        emit(SpeakersListComponent.InternalAction.LoadSpeakersFailed(result.error))
                    }
                }
            }
    }
}
