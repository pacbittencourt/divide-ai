package com.pacbittencourt.divideai.feature.split.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.rounded.People
import androidx.compose.ui.graphics.vector.ImageVector
import com.pacbittencourt.divideai.people.navigation.PeopleBaseRoute
import com.pacbittencourt.divideai.people.navigation.PeopleRoute
import divideai.feature.split.generated.resources.Res
import divideai.feature.split.generated.resources.menu_people
import org.jetbrains.compose.resources.StringResource
import kotlin.reflect.KClass

enum class SplitDestinations(
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val iconText: StringResource,
    val route: KClass<*>,
    val baseRoute: KClass<*> = route,
) {
    PEOPLE(
        selectedIcon = Icons.Rounded.People,
        unselectedIcon = Icons.Outlined.People,
        iconText = Res.string.menu_people,
        route = PeopleRoute::class,
        baseRoute = PeopleBaseRoute::class
    )
}