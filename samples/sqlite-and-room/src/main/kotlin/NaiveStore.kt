// region store
// NaiveStore stands for a database: a map from each table name to its rows.
class NaiveStore {
    private var tables = mapOf<String, List<String>>()

    // This map keeps the tables of the transaction start. A rollback puts them back.
    private var atTransactionStart: Map<String, List<String>>? = null

    private val observers = mutableMapOf<String, MutableList<() -> Unit>>()

    fun query(table: String): List<String> = tables[table].orEmpty()

    // An observer gets no rows. It runs its query again.
    fun observe(table: String, observer: () -> Unit) {
        observers.getOrPut(table) { mutableListOf() } += observer
    }

    fun insert(table: String, row: String) {
        tables = tables + (table to (query(table) + row))
        // The flaw: each write notifies the observers of the table at once, also inside a transaction.
        observers[table]?.forEach { it() }
    }

    fun beginTransaction() {
        atTransactionStart = tables
    }

    fun commit() {
        atTransactionStart = null
    }

    fun rollback() {
        tables = atTransactionStart!!
        atTransactionStart = null
    }
}
// endregion
