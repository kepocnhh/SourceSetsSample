package test.kotlin.ss

import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

internal object FinalTimes : Times {
    override fun now(): Duration {
        return System.currentTimeMillis().milliseconds
    }
}
