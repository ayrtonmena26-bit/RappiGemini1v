package com.rappicalc.peru

import android.content.Intent
import android.provider.Settings
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class RappiNotificationListener : NotificationListenerService() {

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        val pkg = sbn?.packageName ?: return
        if (!pkg.contains("rappi", ignoreCase = true)) return

        val extras = sbn.notification?.extras ?: return
        val title = extras.getCharSequence("android.title")?.toString().orEmpty()
        val text = extras.getCharSequence("android.text")?.toString().orEmpty()
        val combined = "$title $text"

        val payout = Regex("""(?:S/?\s*)(\d+(?:[.,]\d+)?)""")
            .find(combined)
            ?.groupValues?.getOrNull(1)
            ?.replace(",", ".")
            ?.toDoubleOrNull() ?: return

        val km = Regex("""(\d+(?:[.,]\d+)?)\s*km""", RegexOption.IGNORE_CASE)
            .find(combined)
            ?.groupValues?.getOrNull(1)
            ?.replace(",", ".")
            ?.toDoubleOrNull() ?: return

        val summary = RappiCalculator.evaluate(payout, km)
        if (Settings.canDrawOverlays(this)) {
            val intent = Intent(this, OverlayService::class.java).apply {
                putExtra(OverlayService.EXTRA_TEXT, summary)
            }
            startService(intent)
        }
    }
}
