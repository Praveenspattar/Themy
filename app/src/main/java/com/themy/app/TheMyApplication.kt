package com.themy.app

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

/**
 * Application class — singleton entry point.
 *
 * We create the DataStore here as a property delegate on Context.
 * Using `preferencesDataStore` at the top level (not inside a function)
 * ensures only ONE DataStore instance is created for the entire app lifetime.
 * Creating multiple DataStore instances for the same file causes exceptions.
 */
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "theme_preferences")

class TheMyApplication : Application() {
    // No extra setup needed — DataStore is lazy-initialized on first access.
}
