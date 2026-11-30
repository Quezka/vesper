package io.github.quezka.vesper.service

import android.app.AppOpsManager
import android.content.Context
import android.content.Intent
import android.os.Process

/**
 * Xiaomi's own permissions (MIUI/HyperOS): without "Show on lock screen" and "Open new windows while running in the
 * background" the clock can't come up over a locked phone, whatever Android itself allows.
 */
object Miui {
    private const val OP_BACKGROUND_START = 10021
    private const val OP_SHOW_WHEN_LOCKED = 10020

    fun isMiui(): Boolean = try {
        val get = Class.forName("android.os.SystemProperties").getMethod("get", String::class.java)
        (get.invoke(null, "ro.miui.ui.version.name") as? String).orEmpty().isNotEmpty()
    } catch (_: Exception) {
        false
    }

    private fun allowed(context: Context, op: Int): Boolean = try {
        val ops = context.getSystemService(AppOpsManager::class.java)
        val check = AppOpsManager::class.java.getMethod("checkOpNoThrow", Int::class.java, Int::class.java, String::class.java)
        check.invoke(ops, op, Process.myUid(), context.packageName) == AppOpsManager.MODE_ALLOWED
    } catch (_: Exception) {
        true // can't tell: don't nag
    }

    fun lockScreenAllowed(context: Context) = allowed(context, OP_SHOW_WHEN_LOCKED) && allowed(context, OP_BACKGROUND_START)

    /** Xiaomi's "Other permissions" page for this app. */
    fun permissionEditor(context: Context): Intent = Intent("miui.intent.action.APP_PERM_EDITOR")
        .setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity")
        .putExtra("extra_pkgname", context.packageName)
}
