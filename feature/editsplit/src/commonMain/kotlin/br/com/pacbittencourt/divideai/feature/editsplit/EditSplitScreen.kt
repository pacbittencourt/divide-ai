package br.com.pacbittencourt.divideai.feature.editsplit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import br.com.pacbittencourt.divideai.feature.editsplit.EditSplitAction.OnTitleChange
import com.pacbittencourt.divideai.core.ui.LoadingView
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun EditSplitScreen(
    navigateUp: () -> Unit,
    navigateToSplitDetails: (Int) -> Unit,
    viewModel: EditSplitViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.effect.collect {
            when (it) {
                EditSplitEffect.NavigateUp -> navigateUp()
                is EditSplitEffect.NavigateToSplitDetails -> navigateToSplitDetails(it.id)
            }
        }
    }
    Content(state = state, onAction = { viewModel.setAction(it) })
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun Content(state: EditSplitUiState, onAction: (EditSplitAction) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text(text = "Nova divisão") }, navigationIcon = {
                IconButton(onClick = {
                    onAction(EditSplitAction.OnBackClick)
                }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = null
                    )
                }
            })
        }
    ) { paddingValues ->
        val selectedOption = remember { mutableStateOf("Simples") }
        val options = listOf("Simples", "Proporcional por Item", "Item por pessoa")
        if (state.error) {
            Column(modifier = Modifier.padding(paddingValues)) {
                Text(text = "Erro ao salvar")
            }
        } else {
            Column(
                modifier = Modifier.padding(paddingValues),
                horizontalAlignment = Alignment.Companion.CenterHorizontally
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 8.dp)
                        .fillMaxWidth()
                ) {
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth().padding(8.dp),
                        value = state.split.title,
                        onValueChange = { onAction(OnTitleChange(it)) },
                        label = { Text(text = "Título") })
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth().padding(8.dp)
                            .padding(bottom = 16.dp),
                        value = "",
                        onValueChange = { },
                        label = { Text(text = "Data") })
                    Text(
                        modifier = Modifier.padding(start = 16.dp),
                        text = "Tipo de divisão",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    options.forEach { text ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = (text == selectedOption.value),
                                    onClick = { selectedOption.value = text },
                                    role = Role.RadioButton
                                )
                                .padding(16.dp),
                        ) {
                            RadioButton(
                                selected = (text == selectedOption.value),
                                onClick = null,
                                enabled = true
                            )
                            Text(
                                text = text,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.padding(start = 16.dp)
                            )
                        }
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(onClick = {
                        onAction(EditSplitAction.OnSave)
                    }) {
                        Text(text = "Salvar")
                    }
                }
            }
        }
        if (state.isLoading) {
            LoadingView()
        }
    }
}