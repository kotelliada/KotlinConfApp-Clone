package io.kotelliada.kotlinconf.home

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.value.Value
import io.kotelliada.kotlinconf.di.AppGraph
import io.kotelliada.kotlinconf.speakers.DefaultSpeakersComponent
import io.kotelliada.kotlinconf.speakers.SpeakersComponent
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

class DefaultHomeComponent(
    componentContext: ComponentContext,
    launchOnboarding: () -> Unit,
    private val appGraph: AppGraph,
) : HomeComponent, ComponentContext by componentContext {

    private val logger = appGraph.globalLogger.withTag("HomeComponent")

    init {
        appGraph.appCoroutineScope.launch(appGraph.mainDispatcher.immediate) {
            val isOnboardingComplete = appGraph.conferenceService.isOnboardingComplete()
            logger.d { "Is onboarding complete: $isOnboardingComplete" }
            if (!isOnboardingComplete) {
                launchOnboarding()
            }
        }
    }

    private val navigation = StackNavigation<Config>()

    override val childStack: Value<ChildStack<*, HomeComponent.Child>>
        get() = childStack(
            source = navigation,
            serializer = Config.serializer(),
            initialConfiguration = Config.Speakers,
            handleBackButton = true,
            childFactory = ::createChild
        )

    private fun createChild(
        config: Config,
        componentContext: ComponentContext
    ): HomeComponent.Child {
        return when (config) {
            is Config.Speakers -> HomeComponent.Child.Speakers(
                createSpeakersComponent(componentContext)
            )
        }
    }

    private fun createSpeakersComponent(
        componentContext: ComponentContext
    ): SpeakersComponent {
        return DefaultSpeakersComponent(
            componentContext = componentContext,
            mainDispatcher = appGraph.mainDispatcher,
            defaultDispatcher = appGraph.defaultDispatcher,
            conferenceService = appGraph.conferenceService
        )
    }

    @Serializable
    private sealed class Config {
        @Serializable
        data object Speakers : Config()
    }
}
