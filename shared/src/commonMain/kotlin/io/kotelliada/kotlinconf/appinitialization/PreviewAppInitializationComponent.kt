package io.kotelliada.kotlinconf.appinitialization

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PreviewAppInitializationComponent(initialState: UiState) : AppInitializationComponent {

    override val uiState: StateFlow<UiState> = MutableStateFlow(initialState)

    override fun onRetryClicked() {
    }
}
