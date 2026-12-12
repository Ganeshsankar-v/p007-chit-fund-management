package com.tz.chitfund.core.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.tz.chitfund.core.theme.AppColors
import com.tz.chitfund.core.theme.AppRadius
import com.tz.chitfund.core.theme.AppTheme

private val DigitWidth = 48.dp
private val DigitHeight = 56.dp

/** Keeps only the last digit typed, as the web OTP digit does (`replace(/\D/g, '').slice(-1)`). */
internal fun sanitizeOtpDigit(input: String): String = input.filter { it in '0'..'9' }.takeLast(1)

/** One OTP digit box (Figma "OTP digit" 3:165). [contentDescription] is the caller-supplied accessible name. */
@Composable
fun AppOtpDigit(
    value: String,
    onValueChange: (String) -> Unit,
    contentDescription: String,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
) {
    val interaction = remember { MutableInteractionSource() }
    val focused by interaction.collectIsFocusedAsState()
    val border = appFieldBorder(focused, isError)
    val shape = RoundedCornerShape(AppRadius.md)
    BasicTextField(
        value = value,
        onValueChange = { onValueChange(sanitizeOtpDigit(it)) },
        singleLine = true,
        textStyle = AppTheme.typography.h3.copy(color = AppColors.textPrimary, textAlign = TextAlign.Center),
        cursorBrush = SolidColor(AppColors.borderFocus),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
        interactionSource = interaction,
        modifier =
            modifier
                .size(DigitWidth, DigitHeight)
                .semantics { this.contentDescription = contentDescription },
        decorationBox = { inner ->
            Box(
                modifier =
                    Modifier
                        .size(DigitWidth, DigitHeight)
                        .background(AppColors.bgSurface, shape)
                        .border(border.width, border.color, shape),
                contentAlignment = Alignment.Center,
            ) { inner() }
        },
    )
}
