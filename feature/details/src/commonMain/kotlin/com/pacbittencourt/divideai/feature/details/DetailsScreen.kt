package com.pacbittencourt.divideai.feature.details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun DetailsScreen() {
    Content()
}

@Preview
@Composable
internal fun Content() {
    Scaffold {
        OutlinedCard(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        modifier = Modifier.weight(1f),
                        text = "Pizza de sábado",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                    )
                    IconButton(onClick = {}) {
                        Icon(imageVector = Icons.Rounded.Edit, contentDescription = null)
                    }
                }
                Text(
                    text = "20 itens",
                    fontSize = 20.sp,
                )
                Text(
                    text = "10 pessoas",
                    fontSize = 20.sp,
                )
                Text(
                    text = "R$ 1.000,00",
                    fontSize = 20.sp,
                )
                Text(
                    text = "R$100,00 por pessoa",
                    fontSize = 20.sp,
                )
            }
        }
    }
}
