import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class NaiveRootTest {
    // region setup
    private val text = FakeText("Hi")
    private val frame = FakeFrame(text)
    private val root = NaiveRoot(1080, 1920, frame)
    // endregion

    @Test
    fun newRoot_schedulesFirstFrame() {
        assertTrue(root.frameScheduled)
    }

    @Test
    fun doFrame_measuresAndLaysOutTree() {
        root.doFrame()
        assertEquals(1080, frame.width)
        assertEquals(20, text.width)
        assertEquals(20, text.measuredHeight)
        assertFalse(root.frameScheduled)
        assertFalse(text.isLayoutRequested())
    }

    @Test
    fun requestLayout_schedulesFrame_whenTextChangesBetweenFrames() {
        root.doFrame()
        text.text = "Hello"
        assertTrue(frame.isLayoutRequested())
        assertTrue(root.frameScheduled)
    }

    // region next-frame
    @Test
    fun doFrame_givesTextItsNewWidth_whenTextChangesBetweenFrames() {
        root.doFrame()
        text.text = "Hello"
        root.doFrame()
        assertEquals(50, text.width)
    }
    // endregion
}
