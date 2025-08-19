package com.pacbittencourt.divideai.feature.split

import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navOptions
import com.pacbittencourt.divideai.feature.details.navigation.DetailsBaseRoute
import com.pacbittencourt.divideai.feature.details.navigation.detailsSection
import com.pacbittencourt.divideai.feature.details.navigation.navigateToDetails
import com.pacbittencourt.divideai.feature.items.navigation.itemsSection
import com.pacbittencourt.divideai.feature.items.navigation.navigateToItems
import com.pacbittencourt.divideai.feature.people.navigation.navigateToPeople
import com.pacbittencourt.divideai.feature.people.navigation.peopleSection
import com.pacbittencourt.divideai.feature.split.navigation.SplitDestination
import org.jetbrains.compose.resources.stringResource
import kotlin.reflect.KClass

@Composable
fun SplitScreen(splitId: Int) {
    Content(splitId)
}

@Composable
internal fun Content(splitId: Int) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    Scaffold(
        modifier = Modifier.imePadding(),
        bottomBar = {
            NavigationBar {
                SplitDestination.entries.forEach {
                    val selected = currentDestination.isRouteInHierarchy(it.baseRoute)
                    NavigationBarItem(
                        selected = selected,
                        onClick = { navigateToBottomDestination(navController, it) },
                        icon = {
                            Icon(
                                imageVector = it.unselectedIcon,
                                contentDescription = null,
                            )
                        },
                        label = { Text(text = stringResource(it.iconText)) },
                    )
                }
            }
        },
    ) { padding ->
        NavHost(
            modifier = Modifier.padding(padding),
            navController = navController,
            startDestination = DetailsBaseRoute,
        ) {
            detailsSection(splitId)
            peopleSection(splitId)
            itemsSection(splitId)
        }
    }
}

private fun NavDestination?.isRouteInHierarchy(route: KClass<*>): Boolean =
    this?.hierarchy?.any { it.hasRoute(route) } == true

fun navigateToBottomDestination(
    navController: NavController,
    destination: SplitDestination,
) {
    val topLevelNavOptions =
        navOptions {
            // Pop up to the start destination of the graph to
            // avoid building up a large stack of destinations
            // on the back stack as users select items
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            // Avoid multiple copies of the same destination when
            // reselect the same item
            launchSingleTop = true
            // Restore state when reselect a previously selected item
            restoreState = true
        }

    when (destination) {
        SplitDestination.DETAILS -> navController.navigateToDetails(topLevelNavOptions)
        SplitDestination.PEOPLE -> navController.navigateToPeople(topLevelNavOptions)
        SplitDestination.ITEMS -> navController.navigateToItems(topLevelNavOptions)
    }
}
