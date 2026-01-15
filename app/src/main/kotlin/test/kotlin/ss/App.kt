package test.kotlin.ss

import androidx.compose.foundation.text.BasicText
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() {
    val times: Times = FinalTimes
    val now = times.now()
    println("now: $now")
    application {
        Window(onCloseRequest = ::exitApplication) {
            BasicText(text = "now: $now")
        }
    }
}
