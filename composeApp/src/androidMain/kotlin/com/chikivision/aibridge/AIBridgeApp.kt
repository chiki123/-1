package com.chikivision.aibridge

import android.app.Application
import com.chikivision.aibridge.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class AIBridgeApp : Application() {
    override fun onCreate() {
        super.onCreate()

        // تشغيل Koin
        initKoin {
            androidLogger()
            androidContext(this@AIBridgeApp)
        }
    }
}