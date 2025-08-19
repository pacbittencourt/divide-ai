package com.pacbittencourt.divideai.feature.splitlist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SplitItem(splitItemUi: SplitItemUi, onItemClick: (Int) -> Unit) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        onClick = { onItemClick(splitItemUi.id) },
    ) {
        Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
            Column(modifier = Modifier.padding(vertical = 16.dp, horizontal = 24.dp).weight(1f)) {
                Text(
                    text = splitItemUi.name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    modifier = Modifier.padding(bottom = 4.dp),
                    text = splitItemUi.date,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(text = "Total: ${splitItemUi.amount}")
                Text(text = "Pessoas: ${splitItemUi.peopleNumber}")
                if (splitItemUi.splitType == 0) {
                    Text(text = "Divisão simples")
                    Text(text = "Por pessoa: ${splitItemUi.amountPerPerson}")
                } else {
                    Text(text = "Divisão proporcional")
                }
            }
            Column(
                modifier = Modifier.fillMaxHeight().padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Center,
            ) {
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Rounded.Edit, contentDescription = null)
                }
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Rounded.Delete, contentDescription = null)
                }
            }
        }
    }
}
