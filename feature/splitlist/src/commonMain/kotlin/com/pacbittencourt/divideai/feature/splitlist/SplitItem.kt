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
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun SplitItem(splitItemUi: SplitItemUi = splitItem) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        onClick = {},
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
                Text(text = "Por pessoa: ${splitItemUi.amountPerPerson}")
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

val splitItem =
    SplitItemUi(
        name = "Churrasco",
        amount = "R$200,00",
        peopleNumber = 5,
        amountPerPerson = "R$40,00",
        date = "05/04/2025",
    )
