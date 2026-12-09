package io.kotelliada.kotlinconf.appinitialization

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.essenty.instancekeeper.InstanceKeeper
import com.arkivanov.essenty.instancekeeper.getOrCreate
import com.arkivanov.essenty.lifecycle.Lifecycle
import io.kotelliada.kotlinconf.ConferenceService
import io.kotelliada.kotlinconf.di.AppGraph
import io.kotelliada.mvi.Reducer
import io.kotelliada.mvi.Store
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainCoroutineDispatcher
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DefaultAppInitializationComponent(
    componentContext: ComponentContext,
    appConfigLoaded: (Int, Boolean) -> Unit,
    private val appGraph: AppGraph
) : ComponentContext by componentContext, AppInitializationComponent {

    private val retainedLogic = instanceKeeper.getOrCreate {
        RetainedLogic(
            mainDispatcher = appGraph.mainDispatcher,
            conferenceService = appGraph.conferenceService
        )
    }

    init {
        lifecycle.subscribe(object: Lifecycle.Callbacks {
            private var effectsJob: Job? = null

            override fun onStart() {
                super.onStart()
                effectsJob = retainedLogic.coroutineScope.launch {
                    retainedLogic.store.effects
                        .collect { effect ->
                            handleEffect(effect)
                        }
                }
            }

            override fun onStop() {
                super.onStop()
                effectsJob?.cancel()
                effectsJob = null
            }

            private fun handleEffect(effect: AppInitializationComponent.Effect) {
                when (effect) {
                    is AppInitializationComponent.Effect.AppConfigLoaded -> appConfigLoaded(
                        effect.currentYear,
                        effect.isOnboardingComplete
                    )
                }
            }
        })
    }

    override val uiState: StateFlow<UiState> = retainedLogic.store.state

    override fun onRetryClicked() {
        val action = AppInitializationComponent.UiAction.RetryToLoadAppConfig()
        retainedLogic.store.acceptAction(action)
    }
}

private class RetainedLogic(
    mainDispatcher: MainCoroutineDispatcher,
    conferenceService: ConferenceService
) : InstanceKeeper.Instance {

    val coroutineScope = CoroutineScope(mainDispatcher.immediate + SupervisorJob())

    val store = Store(
        reducer = AppInitializationReducer(),
        middlewares = listOf(LoadAppConfigMiddleware(conferenceService = conferenceService)),
        coroutineScope = coroutineScope,
        mainDispatcher = mainDispatcher,
        initialState = UiState()
    )

    init {
        store.acceptAction(AppInitializationComponent.InternalAction.LoadAppConfig())
    }

    override fun onDestroy() {
        super.onDestroy()
        coroutineScope.cancel()
    }
}

private class AppInitializationReducer : Reducer<UiState, AppInitializationComponent.Action> {

    override fun reduce(
        state: UiState,
        action: AppInitializationComponent.Action
    ): UiState = when (action) {
        is AppInitializationComponent.InternalAction.LoadAppConfig,
        is AppInitializationComponent.UiAction.RetryToLoadAppConfig -> state.copy(isLoading = true)

        // TODO: Remove hardcoded error string.
        is AppInitializationComponent.InternalAction.AppConfigLoadingFailed -> state.copy(
            isLoading = false,
            isError = true,
            errorMessage = action.appError.message ?: "Unknown error"
        )

        is AppInitializationComponent.InternalAction.AppConfigSuccessfullyLoaded -> state
    }
}
