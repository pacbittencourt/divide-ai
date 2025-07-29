package com.pacbittencourt.divideai.feature.people

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import divideai.feature.people.generated.resources.Res
import divideai.feature.people.generated.resources.bt_add_people
import org.jetbrains.compose.resources.stringResource

@Composable
fun PeopleScreen(onNewPersonClick: () -> Unit) {
    Content(onNewPersonClick)
}

@Composable
internal fun Content(onNewPersonClick: () -> Unit = {}) {
    Scaffold {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(modifier = Modifier.weight(1f).fillMaxWidth()) {
            }
            Button(
                modifier = Modifier.padding(8.dp),
                shape = ShapeDefaults.Small,
                onClick = onNewPersonClick,
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                )
                Text(
                    modifier = Modifier.padding(start = 8.dp),
                    text = stringResource(Res.string.bt_add_people),
                )
            }
        }
    }
}
