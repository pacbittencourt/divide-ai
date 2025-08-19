package com.pacbittencourt.divideai.feature.splitlist.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.pacbittencourt.divideai.feature.splitlist.SplitListScreen
import kotlinx.serialization.Serializable

@Serializable
data object SplitListRoute

@Serializable
data object SplitListBaseRoute

fun NavGraphBuilder.splitListSection(onNewSplitClick: () -> Unit, onItemClick: (Int) -> Unit) {
    navigation<SplitListBaseRoute>(startDestination = SplitListRoute) {
        composable<SplitListRoute> {
            SplitListScreen(onNewSplitClick, onItemClick)
        }
    }
}
