package com.modeltester.app.util

import android.content.Context
import android.content.SharedPreferences

class ModelPreferences(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("model_tester_prefs", Context.MODE_PRIVATE)

    var modelPath: String
        get() = prefs.getString(KEY_MODEL_PATH, "") ?: ""
        set(value) = prefs.edit().putString(KEY_MODEL_PATH, value).apply()

    var threads: Int
        get() = prefs.getInt(KEY_THREADS, 4)
        set(value) = prefs.edit().putInt(KEY_THREADS, value).apply()

    var contextSize: Int
        get() = prefs.getInt(KEY_CONTEXT, 2048)
        set(value) = prefs.edit().putInt(KEY_CONTEXT, value).apply()

    companion object {
        private const val KEY_MODEL_PATH = "model_path"
        private const val KEY_THREADS = "threads"
        private const val KEY_CONTEXT = "context_size"
    }
}
