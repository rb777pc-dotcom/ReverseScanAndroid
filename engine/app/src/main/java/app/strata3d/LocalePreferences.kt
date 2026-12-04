package app.strata3d

import android.content.Context
import android.content.res.Configuration
import java.util.Locale

object LocalePreferences {
    private const val PREFS = "reversescan_preferences"
    private const val KEY_LANGUAGE = "language"
    private val SUPPORTED_LANGUAGES = setOf("ru", "en", "de")

    // A saved user choice always wins. On first launch, follow the device language
    // when supported; otherwise use English. No preference is written for this
    // automatic choice, so an explicit selection remains distinguishable and durable.
    fun selected(context: Context): String {
        val preferences = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val saved = preferences.getString(KEY_LANGUAGE, null)
        if (saved != null && saved in SUPPORTED_LANGUAGES) return saved

        val deviceLanguage = context.resources.configuration.locales
            .get(0)?.language?.lowercase(Locale.ROOT)
        return if (deviceLanguage != null && deviceLanguage in SUPPORTED_LANGUAGES) deviceLanguage else "en"
    }

    fun save(context: Context, language: String) {
        require(language in setOf("ru", "en", "de"))
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY_LANGUAGE, language).apply()
    }

    fun wrap(context: Context): Context {
        val locale = Locale.forLanguageTag(selected(context))
        Locale.setDefault(locale)
        val configuration = Configuration(context.resources.configuration)
        configuration.setLocale(locale)
        configuration.setLayoutDirection(locale)
        return context.createConfigurationContext(configuration)
    }
}
