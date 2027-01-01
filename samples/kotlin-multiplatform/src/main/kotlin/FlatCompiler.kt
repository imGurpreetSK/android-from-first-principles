// region flat
// Compiles one target. Like the compiler before Kotlin 2.0.0, it does not keep common and platform source sets apart.
object FlatCompiler {
    fun compile(platform: SourceSet): Map<Call, Fn> {
        val sourceSets = platform.withDependencies()
        // The flaw: all source sets of the target share one scope, so a call in commonMain also sees the functions of jvmMain.
        val scope = sourceSets.flatMap { it.functions }
        return sourceSets.flatMap { it.calls }.associateWith { resolve(it, scope) }
    }
}
// endregion
