import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class NaiveStoreTest {
    @Test
    fun query_returnsRowsInInsertOrder() {
        val store = NaiveStore()
        store.insert("notes", "a")
        store.insert("notes", "b")
        assertEquals(listOf("a", "b"), store.query("notes"))
    }

    @Test
    fun insert_notifiesOnlyObserversOfThatTable() {
        val store = NaiveStore()
        var notesCalls = 0
        var tagsCalls = 0
        store.observe("notes") { notesCalls++ }
        store.observe("tags") { tagsCalls++ }
        store.insert("notes", "a")
        assertEquals(1, notesCalls)
        assertEquals(0, tagsCalls)
    }

    @Test
    fun rollback_restoresRowsOfTransactionStart() {
        val store = NaiveStore()
        store.insert("notes", "a")
        store.beginTransaction()
        store.insert("notes", "b")
        store.rollback()
        assertEquals(listOf("a"), store.query("notes"))
    }

    @Test
    fun observer_seesCommittedRow_afterCommit() {
        val store = NaiveStore()
        val seen = mutableListOf<List<String>>()
        store.observe("notes") { seen += store.query("notes") }
        store.beginTransaction()
        store.insert("notes", "a")
        store.commit()
        assertEquals(listOf("a"), seen.last())
    }

    // region breaking
    @Test
    fun naiveStore_emitsUncommittedRow_whenTransactionRollsBack() {
        val store = NaiveStore()
        val seen = mutableListOf<List<String>>()
        store.observe("notes") { seen += store.query("notes") }
        store.beginTransaction()
        store.insert("notes", "draft")
        store.rollback()
        assertEquals(emptyList<String>(), store.query("notes"))
        // The observer saw a row that no longer exists, and no later notification removes it.
        assertEquals(listOf(listOf("draft")), seen)
    }
    // endregion
}
