package com.pacbittencourt.divideai.feature.split

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.pacbittencourt.divideai.feature.split.navigation.SplitDestinations
import com.pacbittencourt.divideai.people.navigation.PeopleBaseRoute
import com.pacbittencourt.divideai.people.navigation.peopleSection
import org.jetbrains.compose.resources.stringResource

@Composable
fun SplitScreen() {
    Content()
}

@Composable
internal fun Content() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = {
            NavigationBar {
                SplitDestinations.entries.forEach {
                    NavigationBarItem(
                        selected = false,
                        onClick = {},
                        icon = {
                            Icon(
                                imageVector = it.unselectedIcon,
                                contentDescription = null,
                            )
                        },
                        label = { Text(text = stringResource(it.iconText)) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            modifier = Modifier.padding(padding),
            navController = navController,
            startDestination = PeopleBaseRoute
        ) {
            peopleSection()
        }
    }
}
