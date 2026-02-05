package test.kotlin.ss

internal object FinalLogger : Logger {
    override fun debug(message: String) {
        // noop
    }

    override fun warning(message: String) {
        // noop
    }
}
