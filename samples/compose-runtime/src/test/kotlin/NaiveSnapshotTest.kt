import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class NaiveSnapshotTest {
    @Test
    fun write_staysInSnapshot_untilApply() {
        val state = NaiveState("start")
        val snapshot = takeMutableSnapshot()
        snapshot.enter { state.value = "new" }

        assertEquals("start", state.value)
        assertEquals("new", snapshot.enter { state.value })

        snapshot.apply()
        assertEquals("new", state.value)
    }

    @Test
    fun snapshot_keepsValueOfItsStart_whenAnOpenSnapshotApplies() {
        val state = NaiveState("start")
        val writer = takeMutableSnapshot()
        val reader = takeMutableSnapshot()
        writer.enter { state.value = "new" }
        writer.apply()

        assertEquals("start", reader.enter { state.value })
    }

    @Test
    fun observers_getEachReadAndWriteInSnapshot() {
        val state = NaiveState(0)
        val reads = mutableListOf<NaiveState<*>>()
        val writes = mutableListOf<NaiveState<*>>()
        val snapshot = takeMutableSnapshot(readObserver = { reads += it }, writeObserver = { writes += it })
        snapshot.enter { state.value = state.value + 1 }

        assertEquals(listOf(state), reads)
        assertEquals(listOf(state), writes)
    }

    @Test
    fun apply_givesWrittenStatesToApplyObserver() {
        val written = NaiveState(0)
        val onlyRead = NaiveState(0)
        val applied = mutableListOf<Set<NaiveState<*>>>()
        registerApplyObserver { applied += it }
        val snapshot = takeMutableSnapshot()
        snapshot.enter { written.value = onlyRead.value + 1 }
        snapshot.apply()

        assertEquals(listOf(setOf(written)), applied)
    }

    // region breaking
    @Test
    fun naiveSnapshot_losesUpdate_whenTwoSnapshotsApply() {
        val state = NaiveState("start")
        // A starts before B, so B has the higher id.
        val a = takeMutableSnapshot()
        val b = takeMutableSnapshot()
        // Different values: the real code merges two equal writes with no conflict.
        a.enter { state.value = "a" }
        b.enter { state.value = "b" }

        a.apply()
        // B read "start", but A changed the state after the start of B. The apply still succeeds.
        assertTrue(b.apply())
        assertEquals("b", state.value)
    }
    // endregion
}
