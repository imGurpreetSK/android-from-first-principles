import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class NaiveBuildTest {
    private val fs = FakeFileSystem()
    private val build = NaiveBuild(fs)

    @Test
    fun run_runsTasksInDependencyOrder() {
        fs.write("Main.kt", "v1")
        assertEquals(listOf("generateBuildConfig", "compile", "dex"), build.run(tasks(), "dex"))
    }

    @Test
    fun run_runsCompileAndDexAgain_whenSourceGetsNewContentAndNewerMtime() {
        fs.write("Main.kt", "v1")
        build.run(tasks(), "dex")
        fs.write("Main.kt", "v2")
        assertEquals(listOf("compile", "dex"), build.run(tasks(), "dex"))
    }

    @Test
    fun run_skipsEachTask_whenNothingChanges() {
        fs.write("Main.kt", "v1")
        build.run(tasks(), "dex")
        assertEquals(emptyList<String>(), build.run(tasks(), "dex"))
    }

    // region restoredSource
    @Test
    fun naiveBuild_skipsCompile_whenSourceRestoredWithOlderTimestamp() {
        fs.write("Main.kt", "v1")
        build.run(tasks(), "dex")
        val v1 = fs["Main.kt"]!! // A saved copy of v1, with its mtime.
        fs.write("Main.kt", "v2")
        build.run(tasks(), "dex")

        // cp -p puts back v1 with its old mtime. Main.class is newer, so NaiveBuild skips compile.
        fs.restore("Main.kt", v1)

        assertEquals(emptyList<String>(), build.run(tasks(), "dex"))
        // Main.class still comes from v2, but the source is v1.
        assertEquals("class(v2, DEBUG = true)", fs.text("Main.class"))
    }
    // endregion

    // region parameter
    @Test
    fun naiveBuild_skipsTask_whenParameterChanges() {
        fs.write("Main.kt", "v1")
        build.run(tasks(debuggable = true), "dex")

        // No file changes, so NaiveBuild skips generateBuildConfig.
        assertEquals(emptyList<String>(), build.run(tasks(debuggable = false), "dex"))
        assertEquals("DEBUG = true", fs.text("BuildConfig.java"))
    }
    // endregion

    // region handEdit
    @Test
    fun naiveBuild_keepsHandEditedOutput() {
        fs.write("Main.kt", "v1")
        build.run(tasks(), "dex")

        // The edit gives classes.dex a newer mtime than Main.class, so NaiveBuild skips dex.
        fs.write("classes.dex", "edited by hand")

        assertEquals(emptyList<String>(), build.run(tasks(), "dex"))
        assertEquals("edited by hand", fs.text("classes.dex"))
    }
    // endregion
}

// region tasks
// A small build. generateBuildConfig writes BuildConfig.java from the debuggable parameter.
// compile turns Main.kt and BuildConfig.java into Main.class. dex turns Main.class into classes.dex.
// The list is not in run order, so NaiveBuild must sort it.
private fun tasks(debuggable: Boolean = true) = listOf(
    Task("dex", inputs = listOf("Main.class"), outputs = listOf("classes.dex"), dependsOn = listOf("compile")) { fs, _ ->
        fs.write("classes.dex", "dex(${fs.text("Main.class")})")
    },
    Task(
        "compile",
        inputs = listOf("Main.kt", "BuildConfig.java"),
        outputs = listOf("Main.class"),
        dependsOn = listOf("generateBuildConfig"),
    ) { fs, _ ->
        fs.write("Main.class", "class(${fs.text("Main.kt")}, ${fs.text("BuildConfig.java")})")
    },
    Task("generateBuildConfig", outputs = listOf("BuildConfig.java"), parameters = mapOf("debuggable" to debuggable)) { fs, parameters ->
        fs.write("BuildConfig.java", "DEBUG = ${parameters["debuggable"]}")
    },
)
// endregion

private fun FakeFileSystem.write(path: String, text: String) = write(path, text.toByteArray())

private fun FakeFileSystem.text(path: String) = get(path)!!.bytes.decodeToString()
