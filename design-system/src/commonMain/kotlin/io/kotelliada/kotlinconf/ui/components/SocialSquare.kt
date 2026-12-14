package io.kotelliada.kotlinconf.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import io.kotelliada.kotlinconf.ui.generated.resources.UiRes
import io.kotelliada.kotlinconf.ui.generated.resources.slack
import io.kotelliada.kotlinconf.ui.theme.KotlinConfTheme
import io.kotelliada.kotlinconf.ui.theme.PreviewHelper
import org.jetbrains.compose.resources.vectorResource

@Composable
fun SocialSquare(
    image: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Image(
        imageVector = image,
        contentDescription = contentDescription,
        modifier = modifier
            .clip(KotlinConfTheme.shapes.roundedCornerMd)
            .clickable(onClick = onClick)
            .background(KotlinConfTheme.colors.tileBackground)
            .padding(vertical = 32.dp)
            .size(64.dp),
        colorFilter = ColorFilter.tint(KotlinConfTheme.colors.primaryText)
    )
}

@PreviewLightDark
@Composable
private fun SocialSquarePreview() {
    PreviewHelper {
        SocialSquare(
            image = vectorResource(UiRes.drawable.slack),
            contentDescription = "Slack",
            onClick = {}
        )
    }
}
