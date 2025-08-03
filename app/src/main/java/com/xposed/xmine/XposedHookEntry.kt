package com.xposed.xmine

import com.zipper.xposed.base.LoggerTree
import com.zipper.xposed.base.findAndHookMethodReplace
import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.callbacks.XC_LoadPackage
import timber.log.Timber

/**
 *
 * @author zhangzhipeng
 * @date 2023/10/16
 */
class XposedHookEntry : IXposedHookLoadPackage {

    init {
        Timber.plant(LoggerTree())
    }

    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam) {
        val packageName = lpparam.packageName ?: return
        val processName = lpparam.processName
        val classLoader = lpparam.classLoader
        if (!XRuntime.init(lpparam)) {
            return
        }
        Timber.tag("Entry").d("handleLoadPackage $packageName $processName $classLoader")
        if (XRuntime.isModule) {
            Timber.tag("Entry").d("模块环境")
            lpparam.findAndHookMethodReplace("com.zipper.xposed.base.ModuleHelper", "ModuleHelper") {
                return@findAndHookMethodReplace true
            }
            return
        }
    }
}
