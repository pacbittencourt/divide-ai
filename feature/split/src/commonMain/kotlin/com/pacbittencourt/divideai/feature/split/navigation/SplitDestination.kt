package com.pacbittencourt.divideai.feature.split.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.automirrored.rounded.List
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.Receipt
import androidx.compose.material.icons.rounded.People
import androidx.compose.material.icons.rounded.Receipt
import androidx.compose.ui.graphics.vector.ImageVector
import br.com.pacbittencourt.divideai.feature.items.navigation.ItemsBaseRoute
import br.com.pacbittencourt.divideai.feature.items.navigation.ItemsRoute
import com.pacbittencourt.divideai.feature.details.navigation.DetailsBaseRoute
import com.pacbittencourt.divideai.feature.details.navigation.DetailsRoute
import com.pacbittencourt.divideai.feature.people.navigation.PeopleBaseRoute
import com.pacbittencourt.divideai.feature.people.navigation.PeopleRoute
import divideai.feature.split.generated.resources.Res
import divideai.feature.split.generated.resources.menu_details
import divideai.feature.split.generated.resources.menu_items
import divideai.feature.split.generated.resources.menu_people
import org.jetbrains.compose.resources.StringResource
import kotlin.reflect.KClass

enum class SplitDestination(
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val iconText: StringResource,
    val route: KClass<*>,
    val baseRoute: KClass<*> = route,
) {
    DETAILS(
        selectedIcon = Icons.Rounded.Receipt,
        unselectedIcon = Icons.Outlined.Receipt,
        iconText = Res.string.menu_details,
        route = DetailsRoute::class,
        baseRoute = DetailsBaseRoute::class,
    ),
    ITEMS(
        selectedIcon = Icons.AutoMirrored.Rounded.List,
        unselectedIcon = Icons.AutoMirrored.Outlined.List,
        iconText = Res.string.menu_items,
        route = ItemsRoute::class,
        baseRoute = ItemsBaseRoute::class,
    ),
    PEOPLE(
        selectedIcon = Icons.Rounded.People,
        unselectedIcon = Icons.Outlined.People,
        iconText = Res.string.menu_people,
        route = PeopleRoute::class,
        baseRoute = PeopleBaseRoute::class,
    ),
}
