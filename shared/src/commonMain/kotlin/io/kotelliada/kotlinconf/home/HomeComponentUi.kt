package io.kotelliada.kotlinconf.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.arkivanov.decompose.extensions.compose.stack.Children
import io.kotelliada.kotlinconf.speakers.SpeakersComponentUi
import io.kotelliada.kotlinconf.ui.theme.PreviewHelper

@Composable
fun HomeComponentUi(
    component: HomeComponent,
    modifier: Modifier = Modifier
) {
    Children(
        stack = component.childStack,
        modifier = modifier
    ) {
        when (val child = it.instance) {
            is HomeComponent.Child.Speakers -> SpeakersComponentUi(component = child.component)
        }
    }
}

@PreviewLightDark
@Composable
private fun HomeComponentUiPreview() {
    PreviewHelper(paddingEnabled = false) {
        HomeComponentUi(component = PreviewHomeComponent())
    }
}
