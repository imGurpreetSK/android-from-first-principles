// region twoMeasures
// A column that makes each child as wide as the widest child. It measures each child two times:
// first with loose constraints to read the natural width, then with tight constraints at the widest width.
fun equalWidthColumn(children: List<Node>) = Node(
    MeasurePolicy { measurables, constraints ->
        val loose = constraints.copy(minWidth = 0, minHeight = 0)
        val width = measurables.maxOfOrNull { it.measure(loose).width } ?: 0
        val tight = loose.copy(minWidth = width, maxWidth = width)
        val height = measurables.sumOf { it.measure(tight).height }
        Placeable(constraints.constrainWidth(width), constraints.constrainHeight(height))
    },
    children = children,
)
// endregion
