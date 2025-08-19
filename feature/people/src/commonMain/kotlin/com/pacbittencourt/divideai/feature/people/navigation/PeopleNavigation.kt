package com.pacbittencourt.divideai.feature.people.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.pacbittencourt.divideai.feature.people.PeopleScreen
import kotlinx.serialization.Serializable

@Serializable
data object PeopleRoute

@Serializable
data object PeopleBaseRoute

fun NavController.navigateToPeople(navOptions: NavOptions) = navigate(route = PeopleRoute, navOptions)

fun NavGraphBuilder.peopleSection(splitId: Int) {
    navigation<PeopleBaseRoute>(startDestination = PeopleRoute) {
        composable<PeopleRoute> {
            PeopleScreen(splitId)
        }
    }
}
