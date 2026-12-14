package io.kotelliada.kotlinconf.info.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import io.kotelliada.kotlinconf.info.UiState
import io.kotelliada.kotlinconf.ui.components.HorizontalDivider
import io.kotelliada.kotlinconf.ui.components.MainHeaderTitleBar
import io.kotelliada.kotlinconf.ui.components.PageMenuItem
import io.kotelliada.kotlinconf.ui.components.SocialSquare
import io.kotelliada.kotlinconf.ui.generated.resources.UiRes
import io.kotelliada.kotlinconf.ui.generated.resources.arrow_up_right_24
import io.kotelliada.kotlinconf.ui.theme.KotlinConfTheme
import io.kotelliada.kotlinconf.ui.theme.PreviewHelper
import kotlinconfclone.shared.generated.resources.Res
import kotlinconfclone.shared.generated.resources.bluesky
import kotlinconfclone.shared.generated.resources.info_link_about_app
import kotlinconfclone.shared.generated.resources.info_link_about_conf
import kotlinconfclone.shared.generated.resources.info_link_code_of_conduct
import kotlinconfclone.shared.generated.resources.info_link_description_bluesky
import kotlinconfclone.shared.generated.resources.info_link_description_slack
import kotlinconfclone.shared.generated.resources.info_link_description_twitter
import kotlinconfclone.shared.generated.resources.info_link_how_to_find_venue
import kotlinconfclone.shared.generated.resources.info_link_partners
import kotlinconfclone.shared.generated.resources.info_link_settings
import kotlinconfclone.shared.generated.resources.info_title
import kotlinconfclone.shared.generated.resources.slack
import kotlinconfclone.shared.generated.resources.twitter
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource

@Composable
fun MainComponentUi(
    modifier: Modifier = Modifier
) {
    val uiState = UiState()
    val logoUrl = if (KotlinConfTheme.colors.isDark) {
        uiState.images.kotlinConfDark
    } else {
        uiState.images.kotlinConfLight
    }
    
    Column(modifier = modifier.fillMaxSize()) {
        MainHeaderTitleBar(title = stringResource(Res.string.info_title))

        HorizontalDivider(thickness = 1.dp, color = KotlinConfTheme.colors.strokePale)

        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AsyncImage(
                model = logoUrl,
                contentDescription = null,
                modifier = Modifier
                    .padding(24.dp)
                    .widthIn(max = 360.dp)
            )

            PageMenuItem(
                label = stringResource(Res.string.info_link_about_conf),
                onClick = {}
            )

            PageMenuItem(
                label = stringResource(Res.string.info_link_how_to_find_venue),
                onClick = {},
                drawableEnd = UiRes.drawable.arrow_up_right_24
            )

            PageMenuItem(
                label = stringResource(Res.string.info_link_about_app),
                onClick = {},
            )

            PageMenuItem(
                label = stringResource(Res.string.info_link_settings),
                onClick = {},
            )

            PageMenuItem(
                label = stringResource(Res.string.info_link_partners),
                onClick = {},
            )

            PageMenuItem(
                label = stringResource(Res.string.info_link_code_of_conduct),
                onClick = {},
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SocialSquare(
                    image = vectorResource(Res.drawable.twitter),
                    contentDescription = stringResource(Res.string.info_link_description_twitter),
                    onClick = {},
                    modifier = Modifier.weight(1F)
                )

                SocialSquare(
                    image = vectorResource(Res.drawable.slack),
                    contentDescription = stringResource(Res.string.info_link_description_slack),
                    onClick = {},
                    modifier = Modifier.weight(1F)
                )

                SocialSquare(
                    image = vectorResource(Res.drawable.bluesky),
                    contentDescription = stringResource(Res.string.info_link_description_bluesky),
                    onClick = {},
                    modifier = Modifier.weight(1F)
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun MainComponentUiPreview() {
    PreviewHelper(paddingEnabled = false) {
        MainComponentUi()
    }
}
