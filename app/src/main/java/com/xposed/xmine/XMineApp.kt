package com.xposed.xmine

import android.app.Application
import android.content.Context

/**
 *
 * @author zhangzhipeng
 * @date 2023/11/6
 */
class XMineApp : Application() {

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(base)
    }

    override fun onCreate() {
        super.onCreate()
    }
}
