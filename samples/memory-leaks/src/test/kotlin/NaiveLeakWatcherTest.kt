import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class NaiveLeakWatcherTest {
    private val heap = FakeHeap()
    private val watcher = NaiveLeakWatcher(heap)

    // region leak
    @Test
    fun watcher_reportsLeak_whenStaticFieldHoldsActivity() {
        val a1 = heap.allocate(FakeActivity("A1"))
        heap.roots += a1 // A static field keeps A1.
        watcher.watch(a1)
        heap.gc()
        assertTrue(a1 in heap)
        assertEquals(listOf(a1), watcher.leaks)
    }
    // endregion

    // region flaw
    @Test
    fun naiveWatcher_reportsLeak_whenNoGcRanAfterDestroy() {
        val a1 = heap.allocate(FakeActivity("A1"))
        heap.roots += a1 // While A1 runs, the framework keeps it.
        // A configuration change destroys A1 and creates A2. Then nothing keeps A1.
        heap.roots -= a1
        heap.roots += heap.allocate(FakeActivity("A2"))
        watcher.watch(a1)
        assertEquals(listOf(a1), watcher.leaks)
        // The next GC frees A1, so the report was false.
        heap.gc()
        assertFalse(a1 in heap)
    }
    // endregion
}
