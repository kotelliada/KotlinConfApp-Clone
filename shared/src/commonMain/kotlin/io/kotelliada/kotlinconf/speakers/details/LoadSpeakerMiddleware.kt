package io.kotelliada.kotlinconf.speakers.details

import io.kotelliada.kotlinconf.ConferenceService
import io.kotelliada.kotlinconf.SpeakerId
import io.kotelliada.kotlinconf.utils.Result
import io.kotelliada.mvi.Middleware
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow

@OptIn(ExperimentalCoroutinesApi::class)
class LoadSpeakerMiddleware(
    private val conferenceService: ConferenceService,
    private val speakerId: SpeakerId
) : Middleware<SpeakerDetailsComponent.Action, UiState, SpeakerDetailsComponent.Effect> {

    override fun bind(
        actions: Flow<SpeakerDetailsComponent.Action>,
        state: StateFlow<UiState>,
        emitEffect: (SpeakerDetailsComponent.Effect) -> Unit
    ): Flow<SpeakerDetailsComponent.Action> {
        return actions
            .filter { action ->
                action is SpeakerDetailsComponent.InternalAction.LoadSpeaker ||
                        action is SpeakerDetailsComponent.UiAction.RetryToLoadSpeaker
            }
            .flatMapLatest {
                flow {
                    val speakersResult = conferenceService.fetchSpeakers()

                    if (speakersResult is Result.Success) {
                        val speaker = speakersResult.value.first { it.id == speakerId }
                        emit(SpeakerDetailsComponent.InternalAction.LoadSpeakerSuccess(speaker))
                    } else {
                        val result = speakersResult as Result.Failure
                        emit(SpeakerDetailsComponent.InternalAction.LoadSpeakerFailed(result.error))
                    }
                }
            }
    }
}
