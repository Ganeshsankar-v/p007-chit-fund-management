package com.tz.chitfund.core.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.tz.chitfund.core.theme.AppColors
import com.tz.chitfund.core.theme.AppSpacing
import com.tz.chitfund.core.theme.AppTheme

private val BarHeight = 56.dp
private val ActionSize = 44.dp
private val BackIconSize = 24.dp

/** Back affordance for [AppMobileAppBar]; [label] is the caller-supplied accessible name. */
@Immutable
data class AppBarBack(
    val onBack: () -> Unit,
    val label: String,
)

/**
 * Mobile app bar (Figma "Mobile app bar" 4:117): optional back button, h4 title and an optional
 * 44dp trailing action slot drawn in text-secondary.
 */
@Composable
fun AppMobileAppBar(
    title: String,
    modifier: Modifier = Modifier,
    back: AppBarBack? = null,
    action: (@Composable () -> Unit)? = null,
) {
    Column(modifier = modifier.fillMaxWidth().background(AppColors.bgSurface)) {
        Row(
            modifier = Modifier.fillMaxWidth().height(BarHeight).padding(horizontal = AppSpacing.s4),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.s2),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (back != null) {
                IconButton(onClick = back.onBack, modifier = Modifier.size(ActionSize)) {
                    Icon(
                        imageVector = AppIcons.ChevronLeft,
                        contentDescription = back.label,
                        tint = AppColors.textPrimary,
                        modifier = Modifier.size(BackIconSize),
                    )
                }
            }
            Text(
                text = title,
                style = AppTheme.typography.h4,
                color = AppColors.textPrimary,
                modifier = Modifier.weight(1f).semantics { heading() },
            )
            if (action != null) {
                Box(modifier = Modifier.size(ActionSize), contentAlignment = Alignment.Center) {
                    CompositionLocalProvider(LocalContentColor provides AppColors.textSecondary) { action() }
                }
            }
        }
        HorizontalDivider(thickness = 1.dp, color = AppColors.borderDefault)
    }
}
