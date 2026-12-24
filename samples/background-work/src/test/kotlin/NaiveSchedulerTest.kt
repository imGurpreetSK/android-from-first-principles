import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class NaiveSchedulerTest {
    private val clock = FakeClock()
    private val ran = mutableListOf<String>()

    private fun scheduler(device: Device = Device(), process: Process = Process(clock)) =
        NaiveScheduler(clock, process, device) { ran += it }

    @Test
    fun schedule_runsJobAtItsTime() {
        scheduler().schedule("sync", runAt = 10)
        clock.advanceTo(9)
        assertEquals(emptyList<String>(), ran)
        clock.advanceTo(10)
        assertEquals(listOf("sync"), ran)
    }

    @Test
    fun schedule_runsJobsInTheOrderOfTheirTimes() {
        val scheduler = scheduler()
        scheduler.schedule("upload", runAt = 25)
        scheduler.schedule("sync", runAt = 10)
        clock.advanceTo(60)
        assertEquals(listOf("sync", "upload"), ran)
    }

    @Test
    fun schedule_holdsJobUntilChargerConnects_whenJobRequiresCharging() {
        val device = Device()
        val scheduler = scheduler(device)
        scheduler.schedule("backup", runAt = 10, requiresCharging = true)
        clock.advanceTo(30)
        assertEquals(emptyList<String>(), ran)
        device.charging = true
        scheduler.onDeviceChanged()
        assertEquals(listOf("backup"), ran)
    }

    @Test
    fun onDeviceChanged_doesNotRunJobBeforeItsTime() {
        val device = Device()
        val scheduler = scheduler(device)
        scheduler.schedule("backup", runAt = 10, requiresCharging = true)
        device.charging = true
        scheduler.onDeviceChanged()
        assertEquals(emptyList<String>(), ran)
        clock.advanceTo(10)
        assertEquals(listOf("backup"), ran)
    }

    @Test
    fun schedule_doesNotWakeDevice_whenDeviceIsAwake() {
        val device = Device(idle = false)
        val scheduler = scheduler(device)
        scheduler.schedule("sync", runAt = 10)
        scheduler.schedule("upload", runAt = 25)
        clock.advanceTo(60)
        assertEquals(0, device.wakeups)
    }

    // region wakeups
    @Test
    fun naiveScheduler_wakesDeviceForEachJob_whenIdleDeviceHasSpreadJobs() {
        val device = Device(idle = true)
        val scheduler = scheduler(device)
        scheduler.schedule("sync", runAt = 10)
        scheduler.schedule("upload", runAt = 25)
        scheduler.schedule("backup", runAt = 40)
        clock.advanceTo(60)
        assertEquals(3, device.wakeups) // One wakeup for each job, not one for all three.
    }
    // endregion

    // region process-death
    @Test
    fun naiveScheduler_losesJob_whenProcessRestarts() {
        val device = Device()
        val oldProcess = Process(clock)
        scheduler(device, oldProcess).schedule("upload", runAt = 10)
        clock.advanceTo(5)
        oldProcess.kill()
        scheduler(device, Process(clock)) // The restarted process starts with an empty list of jobs.
        clock.advanceTo(60)
        assertEquals(emptyList<String>(), ran)
    }
    // endregion
}
