import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class EqualWidthColumnTest {
    private val root = Constraints(maxWidth = 200, maxHeight = 200)

    @Test
    fun equalWidthColumn_isAsWideAsWidestChild_andAsTallAsAllChildren() {
        val column = equalWidthColumn(listOf(leaf(30, 10), leaf(50, 20)))
        assertEquals(Placeable(50, 30), column.measure(root))
    }

    // region flaw
    @Test
    fun naiveLayout_measuresLeaf1024Times_whenTenColumnsMeasureTwice() {
        val leaf = leaf(30, 10)
        var tree: Node = leaf
        repeat(10) { tree = equalWidthColumn(listOf(tree)) }
        // One frame: the root gets one measure. Each column doubles the measures of the node below it.
        tree.measure(root)
        assertEquals(1, tree.measureCount)
        assertEquals(1024, leaf.measureCount)
    }
    // endregion
}
