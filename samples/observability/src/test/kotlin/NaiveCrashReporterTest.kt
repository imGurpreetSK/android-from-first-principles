import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Test

class NaiveCrashReporterTest {
    private val disk = FakeDisk()

    // region crash
    @Test
    fun naiveReporter_reportsCrash_atNextStart() {
        val process1 = FakeProcess(disk)
        NaiveCrashReporter(process1).install()
        process1.crash(IllegalStateException("boom"))

        val process2 = FakeProcess(disk)
        assertEquals(ExitRecord("crash", "boom"), NaiveCrashReporter(process2).lastExit())
    }
    // endregion

    // region breaking
    @Test
    fun naiveReporter_recordsNoExit_whenProcessIsKilled() {
        val process1 = FakeProcess(disk)
        NaiveCrashReporter(process1).install()
        // The kill runs no code of process 1, so the handler of the reporter does not run.
        process1.kill()

        val process2 = FakeProcess(disk)
        assertNull(NaiveCrashReporter(process2).lastExit())
    }
    // endregion

    @Test
    fun naiveReporter_callsOldHandler_onCrash() {
        val process = FakeProcess(disk)
        var handled: Throwable? = null
        process.defaultHandler = { handled = it }
        NaiveCrashReporter(process).install()
        val e = IllegalStateException("boom")
        process.crash(e)
        assertSame(e, handled)
    }
}
