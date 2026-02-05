package test.kotlin.ss

internal object FinalLogger : Logger {
    override fun debug(message: String) {
        System.out.println(message)
    }

    override fun warning(message: String) {
        System.err.println(message)
    }
}
