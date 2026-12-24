import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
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
}
