package io.kotelliada.kotlinconf.appinitialization

import io.kotelliada.kotlinconf.ConferenceService
import io.kotelliada.kotlinconf.utils.Result
import io.kotelliada.mvi.Middleware
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.mapLatest

@OptIn(ExperimentalCoroutinesApi::class)
class LoadAppConfigMiddleware(
    private val conferenceService: ConferenceService
) : Middleware<AppInitializationComponent.Action, UiState, AppInitializationComponent.Effect> {

    override fun bind(
        actions: Flow<AppInitializationComponent.Action>,
        state: StateFlow<UiState>,
        emitEffect: (AppInitializationComponent.Effect) -> Unit
    ): Flow<AppInitializationComponent.Action> {
        return actions
            .filter {
                it is AppInitializationComponent.InternalAction.LoadAppConfig ||
                        it is AppInitializationComponent.UiAction.RetryToLoadAppConfig
            }
            .mapLatest {
                val appConfigResult = conferenceService.fetchAppConfig()

                if (appConfigResult is Result.Success) {
                    val isOnboardingComplete = conferenceService.isOnboardingComplete()

                    emitEffect(AppInitializationComponent.Effect.AppConfigLoaded(
                        currentYear = appConfigResult.value.currentYear,
                        isOnboardingComplete = isOnboardingComplete
                    ))

                    AppInitializationComponent.InternalAction.AppConfigSuccessfullyLoaded(
                        appConfig = appConfigResult.value,
                        isOnboardingComplete = isOnboardingComplete
                    )
                } else {
                    val failedResult = appConfigResult as Result.Failure
                    AppInitializationComponent.InternalAction.AppConfigLoadingFailed(
                        failedResult.error
                    )
                }
            }
    }
}
