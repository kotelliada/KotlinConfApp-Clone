package io.kotelliada.kotlinconf.info

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value

class PreviewInfoComponent : InfoComponent {

    override val childStack: Value<ChildStack<*, InfoComponent.Child>> =
        MutableValue(
            ChildStack(
                configuration = Unit,
                instance = InfoComponent.Child.Main()
            )
        )
}
