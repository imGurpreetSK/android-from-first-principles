import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class NodeTest {
    private class CountingNode : Node() {
        var measures = 0
        var layouts = 0

        override fun onMeasure(widthSpec: Int, heightSpec: Int) {
            measures++
            setMeasuredDimension(MeasureSpec.size(widthSpec), MeasureSpec.size(heightSpec))
        }

        override fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {
            layouts++
        }
    }

    private class FakeParent(private val requested: Boolean) : NodeParent {
        var requests = 0

        override fun requestLayout() {
            requests++
        }

        override fun isLayoutRequested() = requested
    }

    private val spec100 = MeasureSpec.make(100, MeasureSpec.EXACTLY)
    private val spec200 = MeasureSpec.make(200, MeasureSpec.EXACTLY)

    private fun laidOutNode() = CountingNode().apply {
        measure(spec100, spec100)
        layout(0, 0, 100, 100)
    }

    @Test
    fun measure_callsOnMeasure_forNewNode() {
        val node = CountingNode()
        node.measure(spec100, spec100)
        assertEquals(1, node.measures)
        assertEquals(100, node.measuredWidth)
    }

    @Test
    fun measure_skipsOnMeasure_whenSpecsAreSameAndNoLayoutIsRequested() {
        val node = laidOutNode()
        node.measure(spec100, spec100)
        assertEquals(1, node.measures)
    }

    @Test
    fun measure_callsOnMeasure_whenSpecChanges() {
        val node = laidOutNode()
        node.measure(spec200, spec100)
        assertEquals(2, node.measures)
        assertEquals(200, node.measuredWidth)
    }

    @Test
    fun measure_callsOnMeasure_whenLayoutIsRequested() {
        val node = laidOutNode()
        node.requestLayout()
        node.measure(spec100, spec100)
        assertEquals(2, node.measures)
    }

    @Test
    fun layout_callsOnLayout_afterMeasure() {
        val node = laidOutNode()
        assertEquals(1, node.layouts)
    }

    @Test
    fun layout_skipsOnLayout_whenFrameIsSameAndNoMeasureRan() {
        val node = laidOutNode()
        node.measure(spec100, spec100)
        node.layout(0, 0, 100, 100)
        assertEquals(1, node.layouts)
    }

    @Test
    fun layout_callsOnLayout_whenFrameChanges() {
        val node = laidOutNode()
        node.layout(10, 0, 110, 100)
        assertEquals(2, node.layouts)
        assertEquals(100, node.width)
    }

    @Test
    fun layout_clearsLayoutRequest() {
        val node = CountingNode()
        assertTrue(node.isLayoutRequested())
        node.measure(spec100, spec100)
        node.layout(0, 0, 100, 100)
        assertFalse(node.isLayoutRequested())
    }

    @Test
    fun requestLayout_goesUpToParent_whenParentHasNoRequest() {
        val parent = FakeParent(requested = false)
        val node = laidOutNode().apply { this.parent = parent }
        node.requestLayout()
        assertTrue(node.isLayoutRequested())
        assertEquals(1, parent.requests)
    }

    @Test
    fun requestLayout_stopsAtParent_whenParentHasRequest() {
        val parent = FakeParent(requested = true)
        val node = laidOutNode().apply { this.parent = parent }
        node.requestLayout()
        assertTrue(node.isLayoutRequested())
        assertEquals(0, parent.requests)
    }
}
