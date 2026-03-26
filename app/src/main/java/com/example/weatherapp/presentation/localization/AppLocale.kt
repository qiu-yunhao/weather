package com.example.weatherapp.presentation.localization

import java.util.Locale

object AppLocale {
    fun currentLanguageCode(): String {
        return if (Locale.getDefault().language.startsWith("zh")) "zh" else "en"
    }
}
