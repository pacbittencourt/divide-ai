package com.pacbittencourt.divideai.feature.details.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.pacbittencourt.divideai.feature.details.DetailsScreen
import kotlinx.serialization.Serializable

@Serializable
data object DetailsRoute

@Serializable
data object DetailsBaseRoute

fun NavController.navigateToDetails(navOptions: NavOptions) = navigate(route = DetailsRoute, navOptions)

fun NavGraphBuilder.detailsSection(splitId: Int) {
    navigation<DetailsBaseRoute>(startDestination = DetailsRoute) {
        composable<DetailsRoute> {
            DetailsScreen()
        }
    }
}
