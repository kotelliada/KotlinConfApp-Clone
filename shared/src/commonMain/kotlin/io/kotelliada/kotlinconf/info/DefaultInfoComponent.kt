package io.kotelliada.kotlinconf.info

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.value.Value
import kotlinx.serialization.Serializable

class DefaultInfoComponent(
    componentContext: ComponentContext
) : ComponentContext by componentContext, InfoComponent {

    private val navigation = StackNavigation<Config>()

    override val childStack: Value<ChildStack<*, InfoComponent.Child>> =
        childStack(
            source = navigation,
            serializer = Config.serializer(),
            initialConfiguration = Config.Main,
            handleBackButton = true,
            childFactory = ::createChild
        )

    private fun createChild(
        config: Config,
        componentContext: ComponentContext
    ): InfoComponent.Child {
        return when (config) {
            is Config.Main -> InfoComponent.Child.Main()
        }
    }

    @Serializable
    private sealed class Config {
        @Serializable
        data object Main : Config()
    }
}
