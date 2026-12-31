// region model
// Cert stands in for a signing certificate. The fingerprint identifies the certificate.
data class Cert(val fingerprint: String)

// INSTALLED_DATA has the value of CertCapabilities.INSTALLED_DATA in SigningDetails.java.
// With this flag on an old signer, an update accepts the data of an installed app that the old signer signed.
const val INSTALLED_DATA = 1

// PastSigner is an old signer from the proof-of-rotation lineage of an APK.
// flags holds the capabilities that the newer signers still give to this signer.
data class PastSigner(val cert: Cert, val flags: Int)

data class Apk(
    val packageName: String,
    val versionCode: Long,
    val signer: Cert,
    // The list starts with the oldest signer. If the key never rotated, the list is empty.
    val pastSigners: List<PastSigner> = emptyList(),
)
// endregion

// region check
// The check uses one certificate as the identity of the app for all time. It does not read pastSigners.
object NaiveUpdateCheck {
    fun allows(installed: Apk, update: Apk): Boolean =
        update.signer == installed.signer && update.versionCode >= installed.versionCode
}
// endregion
