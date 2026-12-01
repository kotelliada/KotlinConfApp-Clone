package io.kotelliada.kotlinconf.speakers.list

import io.kotelliada.kotlinconf.utils.performSearch
import io.kotelliada.mvi.Middleware
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext

@OptIn(ExperimentalCoroutinesApi::class)
class SearchSpeakersMiddleware(
    private val defaultDispatcher: CoroutineDispatcher
) : Middleware<SpeakersListComponent.Action, UiState, SpeakersListComponent.Effect> {

    override fun bind(
        actions: Flow<SpeakersListComponent.Action>,
        state: StateFlow<UiState>,
        emitEffect: (SpeakersListComponent.Effect) -> Unit
    ): Flow<SpeakersListComponent.Action> {
        return actions
            .filter { action ->
                action is SpeakersListComponent.UiAction.SearchValueChanged ||
                        action is SpeakersListComponent.UiAction.CloseSearchClicked
            }
            .flatMapLatest { action ->
                when (action) {
                    is SpeakersListComponent.UiAction.SearchValueChanged -> flow {
                        val currentState = state.value
                        val speakers = currentState.allSpeakers
                        val searchText = action.newSearchValue

                        val searchResults = withContext(defaultDispatcher) {
                            speakers.performSearch(
                                searchText = searchText,
                                produceResult = { speaker, (nameMatches, titleMatches) ->
                                    SpeakerWithHighlights(speaker, nameMatches, titleMatches)
                                },
                                selectors = listOf({ it.name }, { it.position })
                            )
                        }

                        emit(SpeakersListComponent.InternalAction.SearchedSpeakers(searchResults))
                    }

                    // CloseSearchClicked: cancels the pending search. The reducer restores the full list.
                    else -> emptyFlow()
                }
            }
    }
}
