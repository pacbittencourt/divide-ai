package com.pacbittencourt.divideai.ui.screen

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.pacbittencourt.divideai.feature.editsplit.navigation.editSplitSection
import com.pacbittencourt.divideai.feature.editsplit.navigation.navigateToEditSplit
import com.pacbittencourt.divideai.feature.split.navigation.navigateToSplit
import com.pacbittencourt.divideai.feature.split.navigation.navigateToSplitPop
import com.pacbittencourt.divideai.feature.split.navigation.splitSection
import com.pacbittencourt.divideai.feature.splitlist.navigation.SplitListBaseRoute
import com.pacbittencourt.divideai.feature.splitlist.navigation.splitListSection

@Composable
fun AppNavigation() {
    val navController: NavHostController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = SplitListBaseRoute,
    ) {
        splitListSection(
            onNewSplitClick = { navController.navigateToEditSplit() },
            onItemClick = { navController.navigateToSplit(splitId = it) }
        )
        editSplitSection(
            navigateUp = { navController.navigateUp() },
            navigateToSplitDetails = { navController.navigateToSplitPop(splitId = it) }
        )
        splitSection()
    }
}
