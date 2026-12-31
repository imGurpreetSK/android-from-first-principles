import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class FakeHeapTest {
    private val heap = FakeHeap()
    private val queue = FakeReferenceQueue()

    @Test
    fun gc_keepsWhatRootsReach_andFreesTheRest() {
        val root = heap.allocate(Any())
        val child = heap.allocate(Any())
        val grandchild = heap.allocate(Any())
        val cycleA = heap.allocate(Any())
        val cycleB = heap.allocate(Any())
        heap.roots += root
        heap.addStrongReference(root, child)
        heap.addStrongReference(child, grandchild)
        // The two objects keep each other, but no root reaches them.
        heap.addStrongReference(cycleA, cycleB)
        heap.addStrongReference(cycleB, cycleA)

        heap.gc()

        assertTrue(root in heap)
        assertTrue(child in heap)
        assertTrue(grandchild in heap)
        assertFalse(cycleA in heap)
        assertFalse(cycleB in heap)
    }

    @Test
    fun gc_clearsWeakReferenceAndEnqueuesItOnce_whenItFreesTheReferent() {
        val obj = heap.allocate(Any())
        val reference = heap.weakReference(obj, queue)
        assertSame(obj, reference.get())
        assertNull(queue.poll())

        heap.gc()

        assertFalse(obj in heap)
        assertNull(reference.get())
        assertSame(reference, queue.poll())
        heap.gc()
        assertNull(queue.poll())
    }

    @Test
    fun gc_keepsWeakReference_whenARootReachesTheReferent() {
        val obj = heap.allocate(Any())
        heap.roots += obj
        val reference = heap.weakReference(obj, queue)

        heap.gc()

        assertSame(obj, reference.get())
        assertNull(queue.poll())
    }
}
