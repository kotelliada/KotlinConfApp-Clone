package io.kotelliada.kotlinconf.speakers

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import io.kotelliada.kotlinconf.speakers.list.PreviewSpeakersListComponent
import io.kotelliada.kotlinconf.speakers.list.UiState

class PreviewSpeakersComponent : SpeakersComponent {

    override val childStack: Value<ChildStack<*, SpeakersComponent.Child>> =
        MutableValue(
            ChildStack(
                configuration = Unit,
                instance = SpeakersComponent.Child.SpeakersList(PreviewSpeakersListComponent(UiState()))
            )
        )
}
