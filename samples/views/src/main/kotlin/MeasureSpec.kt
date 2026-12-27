// region spec
// A spec packs a mode and a size in one Int, so a measure pass makes no spec objects.
object MeasureSpec {
    private const val MODE_SHIFT = 30
    private const val MODE_MASK = 0x3 shl MODE_SHIFT

    const val UNSPECIFIED = 0 shl MODE_SHIFT
    const val EXACTLY = 1 shl MODE_SHIFT
    const val AT_MOST = 2 shl MODE_SHIFT

    fun make(size: Int, mode: Int): Int = (size and MODE_MASK.inv()) or (mode and MODE_MASK)

    fun mode(spec: Int): Int = spec and MODE_MASK

    fun size(spec: Int): Int = spec and MODE_MASK.inv()

    // The size that a node gets when it wants `desired` and its parent gives `spec`.
    fun resolve(desired: Int, spec: Int): Int = when (mode(spec)) {
        EXACTLY -> size(spec)
        AT_MOST -> minOf(desired, size(spec))
        else -> desired
    }
}
// endregion
