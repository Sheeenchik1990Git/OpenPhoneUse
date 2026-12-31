package com.phoneuse.i18n

import android.os.LocaleList
import java.util.Locale

/** Device-language selection for inline UI translations. */
object Lang {
    @Volatile var korean: Boolean = isKorean(Locale.getDefault())
    @Volatile var arabic: Boolean = isArabic(Locale.getDefault())
    @Volatile var russian: Boolean = isRussian(Locale.getDefault())

    fun update(locales: LocaleList) {
        val locale = locales.takeIf { !it.isEmpty }?.get(0) ?: Locale.getDefault()
        korean = isKorean(locale)
        arabic = isArabic(locale)
        russian = isRussian(locale)
    }

    fun isKorean(locale: Locale): Boolean = locale.language == "ko"
    fun isArabic(locale: Locale): Boolean = locale.language == "ar"
    fun isRussian(locale: Locale): Boolean = locale.language == "ru"

    val name: String get() = when {
        russian -> "Russian"
        korean -> "Korean"
        arabic -> "Arabic"
        else -> "English"
    }
    val tag: String get() = when {
        russian -> "ru"
        korean -> "ko"
        arabic -> "ar"
        else -> "en"
    }
}

/** Inline UI translation. Missing entries deliberately fall back to English. */
fun tr(en: String, ko: String): String = when {
    Lang.russian -> RussianStrings.translate(en)
    Lang.korean -> ko
    Lang.arabic -> ArabicStrings.translate(en)
    else -> en
}
