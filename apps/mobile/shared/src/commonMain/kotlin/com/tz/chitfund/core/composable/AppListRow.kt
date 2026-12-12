package com.tz.chitfund.core.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.tz.chitfund.core.theme.AppColors
import com.tz.chitfund.core.theme.AppRadius
import com.tz.chitfund.core.theme.AppSpacing
import com.tz.chitfund.core.theme.AppTheme

private val TileSize = 44.dp

/** Text content of [AppListRow]; every string is supplied by the caller. */
@Immutable
data class AppListRowContent(
    val title: String,
    val support: String? = null,
    val amount: String? = null,
    val meta: String? = null,
)

/**
 * List row (Figma "List row" 4:74): leading icon tile, title/support, trailing amount/meta and a chevron.
 * [icon] is drawn in the tile with text-brand as the content colour. The Figma frame is 358 wide; width
 * is left to the caller's layout.
 */
@Composable
fun AppListRow(
    content: AppListRowContent,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val typography = AppTheme.typography
    val shape = RoundedCornerShape(AppRadius.lg)
    Row(
        modifier =
            modifier
                .background(AppColors.bgSurface, shape)
                .border(1.dp, AppColors.borderDefault, shape)
                .clip(shape)
                .clickable(onClick = onClick)
                .padding(horizontal = AppSpacing.s4, vertical = AppSpacing.s3),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.s3),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier.size(TileSize).background(AppColors.bgBrandSubtle, RoundedCornerShape(AppRadius.md)),
            contentAlignment = Alignment.Center,
        ) {
            CompositionLocalProvider(LocalContentColor provides AppColors.textBrand) { icon() }
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(AppSpacing.s1)) {
            Text(text = content.title, style = typography.bodyStrong, color = AppColors.textPrimary)
            content.support?.let { Text(text = it, style = typography.supporting, color = AppColors.textSecondary) }
        }
        if (content.amount != null || content.meta != null) {
            Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(AppSpacing.s1)) {
                content.amount?.let { Text(text = it, style = typography.bodyStrong, color = AppColors.textPrimary) }
                content.meta?.let { Text(text = it, style = typography.caption, color = AppColors.textMuted) }
            }
        }
        Icon(imageVector = AppIcons.ChevronRight, contentDescription = null, tint = AppColors.textMuted)
    }
}
