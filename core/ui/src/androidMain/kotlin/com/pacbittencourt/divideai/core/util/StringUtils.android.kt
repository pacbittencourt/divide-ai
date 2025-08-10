package com.pacbittencourt.divideai.core.util

import java.text.NumberFormat

actual fun formatToCurrency(valueInCents: Int): String {
    val value = valueInCents / 100.0
    val format = NumberFormat.getCurrencyInstance()
    format.minimumFractionDigits = 2
    return format.format(value)
}