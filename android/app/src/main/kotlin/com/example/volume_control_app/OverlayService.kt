// android/app/src/main/kotlin/com/example/your_app_name/OverlayService.kt
// Replace 'com.example.your_app_name' with your actual package name

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.view.WindowManager
import android.view.View
import android.widget.LinearLayout
import android.widget.Button
import android.media.AudioManager
import android.view.Gravity
import android.graphics.PixelFormat
import android.graphics.Color
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build

class OverlayService : Service() {
    private var windowManager: WindowManager? = null
    private var overlayView: View? = null

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onCreate() {
        super.onCreate()

        // Start as foreground service for persistence on low-RAM devices
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channelId = "overlay_channel"
            val channel = NotificationChannel(channelId, "Overlay Service", NotificationManager.IMPORTANCE_LOW)
            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager.createNotificationChannel(channel)

            val notification: Notification = Notification.Builder(this, channelId)
                .setContentTitle("Volume Overlay")
                .setContentText("Running in background")
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .build()

            startForeground(1, notification)
        }

        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            setBackgroundColor(Color.argb(128, 0, 0, 0)) // Semi-transparent background for visibility
            setPadding(8, 8, 8, 8)
        }

        val volUp = Button(this).apply {
            text = "▲" // Unicode for up icon
            textSize = 24f
            setTextColor(Color.WHITE)
            background = null // No button background, just the icon text
            setOnClickListener {
                val am = getSystemService(AUDIO_SERVICE) as AudioManager
                am.adjustVolume(AudioManager.ADJUST_RAISE, AudioManager.FLAG_SHOW_UI)
            }
        }

        val volDown = Button(this).apply {
            text = "▼" // Unicode for down icon
            textSize = 24f
            setTextColor(Color.WHITE)
            background = null // No button background, just the icon text
            setOnClickListener {
                val am = getSystemService(AUDIO_SERVICE) as AudioManager
                am.adjustVolume(AudioManager.ADJUST_LOWER, AudioManager.FLAG_SHOW_UI)
            }
        }

        layout.addView(volUp)
        layout.addView(volDown)

        overlayView = layout

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        )
        params.gravity = Gravity.RIGHT or Gravity.CENTER_VERTICAL

        windowManager?.addView(overlayView, params)
    }

    override fun onDestroy() {
        super.onDestroy()
        if (overlayView != null) {
            windowManager?.removeView(overlayView)
            overlayView = null
        }
    }
}