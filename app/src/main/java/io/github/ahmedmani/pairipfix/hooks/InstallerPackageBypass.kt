package io.github.ahmedmani.pairipfix.hooks

import com.highcapable.yukihookapi.hook.log.YLog
import io.github.ahmedmani.pairipfix.BaseHook

class InstallerPackageBypass : BaseHook() {
    private val PACKAGE_MANAGER = "android.app.ApplicationPackageManager"
    private val SOURCE_INFO = "android.content.pm.InstallSourceInfo"
    private val PLAY_STORE = "com.android.vending"

    override fun getName(): String = "InstallerPackageBypass"


    override fun onHook() {
        var success = false

        if (classExists(PACKAGE_MANAGER)) {
            success = hookReturnConstant(
                PACKAGE_MANAGER,
                "getInstallerPackageName",
                PLAY_STORE,
                String::class.java,
            )

            YLog.debug("[InstallerPackage] getInstallerPackageName hook result: $success")
        } else {
            YLog.error("[InstallerPackage] ApplicationPackageManager not found")
        }

        if (classExists(SOURCE_INFO)) {
            success = hookReturnConstant(SOURCE_INFO, "getInitiatingPackageName", PLAY_STORE)
            YLog.debug("[InstallerPackage] getInitiatingPackageName hook result: $success")

            success = hookReturnConstant(SOURCE_INFO, "getInstallingPackageName", PLAY_STORE)
            YLog.debug("[InstallerPackage] getInstallingPackageName hook result: $success")

            success = hookReturnConstant(SOURCE_INFO, "getUpdateOwnerPackageName", PLAY_STORE)
            YLog.debug("[InstallerPackage] getUpdateOwnerPackageName hook result: $success")
        } else {
            YLog.error("[InstallerPackage] InstallSourceInfo not found")
        }


    }
}