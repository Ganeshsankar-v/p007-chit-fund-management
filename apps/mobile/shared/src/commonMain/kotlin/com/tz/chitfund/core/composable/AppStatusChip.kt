package com.tz.chitfund.core.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tz.chitfund.core.theme.AppRadius
import com.tz.chitfund.core.theme.AppSpacing
import com.tz.chitfund.core.theme.AppTheme

private val DotSize = 6.dp

/** Status chip (Figma 3:119): pill with a 6dp dot in the tone colour and a caller-supplied label. */
@Composable
fun AppStatusChip(
    tone: AppStatusTone,
    label: String,
    modifier: Modifier = Modifier,
) {
    val colors = appToneColors(tone)
    Row(
        modifier =
            modifier
                .background(colors.background, RoundedCornerShape(AppRadius.full))
                .padding(horizontal = AppSpacing.s3, vertical = AppSpacing.s1),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.s1),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(modifier = Modifier.size(DotSize).background(colors.content, CircleShape))
        Text(text = label, style = AppTheme.typography.label, color = colors.content)
    }
}
