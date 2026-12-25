// region cache
// An LRU cache that keeps at most maxSize entries. It does not know the bytes of each entry.
class NaiveImageCache(private val maxSize: Int) {
    // With accessOrder = true, each get moves its entry to the end. So the first entry is the least recently used.
    private val map = object : LinkedHashMap<String, FakeBitmap>(16, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, FakeBitmap>) = size > maxSize
    }

    fun get(key: String): FakeBitmap? = map[key]

    fun put(key: String, bitmap: FakeBitmap) {
        map[key] = bitmap
    }
}
// endregion
