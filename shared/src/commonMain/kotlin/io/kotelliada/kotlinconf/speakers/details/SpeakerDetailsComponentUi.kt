package io.kotelliada.kotlinconf.speakers.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.kotelliada.kotlinconf.Speaker
import io.kotelliada.kotlinconf.SpeakerId
import io.kotelliada.kotlinconf.ui.components.HorizontalDivider
import io.kotelliada.kotlinconf.ui.components.MainHeaderTitleBar
import io.kotelliada.kotlinconf.ui.components.NormalErrorWithLoading
import io.kotelliada.kotlinconf.ui.components.SpeakerAvatar
import io.kotelliada.kotlinconf.ui.components.Text
import io.kotelliada.kotlinconf.ui.components.TopMenuButton
import io.kotelliada.kotlinconf.ui.generated.resources.UiRes
import io.kotelliada.kotlinconf.ui.generated.resources.arrow_left_24
import io.kotelliada.kotlinconf.ui.theme.KotlinConfTheme
import io.kotelliada.kotlinconf.ui.theme.PreviewHelper
import kotlinconfclone.shared.generated.resources.Res
import kotlinconfclone.shared.generated.resources.main_header_back
import kotlinconfclone.shared.generated.resources.speaker_detail_title
import org.jetbrains.compose.resources.stringResource

// TODO: Implement adaptive layout for different window size classes.
@Composable
fun SpeakerDetailsComponentUi(
    component: SpeakerDetailsComponent,
    modifier: Modifier = Modifier
) {
    val uiState by component.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier.fillMaxSize()
            .background(color = KotlinConfTheme.colors.mainBackground)
    ) {
        MainHeaderTitleBar(
            title = stringResource(Res.string.speaker_detail_title),
            startContent = {
                TopMenuButton(
                    icon = UiRes.drawable.arrow_left_24,
                    contentDescription = stringResource(Res.string.main_header_back),
                    onClick = { component.onBackClicked() }
                )
            }
        )

        HorizontalDivider(thickness = 1.dp, color = KotlinConfTheme.colors.strokePale)

        if (uiState.isLoading || uiState.isError) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                NormalErrorWithLoading(
                    errorMessage = uiState.errorMessage,
                    isLoading = uiState.isLoading,
                    onRetry = { component.onRetryToLoadClicked() }
                )
            }
        } else {
            NameAndPosition(
                name = uiState.speaker!!.name,
                position = uiState.speaker!!.position,
                modifier = Modifier.padding(vertical = 24.dp)
            )

            PhotoAndDescription(
                photoUrl = uiState.speaker!!.photoUrl,
                description = uiState.speaker!!.description
            )

            // TODO: Add info about talks.
        }
    }
}

@Composable
private fun NameAndPosition(
    name: String,
    position: String,
    modifier: Modifier = Modifier
) {
    Column(modifier) {
        Text(
            text = name,
            style = KotlinConfTheme.typography.h2,
            color = KotlinConfTheme.colors.primaryText,
            selectable = true,
            modifier = Modifier.semantics { heading() }
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text = position,
            style = KotlinConfTheme.typography.text2,
            color = KotlinConfTheme.colors.secondaryText,
            selectable = true
        )
    }
}

@Composable
private fun PhotoAndDescription(
    photoUrl: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Column(modifier) {
        SpeakerAvatar(
            photoUrl = photoUrl,
            modifier = Modifier.widthIn(max = 300.dp)
                .aspectRatio(1F)
        )

        Spacer(Modifier.height(24.dp))

        Text(
            text = description,
            style = KotlinConfTheme.typography.text2,
            color = KotlinConfTheme.colors.longText,
            selectable = true
        )
    }
}

private class ComponentPreviewParameterProvider : PreviewParameterProvider<UiState> {

    override val values: Sequence<UiState> = sequenceOf(
        UiState(isLoading = true),
        UiState(isError = true, errorMessage = "Something went wrong"),
        UiState(speaker = Speaker(SpeakerId("1"), "Speaker 1", "Developer 1", "", ""))
    )

    override fun getDisplayName(index: Int): String? {
        return when (index) {
            0 -> "Loading"
            1 -> "Error"
            2 -> "Speaker"
            else -> super.getDisplayName(index)
        }
    }
}

@PreviewLightDark
@Composable
private fun SpeakersListComponentUiPreview(
    @PreviewParameter(ComponentPreviewParameterProvider::class) uiState: UiState
) {
    PreviewHelper(paddingEnabled = false) {
        SpeakerDetailsComponentUi(component = PreviewSpeakerDetailsComponent(uiState))
    }
}
