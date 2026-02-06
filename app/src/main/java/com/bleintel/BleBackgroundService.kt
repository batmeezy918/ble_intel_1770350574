package com.bleintel
import android.app.*
import android.content.Intent
import android.os.IBinder

class BleBackgroundService : Service() {

    override fun onStartCommand(i: Intent?, f: Int, id: Int): Int {
        val notif = Notification.Builder(this)
            .setContentTitle("BLE Intel Running")
            .setSmallIcon(android.R.drawable.stat_sys_data_bluetooth)
            .build()
        startForeground(1, notif)

        val log = BleLogger(filesDir.resolve("ble.log"))
        val analyzer = BleAnalyzer()

        BleScanner { dev, rssi ->
            log.log("${dev.address},$rssi")
            if(analyzer.analyze(rssi)) {
                log.log("ANOMALY:${dev.address}")
            }
        }.start()

        return START_STICKY
    }

    override fun onBind(i: Intent?): IBinder? = null
}
