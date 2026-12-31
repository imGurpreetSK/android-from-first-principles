const val INTERNET = "android.permission.INTERNET"
const val READ_CONTACTS = "android.permission.READ_CONTACTS"

// region manager
enum class Protection { NORMAL, DANGEROUS }

// A stand-in for the protection levels that the platform manifest declares.
val protectionLevels = mapOf(
    INTERNET to Protection.NORMAL,
    READ_CONTACTS to Protection.DANGEROUS,
)

// A stand-in for the permission state that the system keeps for each app.
class NaivePermissionManager {
    // The first install gets Process.FIRST_APPLICATION_UID (10000). Each later install gets the next app ID.
    // This rebuild has only user 0, so the UID of an app is its app ID.
    private var nextUid = 10000
    private val uids = mutableMapOf<String, Int>()

    // The grant table: the granted permissions of each UID.
    private val granted = mutableMapOf<Int, MutableSet<String>>()

    fun install(packageName: String, requested: List<String>): Int {
        val uid = nextUid++
        uids[packageName] = uid
        // The system grants a normal permission at install. A dangerous permission stays ungranted until the user grants it.
        granted[uid] = requested.filter { protectionLevels[it] == Protection.NORMAL }.toMutableSet()
        return uid
    }

    // A stand-in for a tap on Allow in the permission dialog.
    fun userGrants(packageName: String, permission: String) {
        granted.getValue(uidOf(packageName)) += permission
    }

    fun uidOf(packageName: String): Int = uids.getValue(packageName)

    fun isGranted(uid: Int, permission: String): Boolean = permission in granted[uid].orEmpty()
}
// endregion
