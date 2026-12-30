package com.rappicalc.peru

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 64, 48, 48)
        }

        val title = TextView(this).apply {
            text = "RappiCalc Peru (S/ por km)"
            textSize = 22f
        }

        val payoutInput = EditText(this).apply {
            hint = "Pago estimado (S/)"
        }

        val kmInput = EditText(this).apply {
            hint = "Distancia (km)"
        }

        val calcButton = Button(this).apply {
            text = "Calcular y mostrar overlay"
        }

        val overlayPermButton = Button(this).apply {
            text = "Permiso superposición (Overlay)"
        }

        val notifPermButton = Button(this).apply {
            text = "Permiso notificaciones"
        }

        val resultText = TextView(this).apply {
            text = "Esperando cálculo..."
            setPadding(0, 32, 0, 0)
        }

        calcButton.setOnClickListener {
            val payout = payoutInput.text.toString().toDoubleOrNull() ?: 0.0
            val km = kmInput.text.toString().toDoubleOrNull() ?: 0.0
            val summary = RappiCalculator.evaluate(payout, km)
            resultText.text = summary

            if (Settings.canDrawOverlays(this)) {
                val intent = Intent(this, OverlayService::class.java).apply {
                    putExtra(OverlayService.EXTRA_TEXT, summary)
                }
                startService(intent)
            }
        }

        overlayPermButton.setOnClickListener {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")
            )
            startActivity(intent)
        }

        notifPermButton.setOnClickListener {
            startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
        }

        root.addView(title)
        root.addView(payoutInput)
        root.addView(kmInput)
        root.addView(calcButton)
        root.addView(overlayPermButton)
        root.addView(notifPermButton)
        root.addView(resultText)

        setContentView(root)
    }
}
