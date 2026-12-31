import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class FakeProcessTest {
    private val process = FakeProcess(FakeDisk())
    private var handled: Throwable? = null

    init {
        process.defaultHandler = { handled = it }
    }

    @Test
    fun fakeProcess_runsDefaultHandler_andEnds_onCrash() {
        val e = IllegalStateException("boom")
        process.crash(e)
        assertSame(e, handled)
        assertFalse(process.isAlive)
    }

    @Test
    fun fakeProcess_runsNoHandler_afterKill() {
        process.kill()
        assertFalse(process.isAlive)
        assertThrows<IllegalStateException> { process.crash(IllegalStateException("boom")) }
        assertNull(handled)
    }
}
