package io.kotelliada.kotlinconf.root

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.replaceAll
import com.arkivanov.decompose.value.Value
import io.kotelliada.kotlinconf.appinitialization.AppInitializationComponent
import io.kotelliada.kotlinconf.appinitialization.DefaultAppInitializationComponent
import io.kotelliada.kotlinconf.di.AppGraph
import io.kotelliada.kotlinconf.home.DefaultHomeComponent
import io.kotelliada.kotlinconf.home.HomeComponent
import io.kotelliada.kotlinconf.onboarding.DefaultOnboardingComponent
import io.kotelliada.kotlinconf.onboarding.OnboardingComponent
import io.kotelliada.kotlinconf.utils.ComponentLifecycleLogger
import kotlinx.serialization.Serializable

class DefaultRootComponent(
    componentContext: ComponentContext,
    private val appGraph: AppGraph,
) : RootComponent, ComponentContext by componentContext {

    private val logger = appGraph.globalLogger.withTag("RootComponent")

    private val navigation = StackNavigation<Config>()

    override val childStack: Value<ChildStack<*, RootComponent.Child>> =
        childStack(
            source = navigation,
            serializer = Config.serializer(),
            initialConfiguration = Config.AppInitialization,
            handleBackButton = true,
            childFactory = ::createChild
        )

    init {
        val componentLifecycleLogger =
            ComponentLifecycleLogger("RootComponent") { message ->
                logger.d { message }
            }

        lifecycle.subscribe(componentLifecycleLogger)
    }

    private fun createChild(
        config: Config,
        componentContext: ComponentContext
    ): RootComponent.Child {
        return when (config) {
            is Home -> RootComponent.Child.Home(createHomeComponent(componentContext))

            is Onboarding -> RootComponent.Child.Onboarding(
                createOnboardingComponent(componentContext)
            )

            is Config.AppInitialization -> RootComponent.Child.AppInitialization(
                createAppInitializationComponent(componentContext)
            )
        }
    }

    private fun createHomeComponent(componentContext: ComponentContext): HomeComponent {
        return DefaultHomeComponent(
            componentContext = componentContext,
            appGraph = appGraph
        )
    }

    private fun createOnboardingComponent(
        componentContext: ComponentContext
    ): OnboardingComponent {
        return DefaultOnboardingComponent(
            componentContext = componentContext,
            conferenceService = appGraph.conferenceService,
            mainDispatcher = appGraph.mainDispatcher,
            defaultDispatcher = appGraph.defaultDispatcher,
            globalLogger = appGraph.globalLogger,
            onOnboardingCompleted = {
                logger.d { "Requested to complete onboarding from OnboardingComponent" }
                navigation.replaceAll(Config.Home)
            }
        )
    }

    private fun createAppInitializationComponent(
        componentContext: ComponentContext
    ): AppInitializationComponent {
        return DefaultAppInitializationComponent(
            componentContext = componentContext,
            appGraph = appGraph,
            appConfigLoaded = { currentYear, isOnboardingComplete ->
                if (isOnboardingComplete) {
                    navigation.replaceAll(Config.Home)
                } else {
                    navigation.replaceAll(Config.Onboarding)
                }
            }
        )
    }

    @Serializable
    private sealed class Config {
        @Serializable
        data object Home : Config()

        @Serializable
        data object Onboarding : Config()

        @Serializable
        data object AppInitialization : Config()
    }
}
