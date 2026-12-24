// region clock
// A fake clock in minutes. The test moves the time, and each timer runs at its time. Thus no test waits.
class FakeClock {
    var now = 0L
        private set
    private val timers = mutableListOf<Pair<Long, () -> Unit>>()

    fun at(time: Long, action: () -> Unit) {
        require(time >= now) { "The time $time is before now ($now)." }
        timers += time to action
        timers.sortBy { it.first } // The sort is stable, so timers with the same time run in the order of the calls.
    }

    fun advanceTo(time: Long) {
        while (timers.isNotEmpty() && timers.first().first <= time) {
            val (timerTime, action) = timers.removeAt(0)
            now = timerTime
            action()
        }
        now = time
    }
}
// endregion

// region device
// A stand-in for the device. An idle device sleeps, so each timer that goes off on it must wake it first.
class Device(val idle: Boolean = false) {
    var charging = false
    var wakeups = 0
        private set

    fun wakeUp() {
        if (idle) wakeups++ // An awake device needs no wakeup.
    }
}
// endregion

// region process
// A stand-in for the app process. Its timers are in its memory, so they stop when the process dies.
class Process(private val clock: FakeClock) {
    private var alive = true

    fun postAt(time: Long, action: () -> Unit) = clock.at(time) { if (alive) action() }

    fun kill() {
        alive = false
    }
}
// endregion
