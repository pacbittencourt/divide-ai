package com.pacbittencourt.divideai.feature.split.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import br.com.pacbittencourt.divideai.feature.editsplit.navigation.EditSplitRoute
import com.pacbittencourt.divideai.feature.split.SplitScreen
import kotlinx.serialization.Serializable

@Serializable
data object SplitRoute

@Serializable
data object SplitBaseRoute

fun NavController.navigateToSplit() = navigate(route = SplitRoute)

fun NavController.navigateToSplitPop() = navigate(route = SplitRoute) {
    popUpTo<EditSplitRoute> { inclusive = true }
}

fun NavGraphBuilder.splitSection() {
    navigation<SplitBaseRoute>(startDestination = SplitRoute) {
        composable<SplitRoute> {
            SplitScreen()
        }
    }
}
