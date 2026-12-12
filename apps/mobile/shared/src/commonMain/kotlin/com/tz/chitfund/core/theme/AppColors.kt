package com.tz.chitfund.core.theme

import androidx.compose.ui.graphics.Color

/**
 * Colour primitives from the Figma "Foundations & Components" variables (file PymRUITRcR7EKNHBNGx2VN).
 * Values mirror the web tokens extracted from the same file (apps/web/src/app/tokens.css, TASK-010).
 * Components use [AppColors], never these primitives.
 */
internal object ColorPrimitives {
    val ink900 = Color(0xFF0F1E3D)
    val ink800 = Color(0xFF162B55)
    val ink700 = Color(0xFF1E3A73)
    val ink600 = Color(0xFF2A4C8F)
    val ink500 = Color(0xFF3D62AD)
    val ink200 = Color(0xFFC9D5EC)
    val ink100 = Color(0xFFE6ECF7)
    val ink50 = Color(0xFFF3F6FB)
    val gold700 = Color(0xFF8A5A12)
    val gold600 = Color(0xFFB7791F)
    val gold500 = Color(0xFFD69E2E)
    val gold100 = Color(0xFFFDF3DC)
    val neutral900 = Color(0xFF111827)
    val neutral700 = Color(0xFF374151)
    val neutral600 = Color(0xFF4B5563)
    val neutral500 = Color(0xFF6B7280)
    val neutral400 = Color(0xFF9CA3AF)
    val neutral300 = Color(0xFFD1D5DB)
    val neutral200 = Color(0xFFE5E7EB)
    val neutral100 = Color(0xFFF3F4F6)
    val neutral50 = Color(0xFFF9FAFB)
    val neutral0 = Color(0xFFFFFFFF)
    val green700 = Color(0xFF15803D)
    val green100 = Color(0xFFDCFCE7)
    val amber700 = Color(0xFFB45309)
    val amber100 = Color(0xFFFEF3C7)
    val red700 = Color(0xFFB91C1C)
    val red600 = Color(0xFFDC2626)
    val red100 = Color(0xFFFEE2E2)
    val blue700 = Color(0xFF1D4ED8)
    val blue100 = Color(0xFFDBEAFE)
}

/** Semantic colours (Figma variable names). Light only: the design has one variable mode. */
object AppColors {
    val bgCanvas = ColorPrimitives.neutral50
    val bgSurface = ColorPrimitives.neutral0
    val bgMuted = ColorPrimitives.neutral100
    val bgBrandSubtle = ColorPrimitives.ink50
    val bgNav = ColorPrimitives.ink900
    val borderDefault = ColorPrimitives.neutral200
    val borderStrong = ColorPrimitives.neutral300
    val borderFocus = ColorPrimitives.ink500
    val textPrimary = ColorPrimitives.neutral900
    val textSecondary = ColorPrimitives.neutral600
    val textMuted = ColorPrimitives.neutral500
    val textOnBrand = ColorPrimitives.neutral0
    val textBrand = ColorPrimitives.ink700
    val textNav = ColorPrimitives.ink200
    val textDisabled = ColorPrimitives.neutral400
    val actionPrimary = ColorPrimitives.ink700
    val actionPrimaryHover = ColorPrimitives.ink800
    val actionSecondaryBg = ColorPrimitives.neutral0
    val actionDisabledBg = ColorPrimitives.neutral200
    val actionDanger = ColorPrimitives.red700
    val actionDangerHover = ColorPrimitives.red600
    val accentDefault = ColorPrimitives.gold600
    val accentStrong = ColorPrimitives.gold700
    val accentSubtle = ColorPrimitives.gold100
    val statusSuccessFg = ColorPrimitives.green700
    val statusSuccessBg = ColorPrimitives.green100
    val statusWarningFg = ColorPrimitives.amber700
    val statusWarningBg = ColorPrimitives.amber100
    val statusDangerFg = ColorPrimitives.red700
    val statusDangerBg = ColorPrimitives.red100
    val statusInfoFg = ColorPrimitives.blue700
    val statusInfoBg = ColorPrimitives.blue100
    val statusNeutralFg = ColorPrimitives.neutral700
    val statusNeutralBg = ColorPrimitives.neutral100
}
