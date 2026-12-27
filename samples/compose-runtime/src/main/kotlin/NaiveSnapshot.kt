// region state
// A record keeps one value and the id of the snapshot that wrote it.
class Record<T>(val snapshotId: Int, var value: T)

class NaiveState<T>(initial: T) {
    // Id 0 is lower than each snapshot id, so each snapshot can read the initial record.
    private val records = mutableListOf(Record(0, initial))

    var value: T
        get() {
            // Outside a snapshot, a read sees each record of each snapshot that applied.
            val snapshot = currentSnapshot ?: return readable(Int.MAX_VALUE, openIds).value
            snapshot.readObserver(this)
            return readable(snapshot.id, snapshot.invalid).value
        }
        set(newValue) {
            // The rebuild has no global writes. Each write goes through a snapshot and its apply.
            val snapshot = checkNotNull(currentSnapshot) { "Write state only in a mutable snapshot." }
            snapshot.writeObserver(this)
            snapshot.modified += this
            val own = records.find { it.snapshotId == snapshot.id }
            if (own != null) own.value = newValue else records += Record(snapshot.id, newValue)
        }

    // The newest record that a snapshot can see: its id is not higher than the snapshot id,
    // and it does not come from a snapshot that was open when the snapshot started.
    fun readable(id: Int, invalid: Set<Int>): Record<T> =
        records.filter { it.snapshotId <= id && it.snapshotId !in invalid }.maxBy { it.snapshotId }
}
// endregion

// region snapshot
class NaiveSnapshot(
    val id: Int,
    val invalid: Set<Int>,
    val readObserver: (NaiveState<*>) -> Unit,
    val writeObserver: (NaiveState<*>) -> Unit,
) {
    val modified = mutableSetOf<NaiveState<*>>()

    // Each read and each write in block goes to this snapshot.
    fun <R> enter(block: () -> R): R {
        val previous = currentSnapshot
        currentSnapshot = this
        try {
            return block()
        } finally {
            currentSnapshot = previous
        }
    }
    // endregion

    // region apply
    // Apply only makes the records of this snapshot visible.
    // It does not compare them with the records that other snapshots applied after its start.
    fun apply(): Boolean {
        openIds -= id
        applyObservers.forEach { it(modified.toSet()) }
        return true
    }
    // endregion
}

// region take
private var nextId = 1

// The ids of the snapshots that did not apply yet. No other snapshot reads their records.
private val openIds = mutableSetOf<Int>()
private var currentSnapshot: NaiveSnapshot? = null
private val applyObservers = mutableListOf<(Set<NaiveState<*>>) -> Unit>()

fun takeMutableSnapshot(
    readObserver: (NaiveState<*>) -> Unit = {},
    writeObserver: (NaiveState<*>) -> Unit = {},
): NaiveSnapshot {
    // A copy of openIds: a snapshot that applies later stays invisible to this snapshot.
    val snapshot = NaiveSnapshot(nextId++, openIds.toSet(), readObserver, writeObserver)
    openIds += snapshot.id
    return snapshot
}

// After each apply, the observer gets the set of states that the snapshot wrote.
fun registerApplyObserver(observer: (Set<NaiveState<*>>) -> Unit) {
    applyObservers += observer
}
// endregion
