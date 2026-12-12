package com.tz.chitfund.core.locale

/** Languages supported by the app (REQ-NFR-014): English and Tamil. */
enum class AppLanguage(
    val tag: String,
) {
    EN("en"),
    TA("ta"),
    ;

    companion object {
        /** Returns the language for a tag such as `en` or `ta`, or null when unsupported. */
        fun fromTag(tag: String?): AppLanguage? = entries.firstOrNull { it.tag.equals(tag?.trim(), ignoreCase = true) }
    }
}
