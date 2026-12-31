// region looper
// A stand-in for the main Looper and its queue. The clock is virtual. Only the test moves it, so no test waits.
class FakeMainLooper {
    private var now = 0L

    private class Message(val `when`: Long, val runnable: Runnable)

    // The list is in order of `when`, so the head is the next message to run.
    private val messages = mutableListOf<Message>()

    fun post(runnable: Runnable) = postDelayed(0, runnable)

    fun postDelayed(delay: Long, runnable: Runnable) {
        val message = Message(now + delay, runnable)
        // The message goes after each message with the same `when`, so these messages run in post order.
        val index = messages.indexOfFirst { it.`when` > message.`when` }
        messages.add(if (index == -1) messages.size else index, message)
    }

    fun hasDueMessage(): Boolean = messages.firstOrNull()?.let { it.`when` <= now } == true

    fun runNext() = messages.removeAt(0).runnable.run()

    fun advanceBy(delay: Long) {
        now += delay
    }
}
// endregion

// region worker
// A stand-in for a background thread. It keeps each job until the test runs it, so the test sets the order of the two threads.
class ScriptedWorker {
    private val jobs = mutableListOf<Runnable>()

    val pendingJobs: Int get() = jobs.size

    fun submit(job: Runnable) {
        jobs += job
    }

    fun runNext() = jobs.removeAt(0).run()
}
// endregion
