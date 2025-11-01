package co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.components

import android.content.Context
import android.content.res.Configuration
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.R
import java.util.Locale

object LocaleHelper {
    fun setLocale(context: Context, language: String): Context {
        val locale = when (language) {
            context.getString(R.string.spanish) -> Locale("es")
            context.getString(R.string.english) -> Locale("en")
            else -> Locale.getDefault()
        }

        Locale.setDefault(locale)
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)

        return context.createConfigurationContext(config)
    }
}