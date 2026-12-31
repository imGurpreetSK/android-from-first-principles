// region wait
// Like Instrumentation.waitForIdleSync, the wait watches only the main queue.
class NaiveIdleWaiter(private val looper: FakeMainLooper) {
    fun waitForIdle() {
        // The rebuild has one thread, so the wait runs the main messages itself.
        // On a device, the main thread runs them, and the wait blocks until the main queue is idle.
        while (looper.hasDueMessage()) looper.runNext()
        // The flaw: the main queue can be idle while the worker still holds a job. The wait does not see the worker.
    }
}
// endregion
