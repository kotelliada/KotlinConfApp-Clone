package io.kotelliada.kotlinconf.ui.components

import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource

data class MainNavDestination<T>(
    val id: Int,
    val label: StringResource,
    val icon: DrawableResource,
    val iconSelected: DrawableResource = icon,
    val isSelected: (T) -> Boolean
)
