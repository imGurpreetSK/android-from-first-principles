import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Test

class NaiveIdleWaiterTest {
    // region setup
    private val looper = FakeMainLooper()
    private val worker = ScriptedWorker()
    private val screen = GreetingScreen(looper, worker)
    private val waiter = NaiveIdleWaiter(looper)
    // endregion

    @Test
    fun waitForIdle_runsDueMessages_andMessagesThatTheyPost() {
        val ran = mutableListOf<String>()
        looper.post {
            ran += "A"
            looper.post { ran += "C" }
        }
        looper.post { ran += "B" }
        waiter.waitForIdle()
        assertEquals(listOf("A", "B", "C"), ran)
    }

    @Test
    fun waitForIdle_doesNotRunMessage_thatIsDueLater() {
        var ran = false
        looper.postDelayed(100) { ran = true }
        waiter.waitForIdle()
        assertFalse(ran)
    }

    // region manual
    @Test
    fun click_showsHello_whenTestRunsWorkerJobBeforeWait() {
        screen.click()
        worker.runNext()
        waiter.waitForIdle()
        assertEquals("Hello", screen.label)
    }
    // endregion
}
