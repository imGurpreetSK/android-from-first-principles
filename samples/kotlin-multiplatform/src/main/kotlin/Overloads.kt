// region resolve
// The rebuild has two types. Int is a subtype of Any.
fun isSubtype(sub: String, sup: String) = sub == sup || sup == "Any"

// Like Kotlin, resolve picks the most specific function that accepts the argument.
fun resolve(call: Call, scope: List<Fn>): Fn {
    val candidates = scope.filter { it.name == call.name && isSubtype(call.argType, it.paramType) }
    // Each other candidate also accepts the parameter type of the most specific function.
    return candidates.singleOrNull { fn -> candidates.all { isSubtype(fn.paramType, it.paramType) } }
        ?: error("Cannot resolve $call")
}
// endregion
