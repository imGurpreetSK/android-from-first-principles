import java.io.File
import java.io.OutputStream

// region store
// A key-value store. It keeps the map in memory and writes the whole map to one file.
class NaiveKeyValueFile(private val file: File) {
    private val map = load(file)

    // A test can replace the stream, for example with a stream that stops in the middle of a write.
    var openOutput: (File) -> OutputStream = { it.outputStream() }

    fun get(key: String): String? = map[key]

    fun toMap(): Map<String, String> = map.toMap()
    // endregion

    // region put
    // outputStream() empties the file first, and the file is the only copy of the data.
    // If the process stops before the write ends, the file keeps only the first part of the map.
    fun put(key: String, value: String) {
        map[key] = value
        openOutput(file).use { out ->
            out.write(map.entries.joinToString("") { "${it.key}=${it.value}\n" }.toByteArray())
        }
    }
    // endregion
}

// shortcut: a key with '=' or a key or value with a line break does not load correctly. Escape them if a test needs them.
// region load
// The file has one key=value line for each entry. Each line ends with a line break.
// A last line with no line break comes from a write that did not end, so load ignores it.
private fun load(file: File): MutableMap<String, String> {
    if (!file.exists()) return mutableMapOf()
    return file.readText().split('\n').dropLast(1)
        .associateTo(mutableMapOf()) { it.substringBefore('=') to it.substringAfter('=') }
}
// endregion
