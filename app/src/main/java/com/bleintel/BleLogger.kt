package com.bleintel
import java.io.File

class BleLogger(private val file: File) {
    fun log(msg: String) {
        file.appendText("${System.currentTimeMillis()},$msg\n")
    }
}
