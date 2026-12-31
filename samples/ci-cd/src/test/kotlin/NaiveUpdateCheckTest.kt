import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class NaiveUpdateCheckTest {
    @Test
    fun allowsUpdate_withSameSigner_andEqualOrHigherVersionCode() {
        assertTrue(NaiveUpdateCheck.allows(installed, installed))
        assertTrue(NaiveUpdateCheck.allows(installed, installed.copy(versionCode = 3)))
    }

    @Test
    fun rejectsUpdate_withLowerVersionCode() {
        assertFalse(NaiveUpdateCheck.allows(installed, installed.copy(versionCode = 1)))
    }

    @Test
    fun rejectsUpdate_fromUnrelatedSigner_withNoLineage() {
        assertFalse(NaiveUpdateCheck.allows(installed, installed.copy(versionCode = 3, signer = c)))
    }

    @Test
    fun rejectsUpdate_whenLineageHoldsOldSignerWithoutInstalledData() {
        val update = installed.copy(versionCode = 3, signer = b, pastSigners = listOf(PastSigner(a, flags = 0)))
        assertFalse(NaiveUpdateCheck.allows(installed, update))
    }

    // region rotation
    @Test
    fun naiveUpdateCheck_rejectsUpdate_afterKeyRotation() {
        // The developer rotated the key from A to B. Key B signs the update.
        // In the lineage of the update, A signed the certificate of B, and A has the INSTALLED_DATA flag.
        val update = installed.copy(versionCode = 3, signer = b, pastSigners = listOf(PastSigner(a, INSTALLED_DATA)))
        assertFalse(NaiveUpdateCheck.allows(installed, update))
    }
    // endregion
}

private val a = Cert("A")
private val b = Cert("B")
private val c = Cert("C")

// Key A signed the installed app. The key of the installed app never rotated.
private val installed = Apk("com.example.app", versionCode = 2, signer = a)
