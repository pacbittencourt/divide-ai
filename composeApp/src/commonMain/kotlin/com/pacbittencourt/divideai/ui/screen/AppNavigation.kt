package com.pacbittencourt.divideai.ui.screen

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.pacbittencourt.divideai.feature.split.navigation.navigateToSplit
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
        splitListSection(navController::navigateToSplit)
        splitSection()
    }
}
