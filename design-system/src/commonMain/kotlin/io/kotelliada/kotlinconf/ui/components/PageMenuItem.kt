package io.kotelliada.kotlinconf.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import io.kotelliada.kotlinconf.ui.generated.resources.UiRes
import io.kotelliada.kotlinconf.ui.generated.resources.arrow_right_24
import io.kotelliada.kotlinconf.ui.generated.resources.info_28
import io.kotelliada.kotlinconf.ui.theme.KotlinConfTheme
import io.kotelliada.kotlinconf.ui.theme.PreviewHelper
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun PageMenuItem(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    drawableStart: DrawableResource? = null,
    drawableEnd: DrawableResource = UiRes.drawable.arrow_right_24
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(KotlinConfTheme.shapes.roundedCornerMd)
            .clickable(onClick = onClick)
            .background(KotlinConfTheme.colors.tileBackground)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (drawableStart != null) {
            Image(
                painter = painterResource(drawableStart),
                modifier = Modifier
                    .padding(end = 8.dp)
                    .size(24.dp),
                contentDescription = null
            )
        }

        Text(text = label, style = KotlinConfTheme.typography.h3)

        Spacer(Modifier.weight(1F))

        Icon(
            modifier = Modifier.size(24.dp),
            painter = painterResource(drawableEnd),
            contentDescription = null,
            tint = KotlinConfTheme.colors.primaryText
        )
    }
}

@PreviewLightDark
@Composable
private fun PageMenuItemWithoutStartDrawablePreview() {
    PreviewHelper {
        PageMenuItem(
            label = "No start icon",
            onClick = {}
        )
    }
}

@PreviewLightDark
@Composable
private fun PageMenuItemWithStartDrawablePreview() {
    PreviewHelper {
        PageMenuItem(
            label = "With start icon",
            drawableStart = UiRes.drawable.info_28,
            onClick = {}
        )
    }
}
