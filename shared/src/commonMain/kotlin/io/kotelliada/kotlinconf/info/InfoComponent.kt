package io.kotelliada.kotlinconf.info

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value

interface InfoComponent {
    val childStack: Value<ChildStack<*, Child>>

    sealed class Child {
        class Main : Child()
    }
}
