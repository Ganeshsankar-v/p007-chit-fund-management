package com.tz.chitfund.core.composable

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.tz.chitfund.core.theme.AppColors
import com.tz.chitfund.core.theme.AppRadius
import com.tz.chitfund.core.theme.AppSpacing
import com.tz.chitfund.core.theme.AppTheme
import com.tz.chitfund.core.theme.AppTypography

/** Button variants from the Figma "Button" component set (3:51). */
enum class AppButtonVariant { Primary, Secondary, Ghost, Danger }

/** Button sizes from the Figma "Button" component set (3:51): M = 44 high, S = 36 high. */
enum class AppButtonSize(
    val height: Dp,
    val paddingX: Dp,
) {
    M(44.dp, AppSpacing.s5),
    S(36.dp, AppSpacing.s3),
}

@Immutable
data class AppButtonStyle(
    val variant: AppButtonVariant = AppButtonVariant.Primary,
    val size: AppButtonSize = AppButtonSize.M,
)

@Immutable
internal data class AppButtonColors(
    val container: Color,
    val content: Color,
    val border: Color,
)

/** Resolves the Figma fills for [variant]; disabled uses action-disabled-bg (ghost stays transparent). */
internal fun appButtonColors(
    variant: AppButtonVariant,
    enabled: Boolean,
): AppButtonColors {
    if (!enabled) {
        val bg = if (variant == AppButtonVariant.Ghost) Color.Transparent else AppColors.actionDisabledBg
        return AppButtonColors(bg, AppColors.textDisabled, bg)
    }
    return when (variant) {
        AppButtonVariant.Primary ->
            AppButtonColors(AppColors.actionPrimary, AppColors.textOnBrand, AppColors.actionPrimary)
        AppButtonVariant.Secondary ->
            AppButtonColors(AppColors.actionSecondaryBg, AppColors.textPrimary, AppColors.borderStrong)
        AppButtonVariant.Ghost ->
            AppButtonColors(Color.Transparent, AppColors.textBrand, Color.Transparent)
        AppButtonVariant.Danger ->
            AppButtonColors(AppColors.actionDanger, AppColors.textOnBrand, AppColors.actionDanger)
    }
}

internal fun appButtonTextStyle(
    size: AppButtonSize,
    typography: AppTypography,
): TextStyle = if (size == AppButtonSize.M) typography.button else typography.label

@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: AppButtonStyle = AppButtonStyle(),
    enabled: Boolean = true,
) {
    val colors = appButtonColors(style.variant, enabled)
    Button(
        onClick = onClick,
        modifier = modifier.defaultMinSize(minHeight = style.size.height),
        enabled = enabled,
        shape = RoundedCornerShape(AppRadius.md),
        colors =
            ButtonDefaults.buttonColors(
                containerColor = colors.container,
                contentColor = colors.content,
                disabledContainerColor = colors.container,
                disabledContentColor = colors.content,
            ),
        border = BorderStroke(1.dp, colors.border),
        contentPadding = PaddingValues(horizontal = style.size.paddingX),
    ) {
        Text(text = text, style = appButtonTextStyle(style.size, AppTheme.typography))
    }
}
