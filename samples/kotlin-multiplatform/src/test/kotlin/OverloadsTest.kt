import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class OverloadsTest {
    private val anyFoo = Fn("foo", "Any", "commonMain")
    private val intFoo = Fn("foo", "Int", "jvmMain")

    @Test
    fun resolve_picksIntOverload_forIntArgument_inAnyOrder() {
        val call = Call("foo", "Int", "commonMain")
        assertEquals(intFoo, resolve(call, listOf(anyFoo, intFoo)))
        assertEquals(intFoo, resolve(call, listOf(intFoo, anyFoo)))
    }

    @Test
    fun resolve_picksAnyOverload_forAnyArgument() {
        assertEquals(anyFoo, resolve(Call("foo", "Any", "commonMain"), listOf(anyFoo, intFoo)))
    }

    @Test
    fun resolve_throws_whenNoFunctionAcceptsArgument() {
        assertThrows<IllegalStateException> { resolve(Call("foo", "Any", "commonMain"), listOf(intFoo)) }
    }
}
