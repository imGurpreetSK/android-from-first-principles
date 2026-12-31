// region runtime
// A runtime with only a JIT. A method id is a String, and a cold start is the list of calls of the startup path.
class NaiveRuntime(private val jitThreshold: Int) {
    // Each cold start creates a new process. The process of the last start is dead, so its counters and its JIT code are gone.
    fun coldStart(path: List<String>): CallCounts {
        val process = NaiveProcess(jitThreshold)
        val compiled = path.count { process.call(it) }
        return CallCounts(interpreted = path.size - compiled, compiled = compiled)
    }
}

data class CallCounts(val interpreted: Int, val compiled: Int)
// endregion

// region process
// A stand-in for one app process. The hotness counters and the JIT code cache are only in the memory of the process.
class NaiveProcess(private val jitThreshold: Int) {
    private val hotness = mutableMapOf<String, Int>()
    private val jitCodeCache = mutableSetOf<String>()

    // Returns true if the call runs compiled code, and false if the interpreter runs it.
    fun call(method: String): Boolean {
        if (method in jitCodeCache) return true
        val count = (hotness[method] ?: 0) + 1
        hotness[method] = count
        if (count == jitThreshold) jitCodeCache += method
        return false
    }
}
// endregion
