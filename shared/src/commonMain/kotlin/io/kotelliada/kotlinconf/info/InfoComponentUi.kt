package io.kotelliada.kotlinconf.info

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.arkivanov.decompose.extensions.compose.stack.Children
import io.kotelliada.kotlinconf.info.main.MainComponentUi
import io.kotelliada.kotlinconf.ui.theme.PreviewHelper

@Composable
fun InfoComponentUi(
    component: InfoComponent,
    modifier: Modifier = Modifier
) {
    Children(
        stack = component.childStack,
        modifier = modifier
    ) {
        when (val child = it.instance) {
            is InfoComponent.Child.Main -> MainComponentUi()
        }
    }
}

@PreviewLightDark
@Composable
private fun InfoComponentUiPreview() {
    PreviewHelper(paddingEnabled = false) {
        InfoComponentUi(PreviewInfoComponent())
    }
}
