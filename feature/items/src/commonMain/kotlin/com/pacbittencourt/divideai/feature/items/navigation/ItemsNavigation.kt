package com.pacbittencourt.divideai.feature.items.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.pacbittencourt.divideai.feature.items.ItemsScreen
import kotlinx.serialization.Serializable

@Serializable
data object ItemsRoute

@Serializable
data object ItemsBaseRoute

fun NavController.navigateToItems(navOptions: NavOptions) = navigate(route = ItemsRoute, navOptions)

fun NavGraphBuilder.itemsSection(splitId: Int) {
    navigation<ItemsBaseRoute>(startDestination = ItemsRoute) {
        composable<ItemsRoute> {
            ItemsScreen(splitId)
        }
    }
}
