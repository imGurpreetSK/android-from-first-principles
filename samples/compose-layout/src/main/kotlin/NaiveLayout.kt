// region types
// A measured layout. The real Placeable also has the place functions that the parent calls.
data class Placeable(val width: Int, val height: Int)

fun interface Measurable {
    fun measure(constraints: Constraints): Placeable
}

// Measures the children and returns the size of the node. The real MeasurePolicy also returns a placement block.
fun interface MeasurePolicy {
    fun measure(children: List<Measurable>, constraints: Constraints): Placeable
}

// Gets the measurable that it wraps and the constraints from the modifier to its left.
fun interface LayoutModifier {
    fun measure(wrapped: Measurable, constraints: Constraints): Placeable
}
// endregion

// region node
class Node(
    private val policy: MeasurePolicy,
    private val modifiers: List<LayoutModifier> = emptyList(),
    private val children: List<Node> = emptyList(),
) : Measurable {
    var measureCount = 0
        private set

    // The fold starts at the inner measurable, which runs the policy.
    // It wraps that measurable in each modifier, from the last modifier to the first. So the first modifier is the outer measurable. It gets the constraints of the parent.
    private val outer: Measurable =
        modifiers.foldRight(Measurable { constraints -> policy.measure(children, constraints) }) { modifier, wrapped ->
            Measurable { constraints -> modifier.measure(wrapped, constraints) }
        }

    override fun measure(constraints: Constraints): Placeable {
        measureCount++
        return outer.measure(constraints)
    }
}
// endregion

// A node with no children that wants the given size.
fun leaf(width: Int, height: Int, modifiers: List<LayoutModifier> = emptyList()) = Node(
    MeasurePolicy { _, constraints -> Placeable(constraints.constrainWidth(width), constraints.constrainHeight(height)) },
    modifiers,
)
