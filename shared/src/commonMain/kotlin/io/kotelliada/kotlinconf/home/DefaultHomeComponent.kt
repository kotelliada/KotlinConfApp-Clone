package io.kotelliada.kotlinconf.home

import co.touchlab.kermit.Logger
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.bringToFront
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.value.Value
import io.kotelliada.kotlinconf.YearlyService
import io.kotelliada.kotlinconf.info.DefaultInfoComponent
import io.kotelliada.kotlinconf.info.InfoComponent
import io.kotelliada.kotlinconf.speakers.DefaultSpeakersComponent
import io.kotelliada.kotlinconf.speakers.SpeakersComponent
import io.kotelliada.kotlinconf.ui.components.MainNavDestination
import io.kotelliada.kotlinconf.ui.components.idInfo
import io.kotelliada.kotlinconf.ui.components.idKodee
import io.kotelliada.kotlinconf.ui.components.idMap
import io.kotelliada.kotlinconf.ui.components.idSchedule
import io.kotelliada.kotlinconf.ui.components.idSpeakers
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.MainCoroutineDispatcher
import kotlinx.serialization.Serializable

class DefaultHomeComponent(
    componentContext: ComponentContext,
    globalLogger: Logger,
    private val mainDispatcher: MainCoroutineDispatcher,
    private val defaultDispatcher: CoroutineDispatcher,
    private val yearlyService: YearlyService
) : HomeComponent, ComponentContext by componentContext {

    private val logger = globalLogger.withTag("HomeComponent")

    private val navigation = StackNavigation<Config>()

    override val childStack: Value<ChildStack<*, HomeComponent.Child>> =
        childStack(
            source = navigation,
            serializer = Config.serializer(),
            initialConfiguration = Config.Speakers,
            handleBackButton = true,
            childFactory = ::createChild
        )

    override fun onBottomTabClicked(destination: MainNavDestination<HomeComponent.Child>) {
        val config = when (destination.id) {
            idSchedule -> Config.Schedule
            idSpeakers -> Config.Speakers
            idKodee -> Config.Kodee
            idMap -> Config.Map
            idInfo -> Config.Info
            else -> throw IllegalArgumentException("Unknown destination id: ${destination.id}")
        }

        navigation.bringToFront(config)
    }

    private fun createChild(
        config: Config,
        componentContext: ComponentContext
    ): HomeComponent.Child {
        return when (config) {
            is Config.Speakers -> HomeComponent.Child.Speakers(
                createSpeakersComponent(componentContext)
            )

            is Config.Schedule -> HomeComponent.Child.Schedule()

            is Config.Kodee -> HomeComponent.Child.Kodee()

            is Config.Map -> HomeComponent.Child.Map()

            is Config.Info -> HomeComponent.Child.Info(
                createInfoComponent(componentContext)
            )
        }
    }

    private fun createSpeakersComponent(
        componentContext: ComponentContext
    ): SpeakersComponent {
        return DefaultSpeakersComponent(
            componentContext = componentContext,
            mainDispatcher = mainDispatcher,
            defaultDispatcher = defaultDispatcher,
            yearlyService = yearlyService
        )
    }

    private fun createInfoComponent(
        componentContext: ComponentContext
    ): InfoComponent {
        return DefaultInfoComponent(componentContext = componentContext)
    }

    @Serializable
    private sealed class Config {
        @Serializable
        data object Speakers : Config()

        @Serializable
        data object Schedule : Config()

        @Serializable
        data object Kodee : Config()

        @Serializable
        data object Map : Config()

        @Serializable
        data object Info : Config()
    }
}
