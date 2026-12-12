package com.tz.chitfund.core.composable

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import com.tz.chitfund.core.locale.AppLanguage
import com.tz.chitfund.resources.Res
import com.tz.chitfund.resources.language_en
import com.tz.chitfund.resources.language_ta
import org.jetbrains.compose.resources.stringResource

/** EN / Tamil language switch (REQ-NFR-014). Stateless: the caller owns the selected language. */
@Composable
fun AppLanguageToggle(
    selected: AppLanguage,
    onSelect: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(modifier = modifier) {
        FilterChip(
            selected = selected == AppLanguage.EN,
            onClick = { onSelect(AppLanguage.EN) },
            label = { Text(stringResource(Res.string.language_en)) },
            modifier = Modifier.testTag(TEST_TAG_EN),
        )
        FilterChip(
            selected = selected == AppLanguage.TA,
            onClick = { onSelect(AppLanguage.TA) },
            label = { Text(stringResource(Res.string.language_ta)) },
            modifier = Modifier.testTag(TEST_TAG_TA),
        )
    }
}

const val TEST_TAG_EN = "language_toggle_en"
const val TEST_TAG_TA = "language_toggle_ta"
