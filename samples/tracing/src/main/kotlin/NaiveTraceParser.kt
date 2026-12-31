// region parser
data class Slice(val name: String, val ts: Long, val dur: Long, val depth: Int, val parent: String?)

object NaiveTraceParser {
    fun parse(buffer: List<Marker>): List<Slice> {
        val stacks = mutableMapOf<String, ArrayDeque<Slice>>()
        val slices = mutableListOf<Slice>()
        for ((ts, message) in buffer) {
            val fields = message.split("|", limit = 3)
            // The pid is the only id in the message, so all threads of one process share one stack.
            val stack = stacks.getOrPut(fields[1]) { ArrayDeque() }
            when (fields[0]) {
                // A begin takes its depth and its parent from the stack. The end gives the duration.
                "B" -> stack.addLast(Slice(fields[2], ts, dur = -1, depth = stack.size, parent = stack.lastOrNull()?.name))
                // If the stack is empty, for example because the begin came before the trace started, the parser drops the end.
                "E" -> stack.removeLastOrNull()?.let { slices += it.copy(dur = ts - it.ts) }
            }
        }
        return slices
    }
}
// endregion
