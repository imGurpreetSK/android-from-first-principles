import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class EqualWidthColumnTest {
    private val root = Constraints(maxWidth = 200, maxHeight = 200)

    @Test
    fun equalWidthColumn_isAsWideAsWidestChild_andAsTallAsAllChildren() {
        val column = equalWidthColumn(listOf(leaf(30, 10), leaf(50, 20)))
        assertEquals(Placeable(50, 30), column.measure(root))
    }
}
