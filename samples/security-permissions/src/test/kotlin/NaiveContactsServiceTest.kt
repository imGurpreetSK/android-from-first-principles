import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class NaiveContactsServiceTest {
    // region setup
    private val contacts = listOf("Ada", "Grace")
    private val permissions = NaivePermissionManager()
    private val dialer = permissions.install("com.example.dialer", listOf(READ_CONTACTS))
    private val evil = permissions.install("com.example.evil", emptyList())
    private val transport = FakeTransport(NaiveContactsService(permissions, contacts))

    init {
        // The user taps Allow for the dialer. The evil app requests no permission.
        permissions.userGrants("com.example.dialer", READ_CONTACTS)
    }
    // endregion

    @Test
    fun grantedCaller_getsContacts() {
        assertEquals(contacts, transport.send(dialer, Request("com.example.dialer")))
    }

    @Test
    fun ungrantedCaller_getsSecurityException() {
        assertThrows<SecurityException> { transport.send(evil, Request("com.example.evil")) }
    }

    // region flaw
    @Test
    fun naiveService_returnsContacts_whenCallerNamesAnotherPackage() {
        // The evil app sends the call, but it writes the package name of the dialer.
        val result = transport.send(evil, Request(callerPackage = "com.example.dialer"))
        assertEquals(contacts, result)
    }
    // endregion
}
