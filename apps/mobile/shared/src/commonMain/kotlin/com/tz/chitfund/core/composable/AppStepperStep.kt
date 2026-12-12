package com.tz.chitfund.core.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.tz.chitfund.core.theme.AppColors
import com.tz.chitfund.core.theme.AppSpacing
import com.tz.chitfund.core.theme.AppTheme

/** States from the Figma "Stepper step" component set (4:65). */
enum class AppStepState { Done, Current, Upcoming }

private val DotSize = 28.dp
private val CheckSize = 16.dp

@Immutable
internal data class AppStepColors(
    val dot: Color,
    val dotContent: Color,
    val dotBorder: Dp,
    val label: Color,
)

internal fun appStepColors(state: AppStepState): AppStepColors =
    when (state) {
        AppStepState.Done, AppStepState.Current ->
            AppStepColors(AppColors.actionPrimary, AppColors.textOnBrand, 0.dp, AppColors.textPrimary)
        AppStepState.Upcoming ->
            AppStepColors(AppColors.bgSurface, AppColors.textMuted, 2.dp, AppColors.textMuted)
    }

/**
 * One stepper step (Figma 4:65). Done shows a check, otherwise [number]. [stateLabel] is an optional
 * caller-supplied state description for screen readers.
 */
@Composable
fun AppStepperStep(
    state: AppStepState,
    number: Int,
    label: String,
    modifier: Modifier = Modifier,
    stateLabel: String? = null,
) {
    val colors = appStepColors(state)
    val typography = AppTheme.typography
    Row(
        modifier =
            modifier.semantics(mergeDescendants = true) {
                if (stateLabel != null) stateDescription = stateLabel
            },
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.s2),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        val dotModifier = Modifier.size(DotSize).background(colors.dot, CircleShape)
        Box(
            modifier =
                if (colors.dotBorder > 0.dp) {
                    dotModifier.border(colors.dotBorder, AppColors.borderStrong, CircleShape)
                } else {
                    dotModifier
                },
            contentAlignment = Alignment.Center,
        ) {
            if (state == AppStepState.Done) {
                Icon(
                    imageVector = AppIcons.Check,
                    contentDescription = null,
                    tint = colors.dotContent,
                    modifier = Modifier.size(CheckSize),
                )
            } else {
                Text(text = number.toString(), style = typography.label, color = colors.dotContent)
            }
        }
        Text(text = label, style = typography.label, color = colors.label)
    }
}
