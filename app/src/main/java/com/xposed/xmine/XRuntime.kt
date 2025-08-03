package com.xposed.xmine

import com.zipper.xposed.base.runCatch
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam
import timber.log.Timber

/**
 *
 * @author zhangzhipeng
 * @date 2023/10/17
 */
object XRuntime {

    var classLoader: ClassLoader = ClassLoader.getSystemClassLoader()
        internal set

    var extClassLoader: ClassLoader? = null

    var packageName: String = ""
        internal set

    var processName: String = ""
        internal set

    var inHooked = false
        internal set

    val isModule: Boolean get() = packageName == BuildConfig.APPLICATION_ID

    fun init(loadPackageParam: LoadPackageParam): Boolean {
        if (inHooked) {
            return false
        }
        Timber.plant(Timber.DebugTree())
        packageName = loadPackageParam.packageName
        processName = loadPackageParam.processName
        classLoader = loadPackageParam.classLoader
        inHooked = true
        return true
    }

    /**
     * 本方法需要可能返回空，但强制返回空值
     */
    fun loadClass(name: String): Class<*> {
        val res = runCatch {
            classLoader.loadClass(name)
        }.getOrElse { extClassLoader?.loadClass(name) }

        // throw null point
        return res!!
    }
}
