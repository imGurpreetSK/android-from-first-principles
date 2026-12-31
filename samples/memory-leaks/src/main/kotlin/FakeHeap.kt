// region heap
// Stands in for the heap of ART. Only gc() frees objects, so the test decides when a GC runs.
class FakeHeap {
    // gc() starts at the roots. In the rebuild, a root stands in for a static field or a local variable of a thread.
    val roots = mutableSetOf<Any>()
    private val objects = mutableSetOf<Any>()
    private val strongReferences = mutableMapOf<Any, MutableSet<Any>>()
    private val weakReferences = mutableListOf<FakeWeakReference>()

    fun <T : Any> allocate(obj: T): T = obj.also { objects += it }

    operator fun contains(obj: Any) = obj in objects

    fun addStrongReference(from: Any, to: Any) {
        strongReferences.getOrPut(from) { mutableSetOf() } += to
    }

    // The heap makes each weak reference, so that gc() can find it.
    fun weakReference(referent: Any, queue: FakeReferenceQueue) =
        FakeWeakReference(referent, queue).also { weakReferences += it }

    fun gc() {
        // Mark each object that a path of strong references from a root reaches.
        val marked = mutableSetOf<Any>()
        val toVisit = ArrayDeque<Any>(roots)
        while (toVisit.isNotEmpty()) {
            val obj = toVisit.removeFirst()
            if (marked.add(obj)) toVisit.addAll(strongReferences[obj].orEmpty())
        }
        // Free each object that the loop did not mark.
        objects.retainAll(marked)
        strongReferences.keys.retainAll(marked)
        // Clear each weak reference to a freed object, and put the reference in its queue.
        val cleared = weakReferences.filter { it.get() !in marked }
        weakReferences.removeAll(cleared)
        for (reference in cleared) {
            reference.clear()
            reference.queue.enqueue(reference)
        }
    }
}
// endregion

// region reference
// Stands in for java.lang.ref.WeakReference. gc() does not follow it, so it does not keep its referent on the heap.
class FakeWeakReference(referent: Any, val queue: FakeReferenceQueue) {
    private var referent: Any? = referent

    fun get(): Any? = referent

    fun clear() {
        referent = null
    }
}

// Stands in for java.lang.ref.ReferenceQueue.
class FakeReferenceQueue {
    private val references = ArrayDeque<FakeWeakReference>()

    fun enqueue(reference: FakeWeakReference) {
        references.addLast(reference)
    }

    // Returns a reference that gc() put in the queue, or null.
    fun poll(): FakeWeakReference? = references.removeFirstOrNull()
}
// endregion
