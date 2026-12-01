package io.kotelliada.kotlinconf.speakers

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.value.Value
import io.kotelliada.kotlinconf.ConferenceService
import io.kotelliada.kotlinconf.speakers.list.DefaultSpeakersListComponent
import io.kotelliada.kotlinconf.speakers.list.SpeakersListComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.MainCoroutineDispatcher
import kotlinx.serialization.Serializable

class DefaultSpeakersComponent(
    componentContext: ComponentContext,
    private val mainDispatcher: MainCoroutineDispatcher,
    private val defaultDispatcher: CoroutineDispatcher,
    private val conferenceService: ConferenceService
) : ComponentContext by componentContext, SpeakersComponent {

    private val navigation = StackNavigation<Config>()

    override val childStack: Value<ChildStack<*, SpeakersComponent.Child>> =
        childStack(
            source = navigation,
            serializer = Config.serializer(),
            initialConfiguration = Config.List,
            handleBackButton = true,
            childFactory = ::createChild
        )

    private fun createChild(
        config: Config,
        componentContext: ComponentContext
    ): SpeakersComponent.Child {
        return when (config) {
            is Config.List -> SpeakersComponent.Child.SpeakersList(
                createSpeakersListComponent(componentContext)
            )
            else -> throw NotImplementedError("")
        }
    }

    private fun createSpeakersListComponent(
        componentContext: ComponentContext
    ): SpeakersListComponent {
        return DefaultSpeakersListComponent(
            componentContext = componentContext,
            mainDispatcher = mainDispatcher,
            defaultDispatcher = defaultDispatcher,
            conferenceService = conferenceService
        )
    }

    @Serializable
    private sealed class Config {
        @Serializable
        data object List : Config()

        @Serializable
        data object Details : Config()
    }
}
