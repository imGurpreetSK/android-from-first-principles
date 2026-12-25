// region recomposer
// A scope is the unit that recomposition runs again.
class Scope(val block: () -> Unit)

class NaiveRecomposer {
    private val readers = mutableMapOf<NaiveState<*>, MutableSet<Scope>>()
    private val invalid = mutableSetOf<Scope>()

    init {
        // An apply marks each scope that read a changed state. The scope runs again only at recompose.
        registerApplyObserver { changed -> changed.forEach { invalid += readers[it].orEmpty() } }
    }

    fun compose(block: () -> Unit) = run(Scope(block))

    // The real Recomposer calls this at the next frame.
    fun recompose() {
        val scopes = invalid.toList()
        invalid.clear()
        scopes.forEach(::run)
    }

    private fun run(scope: Scope) {
        // The read observer links each state that the block reads to the scope.
        val snapshot = takeMutableSnapshot(readObserver = { readers.getOrPut(it) { mutableSetOf() } += scope })
        snapshot.enter(scope.block)
        snapshot.apply()
    }
}
// endregion
