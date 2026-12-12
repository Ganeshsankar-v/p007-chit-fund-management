package com.tz.chitfund.core.theme

import androidx.compose.ui.unit.dp

/** Spacing scale from the Figma space variables (4:118), mirrored from apps/web/src/app/tokens.css. */
object AppSpacing {
    val none = 0.dp
    val s1 = 4.dp
    val s2 = 8.dp
    val s3 = 12.dp
    val s4 = 16.dp
    val s5 = 20.dp
    val s6 = 24.dp
    val s8 = 32.dp
    val s10 = 40.dp
    val s12 = 48.dp
    val s16 = 64.dp
}

/** Corner radius scale from the Figma radius variables (4:118). `full` is the 999 pill value. */
object AppRadius {
    val none = 0.dp
    val sm = 6.dp
    val md = 10.dp
    val lg = 14.dp
    val xl = 20.dp
    val full = 999.dp
}
