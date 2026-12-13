package io.kotelliada.kotlinconf.root

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.replaceAll
import com.arkivanov.decompose.value.Value
import com.arkivanov.essenty.instancekeeper.InstanceKeeper
import com.arkivanov.essenty.instancekeeper.getOrCreate
import io.kotelliada.kotlinconf.appinitialization.AppInitializationComponent
import io.kotelliada.kotlinconf.appinitialization.DefaultAppInitializationComponent
import io.kotelliada.kotlinconf.di.AppGraph
import io.kotelliada.kotlinconf.di.YearlyGraph
import io.kotelliada.kotlinconf.home.DefaultHomeComponent
import io.kotelliada.kotlinconf.home.HomeComponent
import io.kotelliada.kotlinconf.onboarding.DefaultOnboardingComponent
import io.kotelliada.kotlinconf.onboarding.OnboardingComponent
import kotlinx.serialization.Serializable

class DefaultRootComponent(
    componentContext: ComponentContext,
    private val appGraph: AppGraph,
) : RootComponent, ComponentContext by componentContext {

    private val logger = appGraph.globalLogger.withTag("RootComponent")

    private var yearHolder: YearHolder? = stateKeeper.consume(
        key = "CURRENT_YEAR",
        strategy = YearHolder.serializer()
    )

    private val yearlyGraphHolder = instanceKeeper.getOrCreate { YearlyGraphHolder() }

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
        stateKeeper.register(key = "CURRENT_YEAR", strategy = YearHolder.serializer()) {
            logger.d { "Saving current year: ${yearHolder?.year ?: "null"}" }
            yearHolder // Called when it's time to save the state
        }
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
            globalLogger = appGraph.globalLogger,
            mainDispatcher = appGraph.mainDispatcher,
            defaultDispatcher = appGraph.defaultDispatcher,
            yearlyService = yearlyGraphHolder.getOrCreate(yearHolder, appGraph).yearlyService
        )
    }

    private fun createOnboardingComponent(
        componentContext: ComponentContext
    ): OnboardingComponent {
        return DefaultOnboardingComponent(
            componentContext = componentContext,
            conferenceService = appGraph.conferenceService,
            yearlyService = yearlyGraphHolder.getOrCreate(yearHolder, appGraph).yearlyService,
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
            mainDispatcher = appGraph.mainDispatcher,
            conferenceService = appGraph.conferenceService,
            appConfigLoaded = { currentYear, isOnboardingComplete ->
                yearHolder = YearHolder(currentYear)
                val yearlyGraph = appGraph.yearlyGraphFactory.createYearlyGraph(currentYear)
                yearlyGraphHolder.setYearlyGraph(yearlyGraph)

                logger.d { "A new YearlyGraph was created after app initialization: $currentYear" }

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

    @Serializable
    private class YearHolder(val year: Int)

    private class YearlyGraphHolder : InstanceKeeper.Instance {
        private var yearlyGraph: YearlyGraph? = null

        fun setYearlyGraph(yearlyGraph: YearlyGraph) {
            this.yearlyGraph = yearlyGraph
        }

        fun getOrCreate(yearHolder: YearHolder?, appGraph: AppGraph): YearlyGraph {
            if (yearlyGraph == null) {
                yearlyGraph = appGraph.yearlyGraphFactory.createYearlyGraph(yearHolder!!.year)
            }

            return yearlyGraph!!
        }
    }
}
