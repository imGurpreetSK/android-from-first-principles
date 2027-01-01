// region task
// A task turns its input files into its output files.
// Parameters are inputs that are not files, for example debuggable. The action gets them.
class Task(
    val name: String,
    val inputs: List<String> = emptyList(),
    val outputs: List<String>,
    val parameters: Map<String, Any> = emptyMap(),
    val dependsOn: List<String> = emptyList(),
    val action: (FakeFileSystem, Map<String, Any>) -> Unit,
)
// endregion

// region run
class NaiveBuild(private val fs: FakeFileSystem) {
    // Runs the target and each task that it depends on. Returns the names of the tasks that ran, in run order.
    // Each build gets the tasks again, so a test can change a parameter between two builds.
    fun run(tasks: List<Task>, target: String): List<String> {
        val ran = mutableListOf<String>()
        for (task in order(tasks.associateBy { it.name }, target)) {
            if (upToDate(task)) continue
            task.action(fs, task.parameters)
            ran += task.name
        }
        return ran
    }
    // endregion

    // region order
    // A depth-first walk adds each task only after each task that it depends on.
    // shortcut: the walk does not detect a cycle in dependsOn, so a cycle overflows the stack. If a test needs a cycle, add a check.
    private fun order(tasks: Map<String, Task>, target: String): List<Task> {
        val sorted = mutableListOf<Task>()
        fun visit(task: Task) {
            if (task in sorted) return
            task.dependsOn.forEach { visit(tasks.getValue(it)) }
            sorted += task
        }
        visit(tasks.getValue(target))
        return sorted
    }
    // endregion

    // region upToDate
    // The rule: each output exists, and the oldest output mtime is not older than the newest input mtime.
    // NaiveBuild keeps no record of earlier builds, so the rule reads only the mtimes of the files that exist now.
    // The rule does not read the bytes of a file or the parameters of a task.
    private fun upToDate(task: Task): Boolean {
        if (task.outputs.any { fs[it] == null }) return false
        val oldestOutput = task.outputs.minOf { fs[it]!!.mtime }
        // If the task has no input files, its outputs are up to date.
        val newestInput = task.inputs.maxOfOrNull { fs[it]!!.mtime } ?: Long.MIN_VALUE
        return oldestOutput >= newestInput
    }
    // endregion
}
