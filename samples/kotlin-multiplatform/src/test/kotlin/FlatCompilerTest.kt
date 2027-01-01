import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class FlatCompilerTest {
    // region setup
    // The example of the K2 migration guide: common code calls foo(42).
    private val commonFoo = Fn("foo", "Any", "commonMain")
    private val jvmFoo = Fn("foo", "Int", "jvmMain")
    private val commonCall = Call("foo", "Int", "commonMain")
    private val commonMain = SourceSet("commonMain", functions = listOf(commonFoo), calls = listOf(commonCall))
    private val jvmMain = SourceSet("jvmMain", functions = listOf(jvmFoo), dependsOn = listOf(commonMain))
    private val jsMain = SourceSet("jsMain", dependsOn = listOf(commonMain)) // jsMain has no foo.
    // endregion

    private val jvmCall = Call("foo", "Int", "jvmMain")
    private val jvmMainWithCall = jvmMain.copy(calls = listOf(jvmCall))

    @Test
    fun compile_resolvesCallsOfPlatformAndCommonSourceSets() {
        assertEquals(setOf(commonCall, jvmCall), FlatCompiler.compile(jvmMainWithCall).keys)
    }

    @Test
    fun compile_bindsPlatformCallToPlatformOverload() {
        assertEquals(jvmFoo, FlatCompiler.compile(jvmMainWithCall)[jvmCall])
    }

    // region flaw
    @Test
    fun flatCompiler_bindsCommonCallToPlatformOverload_onJvmOnly() {
        assertEquals(jvmFoo, FlatCompiler.compile(jvmMain)[commonCall])
        assertEquals(commonFoo, FlatCompiler.compile(jsMain)[commonCall])
    }
    // endregion
}
