package com.pacbittencourt.divideai.feature.items

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pacbittencourt.divideai.core.model.Item
import com.pacbittencourt.divideai.core.util.formatToCurrency
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun ItemsScreen(
    splitId: Int = 0,
    viewModel: ItemsViewModel = koinViewModel(parameters = { parametersOf(splitId) })
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Content(viewModel.item, state.items, onAction = { viewModel.setAction(it) })
}

@Composable
private fun Content(item: Item, itemList: List<Item>, onAction: (ItemsAction) -> Unit) {
    Scaffold {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                itemsIndexed(itemList) { index, item ->
                    ItemView(item) { onAction(ItemsAction.OnDeleteItem(index)) }
                }
            }
            Column(modifier = Modifier.fillMaxWidth()) {
                HorizontalDivider(modifier = Modifier.fillMaxWidth())
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = item.name,
                        label = { Text(text = "Name") },
                        onValueChange = { onAction(ItemsAction.OnNameChange(it)) },
                        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                        maxLines = 1,
                        singleLine = true,
                    )
                    OutlinedTextField(
                        value = item.priceStr,
                        label = { Text(text = "R$") },
                        onValueChange = { onAction(ItemsAction.OnPriceChange(it)) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        visualTransformation = CurrencyInputVisualTransformation(),
                        maxLines = 1,
                        singleLine = true
                    )
                }
                Button(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    shape = ShapeDefaults.Small,
                    onClick = { onAction(ItemsAction.OnAddItem) },
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                    )
                    Text(
                        modifier = Modifier.padding(start = 8.dp),
                        text = "Adicionar Item",
                    )
                }
            }
        }
    }
}

@Composable
private fun ItemView(item: Item, deleteAction: () -> Unit) {
    ElevatedCard(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(modifier = Modifier.padding(start = 8.dp), text = item.name)
            Text(text = formatToCurrency(item.price))
            IconButton(onClick = deleteAction) {
                Icon(
                    imageVector = Icons.Rounded.Delete,
                    contentDescription = null
                )
            }
        }
    }
}