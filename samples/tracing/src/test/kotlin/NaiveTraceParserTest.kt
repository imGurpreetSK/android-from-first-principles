import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class NaiveTraceParserTest {
    @Test
    fun parser_nestsSectionsOfOneThread() {
        val buffer = mutableListOf<Marker>()
        var now = 0L
        val main = NaiveTraceWriter(pid = 100, buffer) { now }

        main.begin("onCreate")
        now = 1; main.begin("inflate")
        now = 3; main.end()
        now = 4; main.end()

        assertEquals(
            listOf(
                Slice("inflate", ts = 1, dur = 2, depth = 1, parent = "onCreate"),
                Slice("onCreate", ts = 0, dur = 4, depth = 0, parent = null),
            ),
            NaiveTraceParser.parse(buffer),
        )
    }

    @Test
    fun parser_keepsSectionsOfTwoProcessesApart() {
        val buffer = mutableListOf<Marker>()
        var now = 0L
        val app = NaiveTraceWriter(pid = 100, buffer) { now }
        val other = NaiveTraceWriter(pid = 200, buffer) { now }

        app.begin("inflate")
        now = 1; other.begin("decode")
        now = 2; app.end()
        now = 5; other.end()

        assertEquals(
            listOf(
                Slice("inflate", ts = 0, dur = 2, depth = 0, parent = null),
                Slice("decode", ts = 1, dur = 4, depth = 0, parent = null),
            ),
            NaiveTraceParser.parse(buffer),
        )
    }

    @Test
    fun parser_dropsEndWithNoOpenSlice() {
        val buffer = mutableListOf<Marker>()
        var now = 0L
        val main = NaiveTraceWriter(pid = 100, buffer) { now }

        main.end() // The begin of this section came before the trace started.
        now = 1; main.begin("draw")
        now = 2; main.end()

        assertEquals(listOf(Slice("draw", ts = 1, dur = 1, depth = 0, parent = null)), NaiveTraceParser.parse(buffer))
    }

    // region flaw
    @Test
    fun naiveParser_closesWrongSlice_whenTwoThreadsInterleave() {
        val buffer = mutableListOf<Marker>()
        var now = 0L
        // Two writers with one pid: the main thread and a worker thread of one process.
        val main = NaiveTraceWriter(pid = 100, buffer) { now }
        val worker = NaiveTraceWriter(pid = 100, buffer) { now }

        main.begin("inflate")
        now = 1; worker.begin("decode")
        now = 2; main.end()
        now = 5; worker.end()

        // On their threads, "inflate" lasts 2 and "decode" lasts 4, each at depth 0.
        assertEquals(
            listOf(
                Slice("decode", ts = 1, dur = 1, depth = 1, parent = "inflate"),
                Slice("inflate", ts = 0, dur = 5, depth = 0, parent = null),
            ),
            NaiveTraceParser.parse(buffer),
        )
    }
    // endregion
}
