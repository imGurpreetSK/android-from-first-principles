import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class NaiveImageCacheTest {
    private val small = FakeBitmap(10, 10, ARGB_8888)

    @Test
    fun get_returnsThePutBitmap() {
        val cache = NaiveImageCache(maxSize = 2)
        cache.put("a", small)
        assertEquals(small, cache.get("a"))
    }

    @Test
    fun put_evictsTheLeastRecentlyUsedEntry_whenFull() {
        val cache = NaiveImageCache(maxSize = 2)
        cache.put("a", small)
        cache.put("b", small)
        cache.get("a")
        cache.put("c", small)
        assertNull(cache.get("b"))
        assertEquals(small, cache.get("a"))
        assertEquals(small, cache.get("c"))
    }

    // region flaw
    @Test
    fun countCache_holdsMoreThanByteBudget_whenImagesAreLarge() {
        val byteBudget = 16_000_000
        val cache = NaiveImageCache(maxSize = 3)
        val keys = listOf("a", "b", "c")
        for (key in keys) cache.put(key, FakeBitmap(1080, 1920, ARGB_8888))
        val held = keys.mapNotNull { cache.get(it) }.sumOf { it.allocationByteCount }
        // 3 x 1080 x 1920 x 4 bytes
        assertEquals(24_883_200, held)
        assertTrue(held > byteBudget)
    }
    // endregion
}
