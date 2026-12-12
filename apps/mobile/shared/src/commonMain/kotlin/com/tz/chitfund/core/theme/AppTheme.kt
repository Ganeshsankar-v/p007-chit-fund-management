package com.tz.chitfund.core.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.tz.chitfund.core.locale.AppLanguage
import com.tz.chitfund.resources.Res
import com.tz.chitfund.resources.inter_400
import com.tz.chitfund.resources.inter_500
import com.tz.chitfund.resources.inter_600
import com.tz.chitfund.resources.inter_700
import com.tz.chitfund.resources.noto_sans_tamil_400
import com.tz.chitfund.resources.noto_sans_tamil_500
import com.tz.chitfund.resources.noto_sans_tamil_600
import com.tz.chitfund.resources.noto_sans_tamil_700
import org.jetbrains.compose.resources.Font

val LocalAppTypography =
    staticCompositionLocalOf<AppTypography> {
        error("AppTypography not provided: wrap content in AppTheme")
    }

/** Material 3 colour scheme mapped from the semantic tokens (mapping is an assumption, see TASK-014 report). */
internal fun appColorScheme(): ColorScheme =
    lightColorScheme(
        primary = AppColors.actionPrimary,
        onPrimary = AppColors.textOnBrand,
        primaryContainer = AppColors.bgBrandSubtle,
        onPrimaryContainer = AppColors.textBrand,
        secondary = AppColors.accentDefault,
        onSecondary = AppColors.textOnBrand,
        secondaryContainer = AppColors.accentSubtle,
        onSecondaryContainer = AppColors.accentStrong,
        background = AppColors.bgCanvas,
        onBackground = AppColors.textPrimary,
        surface = AppColors.bgSurface,
        onSurface = AppColors.textPrimary,
        surfaceVariant = AppColors.bgMuted,
        onSurfaceVariant = AppColors.textSecondary,
        outline = AppColors.borderStrong,
        outlineVariant = AppColors.borderDefault,
        error = AppColors.statusDangerFg,
        onError = AppColors.textOnBrand,
        errorContainer = AppColors.statusDangerBg,
        onErrorContainer = AppColors.statusDangerFg,
    )

internal fun AppTypography.toMaterial(): Typography =
    Typography(
        displayLarge = display,
        headlineLarge = h1,
        headlineMedium = h2,
        headlineSmall = h3,
        titleLarge = h4,
        titleMedium = bodyStrong,
        bodyLarge = body,
        bodyMedium = supporting,
        bodySmall = caption,
        labelLarge = label,
        labelMedium = caption,
        labelSmall = overline,
    )

internal fun appShapes(): Shapes =
    Shapes(
        extraSmall = RoundedCornerShape(AppRadius.sm),
        small = RoundedCornerShape(AppRadius.sm),
        medium = RoundedCornerShape(AppRadius.md),
        large = RoundedCornerShape(AppRadius.lg),
        extraLarge = RoundedCornerShape(AppRadius.xl),
    )

@Composable
private fun interFamily(): FontFamily =
    FontFamily(
        Font(Res.font.inter_400, FontWeight.Normal),
        Font(Res.font.inter_500, FontWeight.Medium),
        Font(Res.font.inter_600, FontWeight.SemiBold),
        Font(Res.font.inter_700, FontWeight.Bold),
    )

@Composable
private fun tamilFamily(): FontFamily =
    FontFamily(
        Font(Res.font.noto_sans_tamil_400, FontWeight.Normal),
        Font(Res.font.noto_sans_tamil_500, FontWeight.Medium),
        Font(Res.font.noto_sans_tamil_600, FontWeight.SemiBold),
        Font(Res.font.noto_sans_tamil_700, FontWeight.Bold),
    )

/** App theme: provides the design-system type scale for [language] and a Material 3 theme mapped from the tokens. */
@Composable
fun AppTheme(
    language: AppLanguage,
    content: @Composable () -> Unit,
) {
    val typography = appTypography(language, interFamily(), tamilFamily())
    CompositionLocalProvider(LocalAppTypography provides typography) {
        MaterialTheme(
            colorScheme = appColorScheme(),
            typography = typography.toMaterial(),
            shapes = appShapes(),
            content = content,
        )
    }
}

/** Accessor for the design-system type scale inside [AppTheme]. */
object AppTheme {
    val typography: AppTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalAppTypography.current
}
