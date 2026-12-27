// region padding
fun padding(all: Int) = LayoutModifier { wrapped, constraints ->
    val placeable = wrapped.measure(constraints.offset(-2 * all, -2 * all))
    Placeable(constraints.constrainWidth(placeable.width + 2 * all), constraints.constrainHeight(placeable.height + 2 * all))
}
// endregion

// region size
// The target size replaces the constraints from the left, but constrain keeps it inside them.
fun size(width: Int, height: Int) = LayoutModifier { wrapped, constraints ->
    wrapped.measure(constraints.constrain(Constraints.fixed(width, height)))
}
// endregion
