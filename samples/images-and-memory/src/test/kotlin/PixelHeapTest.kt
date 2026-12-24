import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class PixelHeapTest {
    @Test
    fun allocationByteCount_isWidthTimesHeightTimesBytesPerPixel() {
        assertEquals(1080 * 1920 * 4, FakeBitmap(1080, 1920, ARGB_8888).allocationByteCount)
    }

    @Test
    fun free_subtractsTheBytesOfTheBitmap() {
        val heap = PixelHeap()
        val a = heap.allocate(10, 10, ARGB_8888)
        heap.allocate(5, 5, ARGB_8888)
        heap.free(a)
        assertEquals(5 * 5 * 4, heap.allocated)
    }

    @Test
    fun peak_keepsTheHighestTotal_afterFree() {
        val heap = PixelHeap()
        val a = heap.allocate(10, 10, ARGB_8888)
        heap.allocate(5, 5, ARGB_8888)
        heap.free(a)
        heap.allocate(1, 1, ARGB_8888)
        assertEquals(10 * 10 * 4 + 5 * 5 * 4, heap.peak)
    }
}
