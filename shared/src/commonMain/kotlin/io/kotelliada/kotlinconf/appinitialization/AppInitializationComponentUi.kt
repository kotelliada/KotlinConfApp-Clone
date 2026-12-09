package io.kotelliada.kotlinconf.appinitialization

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.kotelliada.kotlinconf.ui.components.NormalErrorWithLoading
import io.kotelliada.kotlinconf.ui.theme.PreviewHelper
import kotlinconfclone.shared.generated.resources.Res
import kotlinconfclone.shared.generated.resources.loading_app_config
import org.jetbrains.compose.resources.stringResource

@Composable
fun AppInitializationComponentUi(
    component: AppInitializationComponent,
    modifier: Modifier = Modifier
) {
    val uiState by component.uiState.collectAsStateWithLifecycle()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        NormalErrorWithLoading(
            errorMessage = uiState.errorMessage,
            isLoading = uiState.isLoading,
            loadingText = stringResource(Res.string.loading_app_config),
            onRetry = { component.onRetryClicked() }
        )
    }
}

private class UiStateProvider : PreviewParameterProvider<UiState> {

    override val values: Sequence<UiState> = sequenceOf(
        UiState(isLoading = true),
        UiState(isError = true, errorMessage = "Network error")
    )

    override fun getDisplayName(index: Int): String? = when (index) {
        0 -> "Loading"
        1 -> "Error"
        else -> super.getDisplayName(index)
    }
}

@PreviewLightDark
@Composable
private fun AppInitializationComponentUiPreview(
    @PreviewParameter(UiStateProvider::class) uiState: UiState
) {
    PreviewHelper(paddingEnabled = false) {
        AppInitializationComponentUi(component = PreviewAppInitializationComponent(uiState))
    }
}
