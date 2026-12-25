import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MeasureSpecTest {
    @Test
    fun make_keepsModeAndSize() {
        for (mode in listOf(MeasureSpec.UNSPECIFIED, MeasureSpec.EXACTLY, MeasureSpec.AT_MOST)) {
            val spec = MeasureSpec.make(1080, mode)
            assertEquals(mode, MeasureSpec.mode(spec))
            assertEquals(1080, MeasureSpec.size(spec))
        }
    }

    @Test
    fun make_keepsLargestSizeOf30Bits() {
        val largest = (1 shl 30) - 1
        val spec = MeasureSpec.make(largest, MeasureSpec.AT_MOST)
        assertEquals(largest, MeasureSpec.size(spec))
        assertEquals(MeasureSpec.AT_MOST, MeasureSpec.mode(spec))
    }

    @Test
    fun resolve_givesSizeOfSpec_whenModeIsExactly() {
        assertEquals(500, MeasureSpec.resolve(80, MeasureSpec.make(500, MeasureSpec.EXACTLY)))
    }

    @Test
    fun resolve_givesSmallerSize_whenModeIsAtMost() {
        assertEquals(80, MeasureSpec.resolve(80, MeasureSpec.make(500, MeasureSpec.AT_MOST)))
        assertEquals(500, MeasureSpec.resolve(900, MeasureSpec.make(500, MeasureSpec.AT_MOST)))
    }

    @Test
    fun resolve_givesDesiredSize_whenModeIsUnspecified() {
        assertEquals(900, MeasureSpec.resolve(900, MeasureSpec.make(0, MeasureSpec.UNSPECIFIED)))
    }
}
