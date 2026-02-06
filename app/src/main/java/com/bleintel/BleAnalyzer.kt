package com.bleintel
import kotlin.math.abs

class BleAnalyzer {
    private val history = mutableListOf<Int>()

    fun analyze(rssi: Int): Boolean {
        history.add(rssi)
        if(history.size < 10) return false
        val avg = history.takeLast(10).average()
        return abs(rssi - avg) > 15
    }
}
