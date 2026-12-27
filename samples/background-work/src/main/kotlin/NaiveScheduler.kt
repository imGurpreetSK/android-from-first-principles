// region scheduler
// A job scheduler in the app process. runJob is the app code that does the work of a job.
class NaiveScheduler(
    private val clock: FakeClock,
    private val process: Process,
    private val device: Device,
    private val runJob: (String) -> Unit,
) {
    private class Job(val name: String, val runAt: Long, val requiresCharging: Boolean)

    // The list of jobs is in the memory of the process.
    private val jobs = mutableListOf<Job>()

    fun schedule(name: String, runAt: Long, requiresCharging: Boolean = false) {
        jobs += Job(name, runAt, requiresCharging)
        // Each job gets its own timer, so each job wakes the device at its own time.
        process.postAt(runAt) {
            device.wakeUp()
            runReadyJobs()
        }
    }

    // The app calls this when the state of the device changes, for example when the charger connects.
    fun onDeviceChanged() = runReadyJobs()

    private fun runReadyJobs() {
        val ready = jobs.filter { it.runAt <= clock.now && (!it.requiresCharging || device.charging) }
        jobs -= ready
        ready.forEach { runJob(it.name) }
    }
}
// endregion
