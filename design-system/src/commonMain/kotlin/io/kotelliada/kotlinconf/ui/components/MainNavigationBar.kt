package io.kotelliada.kotlinconf.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import io.kotelliada.kotlinconf.ui.generated.resources.UiRes
import io.kotelliada.kotlinconf.ui.generated.resources.clock_28
import io.kotelliada.kotlinconf.ui.generated.resources.clock_28_fill
import io.kotelliada.kotlinconf.ui.theme.KotlinConfTheme
import io.kotelliada.kotlinconf.ui.theme.PreviewHelper
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun MainNavigationButton(
    iconResource: DrawableResource,
    iconFilledResource: DrawableResource,
    contentDescription: String?,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val iconColor by animateColorAsState(
        targetValue = if (selected) {
            KotlinConfTheme.colors.primaryText
        } else {
            KotlinConfTheme.colors.secondaryText
        }
    )

    Icon(
        modifier = modifier
            .clip(KotlinConfTheme.shapes.roundedCornerMd)
            .selectable(
                selected = selected,
                enabled = true,
                role = Role.Tab,
                onClick = onClick
            )
            .padding(10.dp)
            .size(28.dp),
        painter = painterResource(if (selected) iconFilledResource else iconResource),
        contentDescription = contentDescription,
        tint = iconColor
    )
}

@Composable
fun <T> MainNavigationBar(
    currentDestination: MainNavDestination<T>,
    destinations: List<MainNavDestination<T>>,
    onSelect: (MainNavDestination<T>) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
    ) {
        destinations.forEach { destination ->
            MainNavigationButton(
                iconResource = destination.icon,
                iconFilledResource = destination.iconSelected,
                contentDescription = stringResource(destination.label),
                selected = destination == currentDestination,
                onClick = { onSelect(destination) },
                modifier = Modifier
                    .widthIn(max = 150.dp)
                    .fillMaxWidth()
                    .weight(1F, fill = false)
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun MainNavigationButtonPreview() {
    PreviewHelper {
        MainNavigationButton(
            iconResource = UiRes.drawable.clock_28,
            iconFilledResource = UiRes.drawable.clock_28_fill,
            contentDescription = null,
            selected = false,
            onClick = {}
        )
    }
}

@PreviewLightDark
@Composable
private fun MainNavigationBarPreview() {
    PreviewHelper(paddingEnabled = false) {
        var currentDestination by remember { mutableStateOf(previewBottomNavDestinations[0]) }

        MainNavigationBar(
            currentDestination = currentDestination,
            destinations = previewBottomNavDestinations,
            onSelect = { currentDestination = it },
        )
    }
}
