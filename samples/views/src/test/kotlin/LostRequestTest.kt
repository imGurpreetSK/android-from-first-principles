import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class LostRequestTest {
    // region breaking
    @Test
    fun naiveLayout_losesRequest_whenParentRequestsChildDuringLayout() {
        val text = FakeText("Hi")
        // A frame that changes the text of its child in onLayout(), one time only.
        val frame = object : FakeFrame(text) {
            private var changedText = false

            override fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {
                super.onLayout(changed, l, t, r, b)
                if (changedText) return
                changedText = true
                text.text = "Hello"
            }
        }
        val root = NaiveRoot(1080, 1920, frame)

        root.doFrame()

        assertEquals(20, text.width) // The width of "Hi", not of "Hello"
        assertTrue(text.isLayoutRequested())
        assertFalse(root.frameScheduled)
    }
    // endregion
}
