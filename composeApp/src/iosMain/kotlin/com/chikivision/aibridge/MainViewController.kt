package com.chikivision.aibridge

import androidx.compose.ui.window.ComposeUIViewController
import com.chikivision.aibridge.di.initKoin
import platform.UIKit.UIViewController

// هذه الدالة هي الجسر الذي يستخدمه Swift لعرض التطبيق
@Suppress("unused", "FunctionName")
fun MainViewController(): UIViewController {
    // محاولة تشغيل Koin (حقن التبعيات) عند بدء iOS
    try {
        initKoin()
    } catch (e: Exception) {
        // نتجاهل الخطأ إذا كان Koin يعمل بالفعل
    }

    return ComposeUIViewController { App() }
}