// region root
// A stand-in for ViewRootImpl: the parent of the content node. The test calls doFrame() for each frame.
class NaiveRoot(private val width: Int, private val height: Int, private val content: Node) : NodeParent {
    var frameScheduled = false
        private set
    private var layoutRequested = false

    init {
        content.parent = this
        requestLayout()
    }

    override fun requestLayout() {
        layoutRequested = true
        frameScheduled = true
    }

    override fun isLayoutRequested(): Boolean = layoutRequested
    // endregion

    // region traversal
    // One traversal: one measure pass and one layout pass.
    fun doFrame() {
        frameScheduled = false
        if (!layoutRequested) return
        // Clear the request before the passes, so that a request during the passes can schedule a new frame.
        layoutRequested = false
        content.measure(
            MeasureSpec.make(width, MeasureSpec.EXACTLY),
            MeasureSpec.make(height, MeasureSpec.EXACTLY),
        )
        content.layout(0, 0, content.measuredWidth, content.measuredHeight)
    }
    // endregion
}
