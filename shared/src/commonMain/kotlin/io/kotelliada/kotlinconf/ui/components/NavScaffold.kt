package io.kotelliada.kotlinconf.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.kotelliada.kotlinconf.home.HomeComponent
import io.kotelliada.kotlinconf.ui.generated.resources.UiRes
import io.kotelliada.kotlinconf.ui.generated.resources.award_28
import io.kotelliada.kotlinconf.ui.generated.resources.award_28_fill
import io.kotelliada.kotlinconf.ui.generated.resources.clock_28
import io.kotelliada.kotlinconf.ui.generated.resources.clock_28_fill
import io.kotelliada.kotlinconf.ui.generated.resources.info_28
import io.kotelliada.kotlinconf.ui.generated.resources.info_28_fill
import io.kotelliada.kotlinconf.ui.generated.resources.location_28
import io.kotelliada.kotlinconf.ui.generated.resources.location_28_fill
import io.kotelliada.kotlinconf.ui.generated.resources.team_28
import io.kotelliada.kotlinconf.ui.generated.resources.team_28_fill
import io.kotelliada.kotlinconf.ui.theme.KotlinConfTheme
import kotlinconfclone.shared.generated.resources.Res
import kotlinconfclone.shared.generated.resources.nav_destination_golden_kodee
import kotlinconfclone.shared.generated.resources.nav_destination_info
import kotlinconfclone.shared.generated.resources.nav_destination_map
import kotlinconfclone.shared.generated.resources.nav_destination_schedule
import kotlinconfclone.shared.generated.resources.nav_destination_speakers

val idSchedule = 1
val idSpeakers = 2
val idKodee = 3
val idMap = 4
val idInfo = 5

val bottomNavDestinations = listOf<MainNavDestination<HomeComponent.Child>>(
    MainNavDestination(
        id = idSchedule,
        label = Res.string.nav_destination_schedule,
        icon = UiRes.drawable.clock_28,
        iconSelected = UiRes.drawable.clock_28_fill,
        isSelected = { child -> child is HomeComponent.Child.Schedule }
    ),
    MainNavDestination(
        id = idSpeakers,
        label = Res.string.nav_destination_speakers,
        icon = UiRes.drawable.team_28,
        iconSelected = UiRes.drawable.team_28_fill,
        isSelected = { child -> child is HomeComponent.Child.Speakers }
    ),
    MainNavDestination(
        id = idKodee,
        label = Res.string.nav_destination_golden_kodee,
        icon = UiRes.drawable.award_28,
        iconSelected = UiRes.drawable.award_28_fill,
        isSelected = { child -> child is HomeComponent.Child.Kodee }
    ),
    MainNavDestination(
        id = idMap,
        label = Res.string.nav_destination_map,
        icon = UiRes.drawable.location_28,
        iconSelected = UiRes.drawable.location_28_fill,
        isSelected = { child -> child is HomeComponent.Child.Map }
    ),
    MainNavDestination(
        id = idInfo,
        label = Res.string.nav_destination_info,
        icon = UiRes.drawable.info_28,
        iconSelected = UiRes.drawable.info_28_fill,
        isSelected = { child -> child is HomeComponent.Child.Info }
    ),
)

@Composable
fun BottomNavigation(
    activeComponent: HomeComponent.Child,
    destinations: List<MainNavDestination<HomeComponent.Child>>,
    onSelectDestination: (MainNavDestination<HomeComponent.Child>) -> Unit,
    modifier: Modifier = Modifier
) {
    val currentDestination = destinations.first { it.isSelected(activeComponent) }

    Column(modifier = modifier) {
        HorizontalDivider(thickness = 1.dp, color = KotlinConfTheme.colors.strokePale)

        MainNavigationBar(
            currentDestination = currentDestination,
            destinations = destinations,
            onSelect = onSelectDestination
        )
    }
}
