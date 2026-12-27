import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ConstraintsTest {
    @Test
    fun offset_movesEachBound() {
        assertEquals(Constraints(10, 80, 0, 30), Constraints(30, 100, 10, 50).offset(-20, -20))
    }

    @Test
    fun offset_keepsInfinity_andStopsAtZero() {
        assertEquals(Constraints(0, Constraints.Infinity, 0, 0), Constraints(5, Constraints.Infinity, 0, 10).offset(-20, -20))
    }

    @Test
    fun constrain_clampsOtherIntoTheseBounds() {
        assertEquals(Constraints(50, 50, 50, 50), Constraints(0, 180, 0, 180).constrain(Constraints.fixed(50, 50)))
        assertEquals(Constraints(30, 30, 30, 30), Constraints.fixed(30, 30).constrain(Constraints.fixed(50, 50)))
    }

    @Test
    fun constrainWidthAndHeight_clampASize() {
        val constraints = Constraints(10, 20, 10, 20)
        assertEquals(10, constraints.constrainWidth(5))
        assertEquals(20, constraints.constrainHeight(25))
    }
}
