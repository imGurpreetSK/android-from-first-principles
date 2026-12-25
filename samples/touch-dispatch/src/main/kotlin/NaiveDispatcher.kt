// region event
enum class Action { DOWN, MOVE, UP, CANCEL }

// A stand-in for android.view.MotionEvent with one pointer.
data class MotionEvent(val action: Action, val x: Int, val y: Int)

// A stand-in for android.graphics.Rect. It includes the left and top edges, but not the right and bottom edges, so two nodes side by side do not share a column.
data class Bounds(val left: Int, val top: Int, val right: Int, val bottom: Int) {
    fun contains(x: Int, y: Int) = x >= left && x < right && y >= top && y < bottom
}
// endregion

// region node
// A stand-in for a View or a ViewGroup. The bounds are in window coordinates, so the rebuild needs no offset for each child.
class Node(val name: String, val bounds: Bounds, val children: List<Node> = emptyList()) {
    var pressed = false
        private set
    val received = mutableListOf<Action>()

    // A stand-in for View.onTouchEvent. This node handles each event. It stays pressed from DOWN until UP or CANCEL.
    fun onTouchEvent(event: MotionEvent): Boolean {
        received += event.action
        when (event.action) {
            Action.DOWN -> pressed = true
            Action.UP, Action.CANCEL -> pressed = false
            Action.MOVE -> {}
        }
        return true
    }

    // Find the topmost node under (x, y). The last child is in front, so the search starts there, as ViewGroup does.
    fun hitTest(x: Int, y: Int): Node? {
        if (!bounds.contains(x, y)) return null
        for (child in children.asReversed()) {
            child.hitTest(x, y)?.let { return it }
        }
        return this
    }
}
// endregion

// region dispatcher
class NaiveDispatcher(private val root: Node) {
    fun dispatch(event: MotionEvent): Boolean {
        // Each event gets a new hit test. The dispatcher keeps no record of the node that got DOWN.
        val target = root.hitTest(event.x, event.y) ?: return false
        return target.onTouchEvent(event)
    }
}
// endregion
