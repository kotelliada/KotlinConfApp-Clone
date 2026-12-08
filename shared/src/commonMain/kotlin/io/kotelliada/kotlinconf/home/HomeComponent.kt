package io.kotelliada.kotlinconf.home

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value
import io.kotelliada.kotlinconf.info.InfoComponent
import io.kotelliada.kotlinconf.speakers.SpeakersComponent
import io.kotelliada.kotlinconf.ui.components.MainNavDestination

interface HomeComponent {

    val childStack: Value<ChildStack<*, Child>>

    fun onBottomTabClicked(destination: MainNavDestination<Child>)

    sealed class Child {
        class Schedule(): Child()

        class Speakers(val component: SpeakersComponent) : Child()

        class Kodee(): Child()

        class Map(): Child()

        class Info(val component: InfoComponent): Child()
    }
}
