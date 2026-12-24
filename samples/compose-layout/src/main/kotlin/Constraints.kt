// region constraints
// The real Constraints packs the four values into one Long. Int.MAX_VALUE means "no limit".
data class Constraints(
    val minWidth: Int = 0,
    val maxWidth: Int = Infinity,
    val minHeight: Int = 0,
    val maxHeight: Int = Infinity,
) {
    // Moves each bound by the offset. A negative offset makes the space smaller, for example for padding.
    fun offset(horizontal: Int, vertical: Int) = Constraints(
        (minWidth + horizontal).coerceAtLeast(0),
        addToMax(maxWidth, horizontal),
        (minHeight + vertical).coerceAtLeast(0),
        addToMax(maxHeight, vertical),
    )

    // Keeps the bounds of other inside these bounds.
    fun constrain(other: Constraints) = Constraints(
        other.minWidth.coerceIn(minWidth, maxWidth),
        other.maxWidth.coerceIn(minWidth, maxWidth),
        other.minHeight.coerceIn(minHeight, maxHeight),
        other.maxHeight.coerceIn(minHeight, maxHeight),
    )

    fun constrainWidth(width: Int) = width.coerceIn(minWidth, maxWidth)

    fun constrainHeight(height: Int) = height.coerceIn(minHeight, maxHeight)

    companion object {
        const val Infinity = Int.MAX_VALUE

        fun fixed(width: Int, height: Int) = Constraints(width, width, height, height)
    }
}

private fun addToMax(max: Int, value: Int) =
    if (max == Constraints.Infinity) max else (max + value).coerceAtLeast(0)
// endregion
