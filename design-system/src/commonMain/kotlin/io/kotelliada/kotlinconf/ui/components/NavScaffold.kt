package io.kotelliada.kotlinconf.ui.components

import io.kotelliada.kotlinconf.ui.generated.resources.UiRes
import io.kotelliada.kotlinconf.ui.generated.resources.award_28
import io.kotelliada.kotlinconf.ui.generated.resources.award_28_fill
import io.kotelliada.kotlinconf.ui.generated.resources.clock_28
import io.kotelliada.kotlinconf.ui.generated.resources.clock_28_fill
import io.kotelliada.kotlinconf.ui.generated.resources.info_28
import io.kotelliada.kotlinconf.ui.generated.resources.info_28_fill
import io.kotelliada.kotlinconf.ui.generated.resources.location_28
import io.kotelliada.kotlinconf.ui.generated.resources.location_28_fill
import io.kotelliada.kotlinconf.ui.generated.resources.now
import io.kotelliada.kotlinconf.ui.generated.resources.team_28
import io.kotelliada.kotlinconf.ui.generated.resources.team_28_fill

internal val idSchedule = 1
internal val idSpeakers = 2
internal val idKodee = 3
internal val idMap = 4
internal val idInfo = 5

internal val previewBottomNavDestinations = listOf<MainNavDestination<Unit>>(
    MainNavDestination(
        id = idSchedule,
        label = UiRes.string.now,
        icon = UiRes.drawable.clock_28,
        iconSelected = UiRes.drawable.clock_28_fill,
        isSelected = { false }
    ),
    MainNavDestination(
        id = idSpeakers,
        label = UiRes.string.now,
        icon = UiRes.drawable.team_28,
        iconSelected = UiRes.drawable.team_28_fill,
        isSelected = { false }
    ),
    MainNavDestination(
        id = idKodee,
        label = UiRes.string.now,
        icon = UiRes.drawable.award_28,
        iconSelected = UiRes.drawable.award_28_fill,
        isSelected = { false }
    ),
    MainNavDestination(
        id = idMap,
        label = UiRes.string.now,
        icon = UiRes.drawable.location_28,
        iconSelected = UiRes.drawable.location_28_fill,
        isSelected = { false }
    ),
    MainNavDestination(
        id = idInfo,
        label = UiRes.string.now,
        icon = UiRes.drawable.info_28,
        iconSelected = UiRes.drawable.info_28_fill,
        isSelected = { false }
    ),
)
