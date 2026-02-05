package test.kotlin.ss

import androidx.compose.foundation.text.BasicText
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() {
    val times: Times = FinalTimes
    val logger: Logger = FinalLogger
    val now = times.now()
    logger.debug("now: $now")
    logger.warning("error: test")
    application {
        Window(onCloseRequest = ::exitApplication) {
            BasicText(text = "now: $now")
        }
    }
}
