package p021ai.protectt.app.security.attestation;

import java.security.cert.CertificateParsingException;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encodable;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RootOfTrust {
    private static final int DEVICE_LOCKED_INDEX = 1;
    public static final int KM_VERIFIED_BOOT_FAILED = 3;
    public static final int KM_VERIFIED_BOOT_SELF_SIGNED = 1;
    public static final int KM_VERIFIED_BOOT_UNVERIFIED = 2;
    public static final int KM_VERIFIED_BOOT_VERIFIED = 0;
    private static final int VERIFIED_BOOT_HASH_INDEX = 3;
    private static final int VERIFIED_BOOT_KEY_INDEX = 0;
    private static final int VERIFIED_BOOT_STATE_INDEX = 2;
    private static byte[] verifiedBootHash;
    private static byte[] verifiedBootKey;
    private final boolean deviceLocked;
    private final int verifiedBootState;

    public RootOfTrust(ASN1Encodable aSN1Encodable) throws CertificateParsingException {
        if (!(aSN1Encodable instanceof ASN1Sequence)) {
            throw new CertificateParsingException("Expected sequence for root of trust, found ".concat(aSN1Encodable.getClass().getName()));
        }
        ASN1Sequence aSN1Sequence = (ASN1Sequence) aSN1Encodable;
        verifiedBootKey = Asn1Utils.getByteArrayFromAsn1(aSN1Sequence.getObjectAt(0));
        this.deviceLocked = Asn1Utils.getBooleanFromAsn1(aSN1Sequence.getObjectAt(1));
        this.verifiedBootState = Asn1Utils.getIntegerFromAsn1(aSN1Sequence.getObjectAt(2));
        if (aSN1Sequence.size() == 3) {
            verifiedBootHash = null;
        } else {
            verifiedBootHash = Asn1Utils.getByteArrayFromAsn1(aSN1Sequence.getObjectAt(3));
        }
    }

    public static byte[] getVerifiedBootHash() {
        return verifiedBootHash;
    }

    public static byte[] getVerifiedBootKey() {
        return verifiedBootKey;
    }

    public static String verifiedBootStateToString(int i10) {
        if (i10 == 0) {
            return "Verified";
        }
        if (i10 == 1) {
            return "Self-signed";
        }
        if (i10 == 2) {
            return "Unverified";
        }
        if (i10 == 3) {
            return "Failed";
        }
        return "Unknown (" + i10 + ")";
    }

    public int getVerifiedBootState() {
        return this.verifiedBootState;
    }

    public boolean isDeviceLocked() {
        return this.deviceLocked;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Verified boot Key: ");
        AttestationHelper.Companion companion = AttestationHelper.INSTANCE;
        sb2.append(companion.encodeToBase64(verifiedBootKey));
        sb2.append(" (base64)\nDevice locked: ");
        sb2.append(this.deviceLocked);
        sb2.append("\nVerified boot state: ");
        sb2.append(verifiedBootStateToString(this.verifiedBootState));
        sb2.append('\n');
        if (verifiedBootHash != null) {
            sb2.append("Verified boot hash: ");
            sb2.append(companion.encodeToBase64(verifiedBootHash));
            sb2.append(" (base64)");
        }
        return sb2.toString();
    }
}
