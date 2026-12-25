import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class NaiveRecomposerTest {
    @Test
    fun apply_doesNotRunScope_beforeRecompose() {
        val count = NaiveState(0)
        val seen = mutableListOf<Int>()
        NaiveRecomposer().compose { seen += count.value }

        val event = takeMutableSnapshot()
        event.enter { count.value = 1 }
        event.apply()

        assertEquals(listOf(0), seen)
    }

    @Test
    fun recompose_runsAgainOnlyTheScopeThatReadTheChangedState() {
        val count = NaiveState(0)
        val name = NaiveState("Ada")
        val seenCounts = mutableListOf<Int>()
        val seenNames = mutableListOf<String>()
        val recomposer = NaiveRecomposer()
        recomposer.compose { seenCounts += count.value }
        recomposer.compose { seenNames += name.value }

        val event = takeMutableSnapshot()
        event.enter { count.value = 1 }
        event.apply()
        recomposer.recompose()

        assertEquals(listOf(0, 1), seenCounts)
        assertEquals(listOf("Ada"), seenNames)
    }
}
