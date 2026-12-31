import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class NaiveCompatGateTest {
    @Test
    fun isEnabled_returnsTrue_whenTargetSdkIsAboveChangeSdk() {
        // The UUID change of the device prompts.
        val change = Change(id = 263076149, name = "ENABLE_STRICT_VALIDATION", enableSinceTargetSdk = 34)
        assertTrue(NaiveCompatGate.isEnabled(change, App(PACKAGE, targetSdk = 37), Device(platformSdk = 37)))
    }

    @Test
    fun isEnabled_returnsFalse_whenTargetSdkIsBelowChangeSdk() {
        val change = Change(id = 1, name = "CHANGE_SINCE_37", enableSinceTargetSdk = 37)
        assertFalse(NaiveCompatGate.isEnabled(change, App(PACKAGE, targetSdk = 36), Device(platformSdk = 37)))
    }

    // region flaw
    @Test
    fun naiveGate_enablesChange_whenAppTargetsSdkNewerThanDevice() {
        // An APEX module can add a change for an SDK that is newer than the SDK of the device.
        val change = Change(id = 2, name = "CHANGE_SINCE_38", enableSinceTargetSdk = 38)
        assertTrue(NaiveCompatGate.isEnabled(change, App(PACKAGE, targetSdk = 38), Device(platformSdk = 37)))
    }
    // endregion
}

private const val PACKAGE = "com.example.app"
