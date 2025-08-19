package com.pacbittencourt.divideai.feature.split.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.toRoute
import com.pacbittencourt.divideai.feature.editsplit.navigation.EditSplitRoute
import com.pacbittencourt.divideai.feature.split.SplitScreen
import kotlinx.serialization.Serializable

@Serializable
data class SplitRoute(val id: Int = 0)

@Serializable
data object SplitBaseRoute

fun NavController.navigateToSplit(splitId: Int) = navigate(route = SplitRoute(splitId))

fun NavController.navigateToSplitPop(splitId: Int) = navigate(route = SplitRoute(splitId)) {
    popUpTo<EditSplitRoute> { inclusive = true }
}

fun NavGraphBuilder.splitSection() {
    navigation<SplitBaseRoute>(startDestination = SplitRoute()) {
        composable<SplitRoute> {
            val splitId = it.toRoute<SplitRoute>().id
            SplitScreen(splitId)
        }
    }
}
