package com.pacbittencourt.divideai.feature.items

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import kotlin.math.roundToInt

class CurrencyInputVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val input = text.text
        val numberStr = input.filter { it.isDigit() }
        val number = if (numberStr.isNotEmpty()) numberStr.toDouble() / 100 else 0.0
        val formattedNumber = number.toDecimalString()

        val newText =
            AnnotatedString(
                text = formattedNumber,
                spanStyles = text.spanStyles,
                paragraphStyles = text.paragraphStyles,
            )

        val offsetMapping =
            FixedCursorOffsetMapping(
                contentLength = input.length,
                formattedContentLength = formattedNumber.length,
            )

        return TransformedText(newText, offsetMapping)
    }

    private class FixedCursorOffsetMapping(
        private val contentLength: Int,
        private val formattedContentLength: Int,
    ) : OffsetMapping {
        override fun originalToTransformed(offset: Int): Int = formattedContentLength

        override fun transformedToOriginal(offset: Int): Int = contentLength
    }

    private fun Double.toDecimalString(places: Int = 2): String {
        val rounded = (this * 100).roundToInt() / 100.0
        val parts = rounded.toString().split(".")
        val decimal = parts.getOrNull(1)?.padEnd(places, '0') ?: "00"
        return "${parts[0]},$decimal"
    }
}
