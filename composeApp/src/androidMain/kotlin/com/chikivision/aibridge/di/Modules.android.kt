package com.chikivision.aibridge.di

import com.chikivision.aibridge.data.local.database.DatabaseDriverFactory
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModule: Module = module {
    // توفير الـ SqlDriver للأندرويد
    single {
        // نمرر androidContext() للـ Factory الذي أنشأناه سابقاً
        DatabaseDriverFactory(androidContext()).createDriver()
    }
}