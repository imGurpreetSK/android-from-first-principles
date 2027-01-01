// Stands in for android.app.Activity.
class FakeActivity(private val name: String) {
    override fun toString() = name
}

// region watcher
// If the weak reference to a destroyed activity still returns the activity, the watcher reports a leak.
class NaiveLeakWatcher(private val heap: FakeHeap) {
    private val queue = FakeReferenceQueue()
    val leaks = mutableListOf<FakeActivity>()

    // Runs at the destroy of the activity.
    fun watch(activity: FakeActivity) {
        val reference = heap.weakReference(activity, queue)
        // The flaw: the watcher checks at once. No GC ran after the destroy, so the reference can still return an activity that nothing reaches.
        if (reference.get() != null) leaks += activity
    }
}
// endregion
