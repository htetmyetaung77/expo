package com.seven.crown.util

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

fun Context.openUrl(url: String) {
    try {
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(this, "No app can open this link", Toast.LENGTH_SHORT).show()
    }
}

fun Context.copyText(label: String, text: String) {
    val clipboard = getSystemService(ClipboardManager::class.java)
    clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
    Toast.makeText(this, "Copied", Toast.LENGTH_SHORT).show()
}

/** Sends [text] to [targetPackage] when it is installed, otherwise shows the system share sheet. */
fun Context.shareText(text: String, targetPackage: String? = null) {
    val send = Intent(Intent.ACTION_SEND)
        .setType("text/plain")
        .putExtra(Intent.EXTRA_TEXT, text)
    if (targetPackage != null && isPackageInstalled(targetPackage)) {
        startActivity(send.setPackage(targetPackage))
    } else {
        startActivity(Intent.createChooser(send, "Share referral link"))
    }
}

private fun Context.isPackageInstalled(packageName: String): Boolean =
    runCatching { packageManager.getPackageInfo(packageName, 0) }.isSuccess
