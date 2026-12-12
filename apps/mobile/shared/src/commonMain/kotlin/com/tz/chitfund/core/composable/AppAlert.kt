package com.tz.chitfund.core.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import com.tz.chitfund.core.theme.AppColors
import com.tz.chitfund.core.theme.AppRadius
import com.tz.chitfund.core.theme.AppSpacing
import com.tz.chitfund.core.theme.AppTheme

/** Inline alert (Figma 3:147) with a caller-supplied title and optional body. */
@Composable
fun AppAlert(
    tone: AppAlertTone,
    title: String,
    modifier: Modifier = Modifier,
    body: String? = null,
) {
    val colors = appAlertToneColors(tone)
    val typography = AppTheme.typography
    Row(
        modifier =
            modifier
                .semantics(mergeDescendants = true) { liveRegion = appAlertLiveRegion(tone) }
                .background(colors.background, RoundedCornerShape(AppRadius.md))
                .padding(horizontal = AppSpacing.s4, vertical = AppSpacing.s3),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.s3),
    ) {
        Icon(imageVector = appAlertIcon(tone), contentDescription = null, tint = colors.content)
        Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.s1)) {
            Text(text = title, style = typography.bodyStrong, color = AppColors.textPrimary)
            if (body != null) {
                Text(text = body, style = typography.supporting, color = AppColors.textSecondary)
            }
        }
    }
}
