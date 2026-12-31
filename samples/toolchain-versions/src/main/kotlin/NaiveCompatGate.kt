// region types
// Stand-ins for a compat change, an installed app and the device.
data class Change(val id: Long, val name: String, val enableSinceTargetSdk: Int)

data class App(val packageName: String, val targetSdk: Int)

data class Device(val platformSdk: Int)
// endregion

// region gate
// Decides if a targetSdk-gated change is on for one app.
object NaiveCompatGate {
    fun isEnabled(change: Change, app: App, device: Device): Boolean =
        app.targetSdk >= change.enableSinceTargetSdk // The SDK of the device has no effect.
}
// endregion
