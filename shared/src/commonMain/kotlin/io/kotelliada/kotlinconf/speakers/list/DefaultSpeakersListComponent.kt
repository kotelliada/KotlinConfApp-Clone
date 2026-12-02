package io.kotelliada.kotlinconf.speakers.list

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.essenty.instancekeeper.InstanceKeeper
import com.arkivanov.essenty.instancekeeper.getOrCreate
import io.kotelliada.kotlinconf.ConferenceService
import io.kotelliada.kotlinconf.SpeakerId
import io.kotelliada.kotlinconf.ui.components.MainHeaderContainerState
import io.kotelliada.mvi.Reducer
import io.kotelliada.mvi.Store
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainCoroutineDispatcher
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.StateFlow

class DefaultSpeakersListComponent(
    componentContext: ComponentContext,
    private val mainDispatcher: MainCoroutineDispatcher,
    defaultDispatcher: CoroutineDispatcher,
    private val conferenceService: ConferenceService,
    private val onSpeakerClick: (SpeakerId) -> Unit
): ComponentContext by componentContext, SpeakersListComponent {

    private val retainedLogic = instanceKeeper.getOrCreate {
        RetainedLogic(
            mainDispatcher = mainDispatcher,
            defaultDispatcher = defaultDispatcher,
            conferenceService = conferenceService
        )
    }

    override val uiState: StateFlow<UiState> = retainedLogic.store.state

    override fun onSearchClicked() {
        val action = SpeakersListComponent.UiAction.SearchIconClicked()
        retainedLogic.store.acceptAction(action)
    }

    override fun onSearchValueChanged(newSearchValue: String) {
        val action = SpeakersListComponent.UiAction.SearchValueChanged(newSearchValue)
        retainedLogic.store.acceptAction(action)
    }

    override fun onCloseSearchClicked() {
        val action = SpeakersListComponent.UiAction.CloseSearchClicked()
        retainedLogic.store.acceptAction(action)
    }

    override fun onRetryToLoadClicked() {
        val action = SpeakersListComponent.UiAction.RetryToLoadSpeakers()
        retainedLogic.store.acceptAction(action)
    }

    override fun onSpeakerClicked(speaker: SpeakerWithHighlights) {
        onSpeakerClick(speaker.speaker.id)
    }
}

private class RetainedLogic(
    mainDispatcher: MainCoroutineDispatcher,
    defaultDispatcher: CoroutineDispatcher,
    conferenceService: ConferenceService
) : InstanceKeeper.Instance {

    val coroutineScope = CoroutineScope(mainDispatcher.immediate + SupervisorJob())

    val store = Store(
        reducer = SpeakersListReducer(),
        middlewares = listOf(
            LoadSpeakersMiddleware(conferenceService),
            SearchSpeakersMiddleware(defaultDispatcher)
        ),
        coroutineScope = coroutineScope,
        mainDispatcher = mainDispatcher,
        initialState = UiState()
    )

    init {
        store.acceptAction(SpeakersListComponent.InternalAction.LoadSpeakers())
    }

    override fun onDestroy() {
        super.onDestroy()
        coroutineScope.cancel()
    }
}

class SpeakersListReducer : Reducer<UiState, SpeakersListComponent.Action> {

    override fun reduce(
        state: UiState,
        action: SpeakersListComponent.Action
    ): UiState {
        return when (action) {
            is SpeakersListComponent.InternalAction.LoadSpeakersStarted -> state.copy(
                isLoading = true
            )

            is SpeakersListComponent.InternalAction.LoadSpeakersSuccess -> state.copy(
                isLoading = false,
                isError = false,
                errorMessage = "",
                allSpeakers = action.speakers,
                speakers = action.speakers.map { SpeakerWithHighlights(it) }
            )

            is SpeakersListComponent.InternalAction.LoadSpeakersFailed -> state.copy(
                isLoading = false,
                isError = true,
                // TODO: Replace hardcoded string.
                errorMessage = action.error.message ?: "Unknown error"
            )

            is SpeakersListComponent.UiAction.SearchIconClicked -> {
                if (!state.isLoading && !state.isError) {
                    state.copy(
                        searchState = MainHeaderContainerState.Search,
                        searchText = ""
                    )
                } else {
                    state
                }
            }

            is SpeakersListComponent.UiAction.SearchValueChanged -> state.copy(
                searchText = action.newSearchValue
            )

            is SpeakersListComponent.InternalAction.SearchedSpeakers -> state.copy(
                speakers = action.speakers
            )

            is SpeakersListComponent.UiAction.CloseSearchClicked -> state.copy(
                searchState = MainHeaderContainerState.Title,
                searchText = "",
                speakers = state.allSpeakers.map { SpeakerWithHighlights(it) }
            )

            is SpeakersListComponent.InternalAction.LoadSpeakers,
            is SpeakersListComponent.UiAction.RetryToLoadSpeakers -> state
        }
    }
}
