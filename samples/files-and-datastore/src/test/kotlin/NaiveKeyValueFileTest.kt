import java.io.File
import java.io.IOException
import java.io.OutputStream
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.io.TempDir

class NaiveKeyValueFileTest {
    @TempDir
    lateinit var dir: File

    @Test
    fun put_writesEachKey_andNewStoreLoadsThem() {
        val file = File(dir, "prefs")
        val store = NaiveKeyValueFile(file)
        store.put("a", "1")
        store.put("b", "2")
        assertEquals(mapOf("a" to "1", "b" to "2"), NaiveKeyValueFile(file).toMap())
    }

    @Test
    fun load_ignoresLastLineWithNoLineBreak() {
        val file = File(dir, "prefs")
        file.writeText("a=1\nb=")
        assertEquals(mapOf("a" to "1"), NaiveKeyValueFile(file).toMap())
    }

    // region tornWrite
    @Test
    fun naiveStore_losesAllKeys_whenWriteCrashesMidway() {
        val file = File(dir, "prefs")
        val store = NaiveKeyValueFile(file)
        store.put("a", "1")
        store.put("b", "2")

        // The next write stops after 2 bytes, as if the process stopped.
        store.openOutput = { CrashAfter(it.outputStream(), bytes = 2) }
        assertThrows<IOException> { store.put("a", "3") }

        // The file holds only "a=", with no complete line. The store lost b also, but the write did not change b.
        assertEquals(emptyMap<String, String>(), NaiveKeyValueFile(file).toMap())
    }
    // endregion

    @Test
    fun update_writesTransformOfOldValue() {
        val file = File(dir, "prefs")
        val store = NaiveKeyValueFile(file)
        store.put("counter", "0")
        store.update("counter", ::increment)
        store.update("counter", ::increment)
        assertEquals("2", NaiveKeyValueFile(file).get("counter"))
    }

    // region lostUpdate
    @Test
    fun naiveStore_losesUpdate_whenTwoIncrementsInterleave() {
        val store = NaiveKeyValueFile(File(dir, "prefs"))
        store.put("counter", "0")

        // After the first update reads 0, a second update runs to its end. It also reads 0, and it writes 1.
        var hookRan = false
        store.afterRead = {
            if (!hookRan) {
                hookRan = true
                store.update("counter", ::increment)
            }
        }
        // Then the first update writes 1 over the 1 of the second update.
        store.update("counter", ::increment)

        assertEquals("1", store.get("counter"))
    }
    // endregion
}

private fun increment(old: String?) = ((old?.toInt() ?: 0) + 1).toString()

// region crashAfter
// Writes the first bytes to out, and then throws, as a process that stops in the middle of a write.
class CrashAfter(private val out: OutputStream, private var bytes: Int) : OutputStream() {
    override fun write(b: Int) {
        if (bytes == 0) throw IOException("The process stopped.")
        out.write(b)
        bytes--
    }

    override fun close() = out.close()
}
// endregion
