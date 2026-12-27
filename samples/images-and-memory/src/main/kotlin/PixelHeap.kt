// region bitmap
// Bitmap.Config.ARGB_8888 uses 4 bytes for each pixel.
const val ARGB_8888 = 4

// Stands in for android.graphics.Bitmap. The rebuild keeps no pixels, only their size.
data class FakeBitmap(val width: Int, val height: Int, val bytesPerPixel: Int) {
    val allocationByteCount: Int get() = width * height * bytesPerPixel
}

// Stands in for the native heap that holds the pixels of each bitmap.
class PixelHeap {
    var allocated = 0
        private set
    var peak = 0
        private set

    fun allocate(width: Int, height: Int, bytesPerPixel: Int): FakeBitmap {
        val bitmap = FakeBitmap(width, height, bytesPerPixel)
        allocated += bitmap.allocationByteCount
        peak = maxOf(peak, allocated)
        return bitmap
    }

    fun free(bitmap: FakeBitmap) {
        allocated -= bitmap.allocationByteCount
    }
}
// endregion
