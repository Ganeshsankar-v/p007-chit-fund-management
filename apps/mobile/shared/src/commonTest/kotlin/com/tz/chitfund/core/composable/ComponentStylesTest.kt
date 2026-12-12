package com.tz.chitfund.core.composable

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.tz.chitfund.core.locale.AppLanguage
import com.tz.chitfund.core.theme.AppColors
import com.tz.chitfund.core.theme.appTypography
import kotlin.test.Test
import kotlin.test.assertEquals

class ComponentStylesTest {
    @Test
    fun buttonVariantsUseTheirFigmaFills() {
        assertEquals(
            AppButtonColors(AppColors.actionPrimary, AppColors.textOnBrand, AppColors.actionPrimary),
            appButtonColors(AppButtonVariant.Primary, enabled = true),
        )
        assertEquals(
            AppButtonColors(AppColors.actionSecondaryBg, AppColors.textPrimary, AppColors.borderStrong),
            appButtonColors(AppButtonVariant.Secondary, enabled = true),
        )
        assertEquals(
            AppButtonColors(Color.Transparent, AppColors.textBrand, Color.Transparent),
            appButtonColors(AppButtonVariant.Ghost, enabled = true),
        )
        assertEquals(
            AppButtonColors(AppColors.actionDanger, AppColors.textOnBrand, AppColors.actionDanger),
            appButtonColors(AppButtonVariant.Danger, enabled = true),
        )
    }

    @Test
    fun disabledButtonsUseDisabledFillExceptGhost() {
        val disabled = appButtonColors(AppButtonVariant.Primary, enabled = false)
        assertEquals(AppColors.actionDisabledBg, disabled.container)
        assertEquals(AppColors.textDisabled, disabled.content)

        val ghost = appButtonColors(AppButtonVariant.Ghost, enabled = false)
        assertEquals(Color.Transparent, ghost.container)
        assertEquals(AppColors.textDisabled, ghost.content)
    }

    @Test
    fun buttonSizesAndTextStylesFollowTheDesign() {
        val type = appTypography(AppLanguage.EN, FontFamily.SansSerif, FontFamily.Serif)

        assertEquals(44.dp, AppButtonSize.M.height)
        assertEquals(20.dp, AppButtonSize.M.paddingX)
        assertEquals(36.dp, AppButtonSize.S.height)
        assertEquals(12.dp, AppButtonSize.S.paddingX)
        assertEquals(type.button, appButtonTextStyle(AppButtonSize.M, type))
        assertEquals(type.label, appButtonTextStyle(AppButtonSize.S, type))
    }

    @Test
    fun fieldBorderReflectsErrorThenFocus() {
        assertEquals(AppFieldBorder(1.dp, AppColors.borderStrong), appFieldBorder(focused = false, isError = false))
        assertEquals(AppFieldBorder(2.dp, AppColors.borderFocus), appFieldBorder(focused = true, isError = false))
        assertEquals(AppFieldBorder(2.dp, AppColors.statusDangerFg), appFieldBorder(focused = true, isError = true))
    }

    @Test
    fun otpDigitKeepsOnlyTheLastDigitTyped() {
        assertEquals("7", sanitizeOtpDigit("7"))
        assertEquals("4", sanitizeOtpDigit("34"))
        assertEquals("5", sanitizeOtpDigit("a5b"))
        assertEquals("", sanitizeOtpDigit("x"))
        assertEquals("", sanitizeOtpDigit(""))
    }

    @Test
    fun statusChipTonesMapToStatusAndBrandColours() {
        assertEquals(
            AppToneColors(AppColors.statusSuccessBg, AppColors.statusSuccessFg),
            appToneColors(AppStatusTone.Success),
        )
        assertEquals(AppToneColors(AppColors.accentSubtle, AppColors.accentStrong), appToneColors(AppStatusTone.Accent))
        assertEquals(AppToneColors(AppColors.bgBrandSubtle, AppColors.textBrand), appToneColors(AppStatusTone.Brand))
        assertEquals(
            AppToneColors(AppColors.statusNeutralBg, AppColors.statusNeutralFg),
            appToneColors(AppStatusTone.Neutral),
        )
    }

    @Test
    fun alertToneSelectsIconColoursAndAnnouncement() {
        assertEquals(AppIcons.Info, appAlertIcon(AppAlertTone.Info))
        assertEquals(AppIcons.Check, appAlertIcon(AppAlertTone.Success))
        assertEquals(AppIcons.AlertTriangle, appAlertIcon(AppAlertTone.Warning))
        assertEquals(AppIcons.AlertTriangle, appAlertIcon(AppAlertTone.Danger))
        assertEquals(LiveRegionMode.Assertive, appAlertLiveRegion(AppAlertTone.Danger))
        assertEquals(LiveRegionMode.Polite, appAlertLiveRegion(AppAlertTone.Info))
        assertEquals(appToneColors(AppStatusTone.Warning), appAlertToneColors(AppAlertTone.Warning))
    }

    @Test
    fun checkboxColoursFollowState() {
        assertEquals(AppColors.bgSurface, appCheckboxColors(checked = false, enabled = true).box)
        assertEquals(AppColors.actionPrimary, appCheckboxColors(checked = true, enabled = true).box)
        val disabled = appCheckboxColors(checked = true, enabled = false)
        assertEquals(AppColors.actionDisabledBg, disabled.box)
        assertEquals(AppColors.textDisabled, disabled.label)
    }

    @Test
    fun navigationItemsHighlightTheSelection() {
        assertEquals(AppSelectableColors(AppColors.textBrand, AppColors.bgBrandSubtle), appBottomNavColors(true))
        assertEquals(AppSelectableColors(AppColors.textMuted, Color.Transparent), appBottomNavColors(false))
        assertEquals(AppSelectableColors(AppColors.textBrand, AppColors.actionPrimary), appTabColors(true))
        assertEquals(AppSelectableColors(AppColors.textSecondary, AppColors.bgSurface), appTabColors(false))
    }

    @Test
    fun stepperStatesUseFilledOrOutlinedDots() {
        assertEquals(appStepColors(AppStepState.Done), appStepColors(AppStepState.Current))
        assertEquals(AppColors.actionPrimary, appStepColors(AppStepState.Current).dot)
        val upcoming = appStepColors(AppStepState.Upcoming)
        assertEquals(AppColors.bgSurface, upcoming.dot)
        assertEquals(AppColors.textMuted, upcoming.dotContent)
        assertEquals(2.dp, upcoming.dotBorder)
        assertEquals(AppColors.textMuted, upcoming.label)
    }
}
