package br.com.pacbittencourt.divideai.feature.editsplit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun EditSplitScreen() {
    Content()
}

@Preview
@Composable
fun Content() {
    Scaffold {
        var title by remember { mutableStateOf("") }
        val (selectedOption, onOptionSelected) = remember { mutableStateOf("Simples") }
        val options = listOf("Simples", "Proporcional por Item", "Item por pessoa")
        Column(
            modifier = Modifier.padding(it),
            horizontalAlignment = Alignment.Companion.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 16.dp).fillMaxWidth()
            ) {
                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth().padding(8.dp).padding(bottom = 16.dp),
                    value = title,
                    onValueChange = { title = it },
                    label = { Text(text = "Título") })
                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth().padding(8.dp).padding(bottom = 16.dp),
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
                                selected = (text == selectedOption),
                                onClick = { onOptionSelected(text) },
                                role = Role.RadioButton
                            )
                            .padding(16.dp),
                    ) {
                        RadioButton(
                            selected = (text == selectedOption),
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
                Button(onClick = {}) {
                    Text(text = "Salvar")
                }
            }
        }
    }}