package com.tz.chitfund.core.composable

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp

private const val ICON_VIEWPORT = 20f
private const val ICON_STROKE = 1.66667f

/**
 * Stroke icons from the Figma icon set (2:225), path data mirrored from the web DsIcon (TASK-012/TASK-023).
 * Drawn black and tinted by the caller (Icon tint), matching the web "currentColor" behaviour.
 * Only icons used by the TASK-014 components are included.
 */
object AppIcons {
    val Info: ImageVector by lazy {
        strokeIcon(
            "Info",
            "M17.5 10C17.5 14.1421 14.1421 17.5 10 17.5C5.85786 17.5 2.5 14.1421 2.5 10" +
                "C2.5 5.85786 5.85786 2.5 10 2.5C14.1421 2.5 17.5 5.85786 17.5 10Z",
            "M10 9.16667V13.3333M10 6.66667H10.0083",
        )
    }

    val Check: ImageVector by lazy {
        strokeIcon("Check", "M4.16667 10L8.33333 14.1667L15.8333 5.83333")
    }

    val AlertTriangle: ImageVector by lazy {
        strokeIcon(
            "AlertTriangle",
            "M8.58333 3.33333L2.08333 15C1.93813 15.2514 1.86112 15.5364 1.85993 15.8267" +
                "C1.85874 16.117 1.93341 16.4026 2.07655 16.6552" +
                "C2.21969 16.9078 2.42632 17.1186 2.67599 17.2668" +
                "C2.92566 17.415 3.20971 17.4954 3.5 17.5H16.5" +
                "C16.7903 17.4954 17.0743 17.415 17.324 17.2668" +
                "C17.5737 17.1186 17.7803 16.9078 17.9235 16.6552" +
                "C18.0666 16.4026 18.1413 16.117 18.1401 15.8267" +
                "C18.1389 15.5364 18.0619 15.2514 17.9167 15L11.4167 3.33333" +
                "C11.2672 3.09215 11.0586 2.89312 10.8107 2.7551" +
                "C10.5628 2.61708 10.2837 2.54464 10 2.54464" +
                "C9.71625 2.54464 9.43721 2.61708 9.18929 2.7551" +
                "C8.94138 2.89312 8.73281 3.09215 8.58333 3.33333Z",
            "M10 7.5V10.8333M10 14.1667H10.0083",
        )
    }

    val ChevronLeft: ImageVector by lazy {
        strokeIcon("ChevronLeft", "M12.5 5L7.5 10L12.5 15")
    }

    val ChevronRight: ImageVector by lazy {
        strokeIcon("ChevronRight", "M7.5 5L12.5 10L7.5 15")
    }
}

private fun strokeIcon(
    name: String,
    vararg paths: String,
): ImageVector {
    val builder =
        ImageVector.Builder(
            name = name,
            defaultWidth = ICON_VIEWPORT.dp,
            defaultHeight = ICON_VIEWPORT.dp,
            viewportWidth = ICON_VIEWPORT,
            viewportHeight = ICON_VIEWPORT,
        )
    paths.forEach { data ->
        builder.addPath(
            pathData = addPathNodes(data),
            fill = null,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = ICON_STROKE,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
        )
    }
    return builder.build()
}
