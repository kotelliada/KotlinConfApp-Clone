package io.kotelliada.mvi

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface Middleware<Action, State, Effect> {
    fun bind(
        actions: Flow<Action>,
        state: StateFlow<State>,
        emitEffect: (Effect) -> Unit
    ): Flow<Action>
}
