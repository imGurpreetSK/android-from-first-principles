// region fileSystem
// A file: its bytes and its last-modified time (mtime).
class FakeFile(val bytes: ByteArray, val mtime: Long)

// An in-memory file system with a fake clock. The clock ticks on each write.
// So each write gives a newer mtime than each earlier write, with no real I/O and no sleeps.
class FakeFileSystem {
    private val files = mutableMapOf<String, FakeFile>()
    private var clock = 0L

    operator fun get(path: String): FakeFile? = files[path]

    fun write(path: String, bytes: ByteArray) {
        files[path] = FakeFile(bytes, ++clock)
    }

    // Puts back a saved file with its old mtime, as `cp -p` does.
    fun restore(path: String, file: FakeFile) {
        files[path] = file
    }

    fun delete(path: String) {
        files.remove(path)
    }
}
// endregion
