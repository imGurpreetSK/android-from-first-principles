// region clock
// A fake clock with a VSYNC source. Only the rebuild moves the time, so each test run gives the same result.
class FakeClock(private val vsyncIntervalMs: Int) {
    var nowMs = 0
        private set

    // A thread that works for ms milliseconds moves the time by ms.
    fun work(ms: Int) {
        nowMs += ms
    }

    // VSYNC n comes at n * interval. The thread waits for the first VSYNC at or after now.
    fun awaitVsync(): Int {
        val vsync = (nowMs + vsyncIntervalMs - 1) / vsyncIntervalMs
        nowMs = vsync * vsyncIntervalMs
        return vsync
    }
}
// endregion

// region renderer
// The UI thread does all the work of each frame: it records the view tree, and then it draws the recorded commands.
class NaiveRenderer(
    private val clock: FakeClock,
    private val recordMs: Int,
    private val drawMs: Int,
) {
    // The number of the VSYNC at which each frame starts.
    val frameVsyncs = mutableListOf<Int>()

    // A stand-in for the frame loop of the UI thread: wait for a VSYNC, and then make one frame.
    fun run(vsyncCount: Int) {
        while (true) {
            val vsync = clock.awaitVsync()
            if (vsync >= vsyncCount) return
            frameVsyncs += vsync
            record()
            draw()
        }
    }

    private fun record() = clock.work(recordMs)

    // The UI thread waits for the next VSYNC only after the draw ends.
    private fun draw() = clock.work(drawMs)
}
// endregion
