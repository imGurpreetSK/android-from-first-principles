// region frame
// A stand-in for a FrameLayout with one child.
open class FakeFrame(val child: Node) : Node() {
    init {
        child.parent = this
    }

    override fun onMeasure(widthSpec: Int, heightSpec: Int) {
        // The root gives EXACTLY specs, so the frame takes their sizes.
        setMeasuredDimension(MeasureSpec.size(widthSpec), MeasureSpec.size(heightSpec))
        // The child can be as large as the frame, but not larger.
        child.measure(
            MeasureSpec.make(measuredWidth, MeasureSpec.AT_MOST),
            MeasureSpec.make(measuredHeight, MeasureSpec.AT_MOST),
        )
    }

    override fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {
        // The frame of a child is relative to its parent.
        child.layout(0, 0, child.measuredWidth, child.measuredHeight)
    }
}
// endregion

// region text
// A stand-in for a TextView. Each character is 10 px wide, and the line is 20 px high.
class FakeText(text: String) : Node() {
    var text = text
        set(value) {
            if (value == field) return
            field = value
            // New text can need a new size.
            requestLayout()
        }

    override fun onMeasure(widthSpec: Int, heightSpec: Int) {
        setMeasuredDimension(
            MeasureSpec.resolve(text.length * CHAR_WIDTH, widthSpec),
            MeasureSpec.resolve(LINE_HEIGHT, heightSpec),
        )
    }

    companion object {
        const val CHAR_WIDTH = 10
        const val LINE_HEIGHT = 20
    }
}
// endregion
