package com.example.weatherapp.presentation.localization

enum class AppLanguage(
    val code: String,
    val languageTag: String
) {
    Chinese(code = "zh", languageTag = "zh"),
    English(code = "en", languageTag = "en");

    companion object {
        const val DEFAULT_CODE = "zh"

        fun fromCode(code: String?): AppLanguage {
            return entries.firstOrNull { it.code == code } ?: Chinese
        }
    }
}
