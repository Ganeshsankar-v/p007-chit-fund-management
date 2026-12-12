package com.tz.chitfund.core.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.tz.chitfund.core.locale.AppLanguage
import kotlin.test.Test
import kotlin.test.assertEquals

class AppThemeTokensTest {
    private val inter = FontFamily.SansSerif
    private val tamil = FontFamily.Serif

    @Test
    fun semanticColoursMatchTheFigmaVariables() {
        assertEquals(Color(0xFF1E3A73), AppColors.actionPrimary)
        assertEquals(Color(0xFFFFFFFF), AppColors.textOnBrand)
        assertEquals(Color(0xFF111827), AppColors.textPrimary)
        assertEquals(Color(0xFFD1D5DB), AppColors.borderStrong)
        assertEquals(Color(0xFF3D62AD), AppColors.borderFocus)
        assertEquals(Color(0xFFB91C1C), AppColors.statusDangerFg)
        assertEquals(Color(0xFFF9FAFB), AppColors.bgCanvas)
        assertEquals(Color(0xFF8A5A12), AppColors.accentStrong)
    }

    @Test
    fun spacingAndRadiusScalesMatchTheFigmaVariables() {
        assertEquals(
            listOf(0, 4, 8, 12, 16, 20, 24, 32, 40, 48, 64).map { it.dp },
            with(AppSpacing) { listOf(none, s1, s2, s3, s4, s5, s6, s8, s10, s12, s16) },
        )
        assertEquals(
            listOf(0, 6, 10, 14, 20, 999).map { it.dp },
            with(AppRadius) { listOf(none, sm, md, lg, xl, full) },
        )
    }

    @Test
    fun englishUsesInterWithTheBaseLineHeights() {
        val type = appTypography(AppLanguage.EN, inter, tamil)

        assertEquals(inter, type.body.fontFamily)
        assertEquals(16.sp, type.body.fontSize)
        assertEquals(24.sp, type.body.lineHeight)
        assertEquals(FontWeight.Bold, type.display.fontWeight)
        assertEquals(48.sp, type.display.lineHeight)
        assertEquals((-0.01).em, type.h1.letterSpacing)
        assertEquals(0.04.em, type.overline.letterSpacing)
        assertEquals(FontWeight.Medium, type.label.fontWeight)
    }

    @Test
    fun tamilUsesNotoSansTamilWithTallerLineHeights() {
        val type = appTypography(AppLanguage.TA, inter, tamil)

        assertEquals(tamil, type.body.fontFamily)
        assertEquals(16.sp, type.body.fontSize)
        assertEquals(28.sp, type.body.lineHeight)
        assertEquals(56.sp, type.display.lineHeight)
        assertEquals(46.sp, type.h1.lineHeight)
        assertEquals(20.sp, type.caption.lineHeight)
    }

    @Test
    fun amountsStayInInterWithUnchangedLineHeightsInTamil() {
        val type = appTypography(AppLanguage.TA, inter, tamil)

        assertEquals(inter, type.amountL.fontFamily)
        assertEquals(28.sp, type.amountL.fontSize)
        assertEquals(36.sp, type.amountL.lineHeight)
        assertEquals(inter, type.amountM.fontFamily)
        assertEquals(24.sp, type.amountM.lineHeight)
    }

    @Test
    fun materialMappingUsesTheDesignTokens() {
        val scheme = appColorScheme()
        val material = appTypography(AppLanguage.EN, inter, tamil).toMaterial()

        assertEquals(AppColors.actionPrimary, scheme.primary)
        assertEquals(AppColors.bgSurface, scheme.surface)
        assertEquals(AppColors.statusDangerFg, scheme.error)
        assertEquals(16.sp, material.bodyLarge.fontSize)
        assertEquals(FontWeight.Medium, material.labelLarge.fontWeight)
    }
}
