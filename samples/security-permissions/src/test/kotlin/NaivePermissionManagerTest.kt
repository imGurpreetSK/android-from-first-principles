import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class NaivePermissionManagerTest {
    private val permissions = NaivePermissionManager()

    @Test
    fun normalPermission_isGrantedAtInstall() {
        val uid = permissions.install("com.example.browser", listOf(INTERNET))
        assertTrue(permissions.isGranted(uid, INTERNET))
    }

    @Test
    fun dangerousPermission_isNotGrantedUntilUserGrants() {
        val uid = permissions.install("com.example.dialer", listOf(READ_CONTACTS))
        assertFalse(permissions.isGranted(uid, READ_CONTACTS))

        permissions.userGrants("com.example.dialer", READ_CONTACTS)
        assertTrue(permissions.isGranted(uid, READ_CONTACTS))
    }
}
