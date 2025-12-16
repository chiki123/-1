package com.chikivision.aibridge.di

import com.chikivision.aibridge.data.repository.LessonRepositoryImpl
import com.chikivision.aibridge.database.AppDatabase
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

// 1. تعريف دالة لتشغيل Koin (سنستدعيها من Android و iOS)
fun initKoin(appDeclaration: KoinAppDeclaration = {}) = startKoin {
    appDeclaration()
    modules(platformModule, appModule)
}

// 2. الموديول الأساسي المشترك
val appModule = module {
    // توفير نسخة واحدة من قاعدة البيانات (Singleton)
    // get() هنا ستبحث عن SqlDriver الذي سنوفره في platformModule
    single { AppDatabase(get()) }

    // توفير الـ Repository
    // get() هنا ستبحث عن AppDatabase المعرفة أعلاه
    single { LessonRepositoryImpl(get()) }
}

// 3. نتوقع وجود موديول خاص بالمنصة (سيوفر الـ SqlDriver)
expect val platformModule: Module