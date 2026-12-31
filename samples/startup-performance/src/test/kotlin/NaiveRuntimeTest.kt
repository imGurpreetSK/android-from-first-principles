import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class NaiveRuntimeTest {
    @Test
    fun coldStart_compilesMethod_afterThresholdCalls() {
        val counts = NaiveRuntime(jitThreshold = 2).coldStart(listOf("m1", "m1", "m1"))
        assertEquals(CallCounts(interpreted = 2, compiled = 1), counts)
    }

    @Test
    fun coldStart_countsEachMethodSeparately() {
        // m1 gets 3 calls and m2 gets 2 calls. Only the third call of m1 runs compiled code.
        val counts = NaiveRuntime(jitThreshold = 2).coldStart(listOf("m1", "m2", "m1", "m2", "m1"))
        assertEquals(CallCounts(interpreted = 4, compiled = 1), counts)
    }

    // region flaw
    @Test
    fun jitOnly_secondColdStart_interpretsSameCallsAsFirst() {
        val runtime = NaiveRuntime(jitThreshold = 2)
        // The startup path calls 5 methods, 3 times each.
        val path = List(3) { listOf("m1", "m2", "m3", "m4", "m5") }.flatten()

        val first = runtime.coldStart(path)
        val second = runtime.coldStart(path)

        // In each cold start, the interpreter runs the first 2 calls of each method.
        assertEquals(CallCounts(interpreted = 10, compiled = 5), first)
        assertEquals(first, second)
    }
    // endregion
}
