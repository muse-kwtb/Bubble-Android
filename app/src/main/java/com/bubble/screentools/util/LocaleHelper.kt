package com.bubble.screentools.util

import android.content.Context
import android.content.res.Configuration
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import java.util.Locale

/**
 * Chinese-only build: the interface language is always Simplified Chinese,
 * regardless of any previously saved language preference.
 * Translation feature target languages are unaffected.
 */
object LocaleHelper {

    const val LANG_CHINESE = "zh"

    fun resolveLanguageTag(langCode: String): String = "zh-CN"

    fun applyAppLocale(langCode: String) {
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags("zh-CN"))
    }

    fun wrapContext(base: Context, langCode: String): Context {
        val locale = Locale.SIMPLIFIED_CHINESE
        val config = Configuration(base.resources.configuration)
        config.setLocale(locale)
        config.setLayoutDirection(locale)
        return base.createConfigurationContext(config)
    }
}
