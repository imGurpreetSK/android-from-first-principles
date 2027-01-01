// region model
// A function declaration: foo(x: Int) in jvmMain is Fn("foo", "Int", "jvmMain").
data class Fn(val name: String, val paramType: String, val origin: String)

// A call with one argument: foo(42) in commonMain is Call("foo", "Int", "commonMain").
data class Call(val name: String, val argType: String, val origin: String)

// A source set can use its own functions and the functions of each source set that it depends on.
data class SourceSet(
    val name: String,
    val functions: List<Fn> = emptyList(),
    val calls: List<Call> = emptyList(),
    val dependsOn: List<SourceSet> = emptyList(),
)

// The source set and each source set that it depends on, directly or indirectly.
fun SourceSet.withDependencies(): List<SourceSet> =
    (listOf(this) + dependsOn.flatMap { it.withDependencies() }).distinct()
// endregion
