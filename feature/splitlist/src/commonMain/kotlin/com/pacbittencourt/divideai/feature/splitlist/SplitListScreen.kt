package com.pacbittencourt.divideai.feature.splitlist

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import divideai.feature.splitlist.generated.resources.Res
import divideai.feature.splitlist.generated.resources.bt_new_split
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SplitListScreen(
    onNewSplitClick: () -> Unit,
    onItemClick: (Int) -> Unit,
    viewModel: SplitListViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Content(onNewSplitClick, onItemClick, state)
}

@Composable
internal fun Content(
    onNewSplitClick: () -> Unit = {},
    onItemClick: (Int) -> Unit,
    state: SplitListUiState
) {
    Scaffold {
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(it)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
        ) {
            LazyColumn(modifier = Modifier.weight(1f).fillMaxWidth()) {
                items(items = state.itemList) { split ->
                    SplitItem(split, onItemClick)
                }
            }
            Button(
                modifier = Modifier.fillMaxWidth().height(64.dp).padding(top = 8.dp),
                shape = ShapeDefaults.Small,
                onClick = onNewSplitClick,
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                )
                Text(
                    modifier = Modifier.padding(start = 8.dp),
                    text = stringResource(Res.string.bt_new_split),
                    fontSize = 20.sp,
                )
            }
        }
    }
}
