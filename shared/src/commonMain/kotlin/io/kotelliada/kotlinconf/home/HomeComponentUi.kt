package io.kotelliada.kotlinconf.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import io.kotelliada.kotlinconf.info.InfoComponentUi
import io.kotelliada.kotlinconf.speakers.SpeakersComponentUi
import io.kotelliada.kotlinconf.ui.components.BottomNavigation
import io.kotelliada.kotlinconf.ui.components.Text
import io.kotelliada.kotlinconf.ui.components.bottomNavDestinations
import io.kotelliada.kotlinconf.ui.theme.PreviewHelper

@Composable
fun HomeComponentUi(
    component: HomeComponent,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Children(
            stack = component.childStack,
            modifier = Modifier.weight(1F)
        ) {
            when (val child = it.instance) {
                is HomeComponent.Child.Schedule -> {
                    ComingSoonScreen("Schedule")
                }

                is HomeComponent.Child.Speakers -> SpeakersComponentUi(component = child.component)

                is HomeComponent.Child.Kodee -> {
                    ComingSoonScreen("Kodee")
                }

                is HomeComponent.Child.Map -> {
                    ComingSoonScreen("Map")
                }

                is HomeComponent.Child.Info -> InfoComponentUi(component = child.component)
            }
        }

        val stack by component.childStack.subscribeAsState()
        val activeComponent = stack.active.instance

        BottomNavigation(
            activeComponent = activeComponent,
            destinations = bottomNavDestinations,
            onSelectDestination = { destination -> component.onBottomTabClicked(destination) }
        )
    }
}

@Composable
private fun ComingSoonScreen(
    screenName: String,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize()) {
        Text(
            text = "$screenName coming soon",
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@PreviewLightDark
@Composable
private fun HomeComponentUiPreview() {
    PreviewHelper(paddingEnabled = false) {
        HomeComponentUi(component = PreviewHomeComponent())
    }
}
