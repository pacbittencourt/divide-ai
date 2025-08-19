package com.pacbittencourt.divideai.feature.splitlist

data class SplitItemUi(
    val id: Int,
    val name: String,
    val amount: String = "",
    val peopleNumber: Int = 0,
    val amountPerPerson: String = "",
    val date: String = "",
    val splitType: Int = 0,
)
