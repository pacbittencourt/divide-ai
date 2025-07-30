package br.com.pacbittencourt.divideai.feature.editsplit.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import br.com.pacbittencourt.divideai.feature.editsplit.EditSplitScreen
import kotlinx.serialization.Serializable

@Serializable
data object EditSplitRoute

@Serializable
data object EditSplitBaseRoute

fun NavController.navigateToEditSplit() = navigate(route = EditSplitRoute)

fun NavGraphBuilder.editSplitSection() {
    navigation<EditSplitBaseRoute>(startDestination = EditSplitRoute) {
        composable<EditSplitRoute> {
            EditSplitScreen()
        }
    }
}
