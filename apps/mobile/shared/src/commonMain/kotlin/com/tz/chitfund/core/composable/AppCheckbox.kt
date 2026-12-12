package com.tz.chitfund.core.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.tz.chitfund.core.theme.AppColors
import com.tz.chitfund.core.theme.AppRadius
import com.tz.chitfund.core.theme.AppSpacing
import com.tz.chitfund.core.theme.AppTheme

private val BoxSize = 20.dp
private val CheckSize = 16.dp

@Immutable
internal data class AppCheckboxColors(
    val box: Color,
    val border: Color,
    val label: Color,
)

/** Fills per Figma "Checkbox" (3:156). */
internal fun appCheckboxColors(
    checked: Boolean,
    enabled: Boolean,
): AppCheckboxColors =
    when {
        !enabled -> AppCheckboxColors(AppColors.actionDisabledBg, AppColors.borderStrong, AppColors.textDisabled)
        checked -> AppCheckboxColors(AppColors.actionPrimary, AppColors.actionPrimary, AppColors.textPrimary)
        else -> AppCheckboxColors(AppColors.bgSurface, AppColors.borderStrong, AppColors.textPrimary)
    }

@Composable
fun AppCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val colors = appCheckboxColors(checked, enabled)
    val shape = RoundedCornerShape(AppRadius.sm)
    Row(
        modifier =
            modifier
                .minimumInteractiveComponentSize()
                .toggleable(value = checked, enabled = enabled, role = Role.Checkbox, onValueChange = onCheckedChange),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.s3),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier =
                Modifier
                    .size(BoxSize)
                    .background(colors.box, shape)
                    .border(2.dp, colors.border, shape),
            contentAlignment = Alignment.Center,
        ) {
            if (checked) {
                Icon(
                    imageVector = AppIcons.Check,
                    contentDescription = null,
                    tint = AppColors.textOnBrand,
                    modifier = Modifier.size(CheckSize),
                )
            }
        }
        Text(text = label, style = AppTheme.typography.body, color = colors.label)
    }
}
