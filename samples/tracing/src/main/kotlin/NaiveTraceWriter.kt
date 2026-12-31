// region writer
data class Marker(val ts: Long, val message: String)

// Copies the message format of libcutils, trace-dev.cpp. The message has the pid, but no thread id.
class NaiveTraceWriter(
    private val pid: Int,
    // A stand-in for trace_marker and the ftrace ring buffer: all writers add to one list.
    private val buffer: MutableList<Marker>,
    // The test gives a fake clock, so that each run gets the same times.
    private val clock: () -> Long,
) {
    fun begin(name: String) = write("B|$pid|$name")

    // An end has no name. The parser pairs it with the most recent open begin.
    fun end() = write("E|$pid")

    private fun write(message: String) {
        buffer += Marker(clock(), message)
    }
}
// endregion
