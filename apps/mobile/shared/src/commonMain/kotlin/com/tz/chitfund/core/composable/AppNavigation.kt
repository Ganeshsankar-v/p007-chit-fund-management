package com.tz.chitfund.core.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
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

private val NavItemWidth = 78.dp
private val TabUnderline = 2.dp
private val NavIconSize = 24.dp

@Immutable
internal data class AppSelectableColors(
    val content: Color,
    val indicator: Color,
)

/** Bottom nav item (Figma 4:44): active = text-brand with a brand-subtle pill, inactive = text-muted. */
internal fun appBottomNavColors(selected: Boolean): AppSelectableColors =
    if (selected) {
        AppSelectableColors(AppColors.textBrand, AppColors.bgBrandSubtle)
    } else {
        AppSelectableColors(AppColors.textMuted, Color.Transparent)
    }

/** Tab (Figma 4:51): active = text-brand with an action-primary underline, inactive = text-secondary. */
internal fun appTabColors(selected: Boolean): AppSelectableColors =
    if (selected) {
        AppSelectableColors(AppColors.textBrand, AppColors.actionPrimary)
    } else {
        AppSelectableColors(AppColors.textSecondary, AppColors.bgSurface)
    }

/** Bottom navigation item (Figma "Bottom nav item" 4:44). [icon] is tinted via LocalContentColor. */
@Composable
fun AppBottomNavItem(
    label: String,
    icon: @Composable () -> Unit,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = appBottomNavColors(selected)
    Column(
        modifier =
            modifier
                .width(NavItemWidth)
                .selectable(selected = selected, role = Role.Tab, onClick = onClick)
                .padding(horizontal = AppSpacing.s1, vertical = AppSpacing.s2),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AppSpacing.s1),
    ) {
        Box(
            modifier =
                Modifier
                    .background(colors.indicator, RoundedCornerShape(AppRadius.full))
                    .padding(horizontal = AppSpacing.s4, vertical = AppSpacing.s1),
            contentAlignment = Alignment.Center,
        ) {
            Box(modifier = Modifier.size(NavIconSize), contentAlignment = Alignment.Center) {
                CompositionLocalProvider(LocalContentColor provides colors.content) { icon() }
            }
        }
        Text(text = label, style = AppTheme.typography.caption, color = colors.content)
    }
}

/** Tab (Figma "Tab" 4:51) with a 2dp underline. */
@Composable
fun AppTab(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = appTabColors(selected)
    Column(
        modifier =
            modifier
                .minimumInteractiveComponentSize()
                .width(IntrinsicSize.Max)
                .selectable(selected = selected, role = Role.Tab, onClick = onClick)
                .padding(start = AppSpacing.s1, top = AppSpacing.s3, end = AppSpacing.s1),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AppSpacing.s2),
    ) {
        Text(
            text = label,
            style = AppTheme.typography.label,
            color = colors.content,
        )
        Box(modifier = Modifier.fillMaxWidth().height(TabUnderline).background(colors.indicator))
    }
}
