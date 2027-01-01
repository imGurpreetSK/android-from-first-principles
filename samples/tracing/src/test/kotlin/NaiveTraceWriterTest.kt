import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class NaiveTraceWriterTest {
    @Test
    fun writer_addsLibcutilsMessagesWithClockTimes() {
        val buffer = mutableListOf<Marker>()
        var now = 7L
        val writer = NaiveTraceWriter(pid = 100, buffer) { now }

        writer.begin("inflate")
        now = 9
        writer.end()

        assertEquals(listOf("B|100|inflate", "E|100"), buffer.map { it.message })
        assertEquals(listOf(7L, 9L), buffer.map { it.ts })
    }
}
