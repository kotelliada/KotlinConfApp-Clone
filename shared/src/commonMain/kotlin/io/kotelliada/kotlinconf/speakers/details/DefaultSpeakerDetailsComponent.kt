package io.kotelliada.kotlinconf.speakers.details

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.essenty.instancekeeper.InstanceKeeper
import com.arkivanov.essenty.instancekeeper.getOrCreate
import io.kotelliada.kotlinconf.ConferenceService
import io.kotelliada.kotlinconf.SpeakerId
import io.kotelliada.mvi.Reducer
import io.kotelliada.mvi.Store
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainCoroutineDispatcher
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.StateFlow

class DefaultSpeakerDetailsComponent(
    componentContext: ComponentContext,
    private val speakerId: SpeakerId,
    private val mainDispatcher: MainCoroutineDispatcher,
    private val conferenceService: ConferenceService,
    private val onBackClick: () -> Unit
): ComponentContext by componentContext, SpeakerDetailsComponent {

    private val retainedLogic = instanceKeeper.getOrCreate {
        RetainedLogic(
            mainDispatcher = mainDispatcher,
            conferenceService = conferenceService,
            speakerId = speakerId
        )
    }

    override val uiState: StateFlow<UiState> = retainedLogic.store.state

    override fun onBackClicked() {
        onBackClick()
    }

    override fun onRetryToLoadClicked() {
        val action = SpeakerDetailsComponent.UiAction.RetryToLoadSpeaker()
        retainedLogic.store.acceptAction(action)
    }
}

private class RetainedLogic(
    mainDispatcher: MainCoroutineDispatcher,
    conferenceService: ConferenceService,
    speakerId: SpeakerId
) : InstanceKeeper.Instance {
    val coroutineScope = CoroutineScope(mainDispatcher.immediate + SupervisorJob())

    val store = Store(
        reducer = SpeakerDetailsReducer(),
        middlewares = listOf(LoadSpeakerMiddleware(conferenceService, speakerId)),
        coroutineScope = coroutineScope,
        mainDispatcher = mainDispatcher,
        initialState = UiState(isLoading = true)
    )

    init {
        store.acceptAction(SpeakerDetailsComponent.InternalAction.LoadSpeaker())
    }

    override fun onDestroy() {
        super.onDestroy()
        coroutineScope.cancel()
    }
}

private class SpeakerDetailsReducer : Reducer<UiState, SpeakerDetailsComponent.Action> {

    override fun reduce(
        state: UiState,
        action: SpeakerDetailsComponent.Action
    ): UiState {
        return when (action) {
            is SpeakerDetailsComponent.InternalAction.LoadSpeaker,
            is SpeakerDetailsComponent.UiAction.RetryToLoadSpeaker -> state.copy(
                isLoading = true
            )

            is SpeakerDetailsComponent.InternalAction.LoadSpeakerSuccess -> state.copy(
                isLoading = false,
                isError = false,
                errorMessage = "",
                speaker = action.speaker
            )

            // TODO: Replace hardcoded string
            is SpeakerDetailsComponent.InternalAction.LoadSpeakerFailed -> state.copy(
                isLoading = false,
                isError = true,
                errorMessage = action.appError.message ?: "Unknown error",
                speaker = null
            )
        }
    }
}
