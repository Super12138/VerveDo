package cn.super12138.todo.utils

import android.content.Context
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.SharedPreferencesMigration
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStore
import cn.super12138.todo.constants.Constants

val Context.dataStore by preferencesDataStore(
    name = Constants.SP_NAME,
    produceMigrations = { context ->
        listOf(
            SharedPreferencesMigration(
                context = context,
                sharedPreferencesName = Constants.SP_NAME,
            )
        )
    },
    // 文件损坏后自动使用空文件修复
    corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() }
)
