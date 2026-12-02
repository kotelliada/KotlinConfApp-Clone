package io.kotelliada.kotlinconf.speakers

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.extensions.compose.stack.Children
import io.kotelliada.kotlinconf.speakers.details.SpeakerDetailsComponentUi
import io.kotelliada.kotlinconf.speakers.list.SpeakersListComponentUi
import io.kotelliada.kotlinconf.ui.theme.KotlinConfTheme

@Composable
fun SpeakersComponentUi(
    component: SpeakersComponent,
    modifier: Modifier = Modifier
) {
    Children(
        stack = component.childStack,
        modifier = modifier.background(color = KotlinConfTheme.colors.mainBackground)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        when (val child = it.instance) {
            is SpeakersList -> SpeakersListComponentUi(component = child.component)

            is SpeakerDetails -> SpeakerDetailsComponentUi(component = child.component)
        }
    }
}
