package test.kotlin.ss

import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

internal object FinalTimes : Times {
    private var index = 0L

    override fun now(): Duration {
        return index++.milliseconds
    }
}
