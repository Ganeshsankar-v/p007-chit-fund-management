package com.tz.chitfund.core.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.tz.chitfund.core.locale.AppLanguage

/**
 * Text styles from the Figma typography variables (file PymRUITRcR7EKNHBNGx2VN, Foundations 4:118),
 * mirrored from apps/web/src/app/tokens.css (TASK-010). Tamil uses Noto Sans Tamil with the taller
 * Tamil line heights; amounts stay in Inter in both languages. Web-only table styles are not included.
 */
@Immutable
data class AppTypography(
    val display: TextStyle,
    val h1: TextStyle,
    val h2: TextStyle,
    val h3: TextStyle,
    val h4: TextStyle,
    val body: TextStyle,
    val bodyStrong: TextStyle,
    val supporting: TextStyle,
    val label: TextStyle,
    val button: TextStyle,
    val caption: TextStyle,
    val overline: TextStyle,
    val amountL: TextStyle,
    val amountM: TextStyle,
)

private val TrackingTight = (-0.01).em
private val TrackingWide = 0.04.em

private class StyleSpec(
    val weight: FontWeight,
    val size: Int,
    val lineHeight: Int,
    val tamilLineHeight: Int,
    val tracking: TextUnit = TextUnit.Unspecified,
)

private val DisplaySpec = StyleSpec(FontWeight.Bold, 40, 48, 56, TrackingTight)
private val H1Spec = StyleSpec(FontWeight.SemiBold, 32, 40, 46, TrackingTight)
private val H2Spec = StyleSpec(FontWeight.SemiBold, 24, 32, 36, TrackingTight)
private val H3Spec = StyleSpec(FontWeight.SemiBold, 20, 28, 32)
private val H4Spec = StyleSpec(FontWeight.SemiBold, 18, 24, 28)
private val BodySpec = StyleSpec(FontWeight.Normal, 16, 24, 28)
private val BodyStrongSpec = StyleSpec(FontWeight.SemiBold, 16, 24, 28)
private val SupportingSpec = StyleSpec(FontWeight.Normal, 14, 20, 24)
private val LabelSpec = StyleSpec(FontWeight.Medium, 14, 20, 24)
private val ButtonSpec = StyleSpec(FontWeight.SemiBold, 16, 24, 28)
private val CaptionSpec = StyleSpec(FontWeight.Normal, 12, 16, 20)
private val OverlineSpec = StyleSpec(FontWeight.SemiBold, 12, 16, 20, TrackingWide)
private val AmountLSpec = StyleSpec(FontWeight.Bold, 28, 36, 36, TrackingTight)
private val AmountMSpec = StyleSpec(FontWeight.SemiBold, 18, 24, 24)

private fun StyleSpec.toStyle(
    family: FontFamily,
    tamil: Boolean,
) = TextStyle(
    fontFamily = family,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = (if (tamil) tamilLineHeight else lineHeight).sp,
    letterSpacing = tracking,
)

/** Builds the type scale for [language]. Pure, so it is unit-tested without a composition. */
fun appTypography(
    language: AppLanguage,
    interFamily: FontFamily,
    tamilFamily: FontFamily,
): AppTypography {
    val tamil = language == AppLanguage.TA
    val text = if (tamil) tamilFamily else interFamily
    return AppTypography(
        display = DisplaySpec.toStyle(text, tamil),
        h1 = H1Spec.toStyle(text, tamil),
        h2 = H2Spec.toStyle(text, tamil),
        h3 = H3Spec.toStyle(text, tamil),
        h4 = H4Spec.toStyle(text, tamil),
        body = BodySpec.toStyle(text, tamil),
        bodyStrong = BodyStrongSpec.toStyle(text, tamil),
        supporting = SupportingSpec.toStyle(text, tamil),
        label = LabelSpec.toStyle(text, tamil),
        button = ButtonSpec.toStyle(text, tamil),
        caption = CaptionSpec.toStyle(text, tamil),
        overline = OverlineSpec.toStyle(text, tamil),
        amountL = AmountLSpec.toStyle(interFamily, tamil = false),
        amountM = AmountMSpec.toStyle(interFamily, tamil = false),
    )
}
