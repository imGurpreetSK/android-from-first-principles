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

    // region flaw
    @Test
    fun naiveDecode_allocatesFullResolution_forThumbnail() {
        val heap = PixelHeap()
        NaiveDecoder(heap).decode(EncodedImage(4000, 3000), 200, 150)
        // 4000 x 3000 x 4 bytes for the full-size bitmap, and 200 x 150 x 4 bytes for the thumbnail.
        assertEquals(48_000_000 + 120_000, heap.peak)
    }
    // endregion
}
