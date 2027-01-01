import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class SourceSetTest {
    @Test
    fun withDependencies_listsEachIndirectDependencyOnce() {
        val commonMain = SourceSet("commonMain")
        val nativeMain = SourceSet("nativeMain", dependsOn = listOf(commonMain))
        val appleMain = SourceSet("appleMain", dependsOn = listOf(nativeMain))
        val iosMain = SourceSet("iosMain", dependsOn = listOf(appleMain, commonMain))
        assertEquals(listOf(iosMain, appleMain, nativeMain, commonMain), iosMain.withDependencies())
    }
}
