package com.chikivision.aibridge

import platform.UIKit.UIDevice

class IOSPlatform: Platform {
    // نستخدم UIDevice لجلب اسم النظام وإصداره
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

actual fun getPlatform(): Platform = IOSPlatform()