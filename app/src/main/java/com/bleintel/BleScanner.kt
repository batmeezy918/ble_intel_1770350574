package com.bleintel
import android.bluetooth.*
import android.bluetooth.le.*

class BleScanner(val onDevice:(BluetoothDevice, Int)->Unit) {
    private val scanner = BluetoothAdapter.getDefaultAdapter().bluetoothLeScanner

    private val callback = object : ScanCallback() {
        override fun onScanResult(type: Int, result: ScanResult) {
            onDevice(result.device, result.rssi)
        }
    }

    fun start() { scanner.startScan(callback) }
    fun stop() { scanner.stopScan(callback) }
}
