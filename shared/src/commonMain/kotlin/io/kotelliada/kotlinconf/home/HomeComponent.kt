package io.kotelliada.kotlinconf.home

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value
import io.kotelliada.kotlinconf.speakers.SpeakersComponent

interface HomeComponent {

    val childStack: Value<ChildStack<*, Child>>

    sealed class Child {
        class Speakers(val component: SpeakersComponent) : Child()
    }
}
