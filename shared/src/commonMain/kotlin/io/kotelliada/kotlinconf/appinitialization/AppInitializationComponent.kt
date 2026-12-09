package io.kotelliada.kotlinconf.appinitialization

import io.kotelliada.kotlinconf.AppConfig
import io.kotelliada.kotlinconf.utils.AppError
import kotlinx.coroutines.flow.StateFlow

interface AppInitializationComponent {
    val uiState: StateFlow<UiState>

    fun onRetryClicked()

    sealed interface Action

    sealed interface UiAction : Action {
        class RetryToLoadAppConfig : UiAction
    }

    sealed interface InternalAction : Action {
        class LoadAppConfig : InternalAction

        class AppConfigSuccessfullyLoaded(
            val appConfig: AppConfig,
            val isOnboardingComplete: Boolean
        ) : InternalAction

        class AppConfigLoadingFailed(val appError: AppError) : InternalAction
    }

    sealed interface Effect {
        class AppConfigLoaded(
            val currentYear: Int,
            val isOnboardingComplete: Boolean
        ) : Effect
    }
}
