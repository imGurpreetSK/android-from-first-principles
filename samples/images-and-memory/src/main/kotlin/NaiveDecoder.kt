// Stands in for an encoded image file, for example a PNG. The decode cost depends only on its size in pixels.
data class EncodedImage(val width: Int, val height: Int)

// region decode
class NaiveDecoder(private val heap: PixelHeap) {
    fun decode(source: EncodedImage, targetWidth: Int, targetHeight: Int): FakeBitmap {
        // The decoder writes each pixel of the file into a full-size bitmap.
        val full = heap.allocate(source.width, source.height, ARGB_8888)
        // Then it scales the pixels down into a second bitmap. Now the heap holds the two bitmaps.
        val scaled = heap.allocate(targetWidth, targetHeight, ARGB_8888)
        heap.free(full)
        return scaled
    }
}
// endregion
