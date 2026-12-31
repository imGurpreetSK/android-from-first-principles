// region disk
// A stand-in for the files of the app. The map outlives each process, as files on a disk do.
class FakeDisk {
    val files = mutableMapOf<String, ExitRecord>()
}
// endregion

// region process
// A stand-in for an app process. The default handler is in the memory of the process.
class FakeProcess(val disk: FakeDisk) {
    var isAlive = true
        private set

    // RuntimeInit sets KillApplicationHandler as the default handler, and it kills the process. In the stand-in, crash() ends the process.
    var defaultHandler: (Throwable) -> Unit = {}

    // An uncaught exception runs the handler chain. Then the process ends.
    fun crash(e: Throwable) {
        check(isAlive) { "The process is dead" }
        defaultHandler(e)
        isAlive = false
    }

    // A stand-in for SIGKILL from lmkd or for an ANR kill. No code of the process runs, so no handler runs.
    fun kill() {
        isAlive = false
    }
}
// endregion
