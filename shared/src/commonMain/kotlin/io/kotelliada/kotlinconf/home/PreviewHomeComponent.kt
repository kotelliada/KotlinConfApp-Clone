package io.kotelliada.kotlinconf.home

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import io.kotelliada.kotlinconf.speakers.PreviewSpeakersComponent

class PreviewHomeComponent : HomeComponent {

    override val childStack: Value<ChildStack<*, HomeComponent.Child>> =
        MutableValue(
            ChildStack(
                configuration = Unit,
                instance = HomeComponent.Child.Speakers(PreviewSpeakersComponent())
            )
        )
}
