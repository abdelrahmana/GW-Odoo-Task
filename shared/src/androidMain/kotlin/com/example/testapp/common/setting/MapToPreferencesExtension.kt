package com.crossplatform.settings

import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.mutablePreferencesOf

fun Map<Preferences.Key<*>, Any?>.toPreferences(): Preferences =
    mutablePreferencesOf()
        .apply {
            forEach { (key, value) ->
                @Suppress("UNCHECKED_CAST")
                this[key as Preferences.Key<Any?>] = value
            }
        }.toPreferences()
