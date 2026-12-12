package com.tz.chitfund.core.composable

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.LiveRegionMode
import com.tz.chitfund.core.theme.AppColors

/** Tones from the Figma "Status chip" component set (3:119). */
enum class AppStatusTone { Success, Warning, Danger, Info, Neutral, Accent, Brand }

@Immutable
internal data class AppToneColors(
    val background: Color,
    val content: Color,
)

internal fun appToneColors(tone: AppStatusTone): AppToneColors =
    when (tone) {
        AppStatusTone.Success -> AppToneColors(AppColors.statusSuccessBg, AppColors.statusSuccessFg)
        AppStatusTone.Warning -> AppToneColors(AppColors.statusWarningBg, AppColors.statusWarningFg)
        AppStatusTone.Danger -> AppToneColors(AppColors.statusDangerBg, AppColors.statusDangerFg)
        AppStatusTone.Info -> AppToneColors(AppColors.statusInfoBg, AppColors.statusInfoFg)
        AppStatusTone.Neutral -> AppToneColors(AppColors.statusNeutralBg, AppColors.statusNeutralFg)
        AppStatusTone.Accent -> AppToneColors(AppColors.accentSubtle, AppColors.accentStrong)
        AppStatusTone.Brand -> AppToneColors(AppColors.bgBrandSubtle, AppColors.textBrand)
    }

/** Tones from the Figma "Alert" component set (3:147). */
enum class AppAlertTone { Info, Success, Warning, Danger }

internal fun appAlertToneColors(tone: AppAlertTone): AppToneColors =
    when (tone) {
        AppAlertTone.Info -> appToneColors(AppStatusTone.Info)
        AppAlertTone.Success -> appToneColors(AppStatusTone.Success)
        AppAlertTone.Warning -> appToneColors(AppStatusTone.Warning)
        AppAlertTone.Danger -> appToneColors(AppStatusTone.Danger)
    }

internal fun appAlertIcon(tone: AppAlertTone): ImageVector =
    when (tone) {
        AppAlertTone.Info -> AppIcons.Info
        AppAlertTone.Success -> AppIcons.Check
        AppAlertTone.Warning, AppAlertTone.Danger -> AppIcons.AlertTriangle
    }

/** Warning and danger interrupt (web role=alert); info and success are announced politely. */
internal fun appAlertLiveRegion(tone: AppAlertTone): LiveRegionMode =
    when (tone) {
        AppAlertTone.Warning, AppAlertTone.Danger -> LiveRegionMode.Assertive
        AppAlertTone.Info, AppAlertTone.Success -> LiveRegionMode.Polite
    }
