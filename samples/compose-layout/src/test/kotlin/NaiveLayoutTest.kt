import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class NaiveLayoutTest {
    private val root = Constraints(maxWidth = 200, maxHeight = 200)
    private val seen = mutableListOf<Constraints>()

    // A leaf that wants 100 x 100 and records the constraints that its policy gets.
    private fun recordingLeaf(modifiers: List<LayoutModifier> = emptyList()) = Node(
        MeasurePolicy { _, constraints ->
            seen += constraints
            Placeable(constraints.constrainWidth(100), constraints.constrainHeight(100))
        },
        modifiers,
    )

    @Test
    fun node_withNoModifiers_givesParentConstraintsToPolicy() {
        assertEquals(Placeable(100, 100), recordingLeaf().measure(root))
        assertEquals(listOf(root), seen)
    }

    @Test
    fun node_countsEachMeasure() {
        val node = leaf(30, 10)
        node.measure(root)
        node.measure(root)
        assertEquals(2, node.measureCount)
    }

    // region order
    @Test
    fun paddingThenSize_addsPaddingOutsideTheSize() {
        val placeable = recordingLeaf(listOf(padding(10), size(50, 50))).measure(root)
        assertEquals(listOf(Constraints.fixed(50, 50)), seen)
        assertEquals(Placeable(70, 70), placeable)
    }

    @Test
    fun sizeThenPadding_takesPaddingFromTheSize() {
        val placeable = recordingLeaf(listOf(size(50, 50), padding(10))).measure(root)
        assertEquals(listOf(Constraints.fixed(30, 30)), seen)
        assertEquals(Placeable(50, 50), placeable)
    }
    // endregion
}
