package io.kotelliada.kotlinconf.speakers.list

import io.kotelliada.kotlinconf.utils.performSearch
import io.kotelliada.mvi.Middleware
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

@OptIn(ExperimentalCoroutinesApi::class)
class SearchSpeakersMiddleware : Middleware<SpeakersListComponent.Action, UiState, SpeakersListComponent.Effect> {

    override fun bind(
        actions: Flow<SpeakersListComponent.Action>,
        state: StateFlow<UiState>,
        emitEffect: (SpeakersListComponent.Effect) -> Unit
    ): Flow<SpeakersListComponent.Action> {
        return actions
            .filter { action -> action is SpeakersListComponent.UiAction.SearchValueChanged }
            .map { action -> (action as SpeakersListComponent.UiAction.SearchValueChanged).newSearchValue }
            .flatMapLatest { searchText ->
                flow {
                    val currentState = state.value

                    val searchResults = currentState.allSpeakers.performSearch(
                        searchText = searchText,
                        produceResult = { speaker, (nameMatches, titleMatches) ->
                            SpeakerWithHighlights(speaker, nameMatches, titleMatches)
                        },
                        selectors = listOf({ it.name }, { it.position })
                    )

                    emit(SpeakersListComponent.InternalAction.SearchedSpeakers(searchResults))
                }
            }
    }
}
