package com.chikivision.aibridge.di

import com.chikivision.aibridge.data.local.database.DatabaseDriverFactory
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModule: Module = module {
    // توفير الـ SqlDriver للـ iOS
    single { DatabaseDriverFactory().createDriver() }
}