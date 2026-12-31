// region reporter
data class ExitRecord(val reason: String, val description: String?)

private const val LAST_EXIT = "last_exit"

// A crash reporter that runs inside the process that it observes.
class NaiveCrashReporter(private val process: FakeProcess) {
    fun install() {
        val oldHandler = process.defaultHandler
        process.defaultHandler = { e ->
            process.disk.files[LAST_EXIT] = ExitRecord("crash", e.message)
            // If the old handler is KillApplicationHandler, it kills the process. So the write comes first.
            oldHandler(e)
        }
    }

    // The next process reads the record. The read clears it, so that the app reports each exit one time.
    fun lastExit(): ExitRecord? = process.disk.files.remove(LAST_EXIT)
}
// endregion
