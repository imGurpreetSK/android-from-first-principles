// region parent
// The parent of a node: another node, or the root.
interface NodeParent {
    fun requestLayout()

    fun isLayoutRequested(): Boolean
}
// endregion

abstract class Node : NodeParent {
    var parent: NodeParent? = null

    // A new node has no size yet, so it starts with a layout request.
    private var forceLayout = true
    private var layoutRequired = false
    private var oldWidthSpec = Int.MIN_VALUE
    private var oldHeightSpec = Int.MIN_VALUE

    var measuredWidth = 0
        private set
    var measuredHeight = 0
        private set
    var left = 0
        private set
    var top = 0
        private set
    var right = 0
        private set
    var bottom = 0
        private set
    val width: Int get() = right - left

    // region measure
    fun measure(widthSpec: Int, heightSpec: Int) {
        val specChanged = widthSpec != oldWidthSpec || heightSpec != oldHeightSpec
        if (forceLayout || specChanged) {
            onMeasure(widthSpec, heightSpec)
            // A new measured size can move the children, so the next layout() must run onLayout().
            layoutRequired = true
        }
        oldWidthSpec = widthSpec
        oldHeightSpec = heightSpec
    }
    // endregion

    protected abstract fun onMeasure(widthSpec: Int, heightSpec: Int)

    protected fun setMeasuredDimension(width: Int, height: Int) {
        measuredWidth = width
        measuredHeight = height
    }

    // region layout
    fun layout(l: Int, t: Int, r: Int, b: Int) {
        val changed = l != left || t != top || r != right || b != bottom
        left = l
        top = t
        right = r
        bottom = b
        if (changed || layoutRequired) {
            onLayout(changed, l, t, r, b)
            layoutRequired = false
        }
        forceLayout = false
    }
    // endregion

    protected open fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {}

    // region request-layout
    override fun requestLayout() {
        forceLayout = true
        val p = parent
        // A parent with the flag already sent its own request up to the root.
        if (p != null && !p.isLayoutRequested()) p.requestLayout()
    }

    override fun isLayoutRequested(): Boolean = forceLayout
    // endregion
}
