import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class FakesTest {
    private val looper = FakeMainLooper()
    private val ran = mutableListOf<String>()

    @Test
    fun looper_runsMessagesInOrderOfWhen_andMessagesWithSameWhenInPostOrder() {
        looper.postDelayed(20) { ran += "C" }
        looper.post { ran += "A" }
        looper.post { ran += "B" }
        looper.advanceBy(20)
        while (looper.hasDueMessage()) looper.runNext()
        assertEquals(listOf("A", "B", "C"), ran)
    }

    @Test
    fun looper_hasDueMessage_onlyWhenClockReachesWhen() {
        looper.postDelayed(100) { }
        assertFalse(looper.hasDueMessage())
        looper.advanceBy(99)
        assertFalse(looper.hasDueMessage())
        looper.advanceBy(1)
        assertTrue(looper.hasDueMessage())
    }

    @Test
    fun worker_keepsJob_untilTestRunsIt() {
        val worker = ScriptedWorker()
        worker.submit { ran += "job" }
        assertEquals(1, worker.pendingJobs)
        assertEquals(emptyList<String>(), ran)
        worker.runNext()
        assertEquals(0, worker.pendingJobs)
        assertEquals(listOf("job"), ran)
    }
}
