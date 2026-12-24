import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class NaiveRendererTest {
    @Test
    fun awaitVsync_movesClockToFirstVsyncAtOrAfterNow() {
        val clock = FakeClock(vsyncIntervalMs = 16)
        clock.work(20)
        assertEquals(2, clock.awaitVsync())
        assertEquals(32, clock.nowMs)
        assertEquals(2, clock.awaitVsync())
        assertEquals(32, clock.nowMs)
    }

    @Test
    fun naiveRenderer_startsFrameAtEachVsync_whenRecordAndDrawFitInterval() {
        val clock = FakeClock(vsyncIntervalMs = 16)
        val renderer = NaiveRenderer(clock, recordMs = 5, drawMs = 5)
        renderer.run(vsyncCount = 6)
        assertEquals(listOf(0, 1, 2, 3, 4, 5), renderer.frameVsyncs)
    }
}
