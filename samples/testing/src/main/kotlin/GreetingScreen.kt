// region screen
// A stand-in for a screen with one label. A click loads the greeting on a background thread, for example from the network.
class GreetingScreen(private val looper: FakeMainLooper, private val worker: ScriptedWorker) {
    var label = ""
        private set

    fun click() {
        label = "Loading"
        worker.submit {
            // The label belongs to the main thread, so the job posts the change to the main looper.
            looper.post { label = "Hello" }
        }
    }
}
// endregion
