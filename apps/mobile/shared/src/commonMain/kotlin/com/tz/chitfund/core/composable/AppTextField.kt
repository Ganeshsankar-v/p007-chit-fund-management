package com.tz.chitfund.core.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.tz.chitfund.core.theme.AppColors
import com.tz.chitfund.core.theme.AppRadius
import com.tz.chitfund.core.theme.AppSpacing
import com.tz.chitfund.core.theme.AppTheme

private val FieldHeight = 48.dp
private val MessageIconSize = 16.dp

/** Optional parts and state of [AppTextField]; all text is supplied by the caller. */
@Immutable
data class AppTextFieldConfig(
    val placeholder: String? = null,
    val helper: String? = null,
    val error: String? = null,
    val enabled: Boolean = true,
    val keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
)

@Immutable
internal data class AppFieldBorder(
    val width: Dp,
    val color: Color,
)

/** Border per Figma "Input" (3:79): error 2px danger, focus 2px border-focus, otherwise 1px border-strong. */
internal fun appFieldBorder(
    focused: Boolean,
    isError: Boolean,
): AppFieldBorder =
    when {
        isError -> AppFieldBorder(2.dp, AppColors.statusDangerFg)
        focused -> AppFieldBorder(2.dp, AppColors.borderFocus)
        else -> AppFieldBorder(1.dp, AppColors.borderStrong)
    }

@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    config: AppTextFieldConfig = AppTextFieldConfig(),
) {
    val typography = AppTheme.typography
    val interaction = remember { MutableInteractionSource() }
    val focused by interaction.collectIsFocusedAsState()
    val error = config.error
    val border = appFieldBorder(focused, error != null)
    val shape = RoundedCornerShape(AppRadius.md)
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(AppSpacing.s2)) {
        Text(text = label, style = typography.label, color = AppColors.textPrimary)
        Column {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                enabled = config.enabled,
                singleLine = true,
                textStyle =
                    typography.body.copy(
                        color = if (config.enabled) AppColors.textPrimary else AppColors.textDisabled,
                    ),
                cursorBrush = SolidColor(AppColors.borderFocus),
                keyboardOptions = config.keyboardOptions,
                interactionSource = interaction,
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .heightIn(min = FieldHeight)
                        .semantics { if (error != null) error(error) },
                decorationBox = { inner ->
                    Box(
                        modifier =
                            Modifier
                                .background(if (config.enabled) AppColors.bgSurface else AppColors.bgMuted, shape)
                                .border(border.width, border.color, shape)
                                .heightIn(min = FieldHeight)
                                .padding(horizontal = AppSpacing.s4),
                        contentAlignment = Alignment.CenterStart,
                    ) {
                        if (value.isEmpty() && config.placeholder != null) {
                            Text(text = config.placeholder, style = typography.body, color = AppColors.textMuted)
                        }
                        inner()
                    }
                },
            )
            FieldMessage(helper = config.helper, error = error)
        }
    }
}

@Composable
private fun FieldMessage(
    helper: String?,
    error: String?,
) {
    val typography = AppTheme.typography
    when {
        error != null ->
            Row(
                modifier = Modifier.padding(top = AppSpacing.s1),
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.s1),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = AppIcons.AlertTriangle,
                    contentDescription = null,
                    tint = AppColors.statusDangerFg,
                    modifier = Modifier.size(MessageIconSize),
                )
                Text(text = error, style = typography.supporting, color = AppColors.statusDangerFg)
            }
        helper != null ->
            Text(
                text = helper,
                style = typography.supporting,
                color = AppColors.textSecondary,
                modifier = Modifier.padding(top = AppSpacing.s1),
            )
    }
}
