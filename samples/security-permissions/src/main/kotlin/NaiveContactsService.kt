// region call
// The same value as Process.INVALID_UID. A request has this UID until FakeTransport stamps the real UID on it.
const val INVALID_UID = -1

// A stand-in for one Binder call. The app that sends it writes callerPackage, so the app can write any package name.
data class Request(val callerPackage: String, val callingUid: Int = INVALID_UID)

// A stand-in for the binder driver. It stamps the UID of the sender on each call, over any value in the request.
// Thus the sender cannot choose callingUid. Binder.getCallingUid() also gives the UID of the sender process, not a value from the caller.
class FakeTransport(private val service: NaiveContactsService) {
    fun send(senderUid: Int, request: Request): List<String> = service.query(request.copy(callingUid = senderUid))
}
// endregion

// region service
class NaiveContactsService(private val permissions: NaivePermissionManager, private val contacts: List<String>) {
    fun query(request: Request): List<String> {
        // The flaw: the service finds the UID from callerPackage, a value that the caller wrote. It does not read callingUid.
        val uid = permissions.uidOf(request.callerPackage)
        if (!permissions.isGranted(uid, READ_CONTACTS)) {
            throw SecurityException("${request.callerPackage} does not have $READ_CONTACTS")
        }
        return contacts
    }
}
// endregion
