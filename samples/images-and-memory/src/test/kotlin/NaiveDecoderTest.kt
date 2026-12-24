import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class NaiveDecoderTest {
    @Test
    fun decode_returnsBitmapAtLeastAsLargeAsTarget() {
        val bitmap = NaiveDecoder(PixelHeap()).decode(EncodedImage(4000, 3000), 200, 150)
        assertTrue(bitmap.width >= 200)
        assertTrue(bitmap.height >= 150)
    }

    @Test
    fun decode_leavesOnlyTheResultInTheHeap() {
        val heap = PixelHeap()
        val bitmap = NaiveDecoder(heap).decode(EncodedImage(4000, 3000), 200, 150)
        assertEquals(bitmap.allocationByteCount, heap.allocated)
    }
}
