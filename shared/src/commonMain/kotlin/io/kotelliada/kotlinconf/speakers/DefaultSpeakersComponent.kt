package io.kotelliada.kotlinconf.speakers

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.pushNew
import com.arkivanov.decompose.value.Value
import io.kotelliada.kotlinconf.ConferenceService
import io.kotelliada.kotlinconf.SpeakerId
import io.kotelliada.kotlinconf.speakers.details.DefaultSpeakerDetailsComponent
import io.kotelliada.kotlinconf.speakers.details.SpeakerDetailsComponent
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

            is Config.Details -> SpeakersComponent.Child.SpeakerDetails(
                createSpeakerDetailsComponent(
                    componentContext,
                    config.speakerId
                ),
            )
        }
    }

    private fun createSpeakersListComponent(
        componentContext: ComponentContext
    ): SpeakersListComponent {
        return DefaultSpeakersListComponent(
            componentContext = componentContext,
            mainDispatcher = mainDispatcher,
            defaultDispatcher = defaultDispatcher,
            conferenceService = conferenceService,
            onSpeakerClick = { speakerId: SpeakerId ->
                navigation.pushNew(Config.Details(speakerId))
            }
        )
    }

    private fun createSpeakerDetailsComponent(
        componentContext: ComponentContext,
        speakerId: SpeakerId
    ): SpeakerDetailsComponent {
        return DefaultSpeakerDetailsComponent(
            componentContext = componentContext,
            speakerId = speakerId,
            mainDispatcher = mainDispatcher,
            conferenceService = conferenceService,
            onBackClick = { navigation.pop() }
        )
    }

    @Serializable
    private sealed class Config {
        @Serializable
        data object List : Config()

        @Serializable
        data class Details(val speakerId: SpeakerId) : Config()
    }
}
