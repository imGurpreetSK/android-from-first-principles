import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class NaiveDispatcherTest {
    // A is on the left and B is on the right. The root is taller than A and B.
    private val a = Node("A", Bounds(0, 0, 50, 50))
    private val b = Node("B", Bounds(50, 0, 100, 50))
    private val root = Node("root", Bounds(0, 0, 100, 100), listOf(a, b))
    private val dispatcher = NaiveDispatcher(root)

    @Test
    fun dispatch_givesTapToNodeUnderFinger_andReleasesIt() {
        assertTrue(dispatcher.dispatch(MotionEvent(Action.DOWN, 10, 10)))
        assertTrue(dispatcher.dispatch(MotionEvent(Action.UP, 10, 10)))
        assertEquals(listOf(Action.DOWN, Action.UP), a.received)
        assertFalse(a.pressed)
        assertEquals(emptyList<Action>(), b.received)
        assertEquals(emptyList<Action>(), root.received)
    }

    @Test
    fun dispatch_givesDownToLastChild_whenChildrenOverlap() {
        val back = Node("back", Bounds(0, 0, 50, 50))
        val front = Node("front", Bounds(0, 0, 50, 50))
        val dispatcher = NaiveDispatcher(Node("root", Bounds(0, 0, 100, 100), listOf(back, front)))
        dispatcher.dispatch(MotionEvent(Action.DOWN, 10, 10))
        assertEquals(listOf(Action.DOWN), front.received)
        assertEquals(emptyList<Action>(), back.received)
    }

    @Test
    fun dispatch_givesDownToParent_whenNoChildContainsPoint() {
        dispatcher.dispatch(MotionEvent(Action.DOWN, 10, 70))
        assertEquals(listOf(Action.DOWN), root.received)
        assertEquals(emptyList<Action>(), a.received)
    }

    @Test
    fun dispatch_returnsFalse_whenPointIsOutsideRoot() {
        assertFalse(dispatcher.dispatch(MotionEvent(Action.DOWN, 200, 10)))
        assertEquals(emptyList<Action>(), root.received)
    }

    // region flaw
    @Test
    fun naiveDispatch_leavesChildPressed_whenFingerMovesToSibling() {
        dispatcher.dispatch(MotionEvent(Action.DOWN, 10, 10)) // in A
        dispatcher.dispatch(MotionEvent(Action.MOVE, 60, 10)) // in B
        dispatcher.dispatch(MotionEvent(Action.UP, 60, 10))
        // A got no UP and no CANCEL, so A stays pressed.
        assertTrue(a.pressed)
        assertEquals(listOf(Action.DOWN), a.received)
        // B got the end of a gesture, but not its DOWN.
        assertEquals(listOf(Action.MOVE, Action.UP), b.received)
    }
    // endregion
}
