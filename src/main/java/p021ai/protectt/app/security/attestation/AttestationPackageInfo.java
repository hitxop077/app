package p021ai.protectt.app.security.attestation;

import java.io.UnsupportedEncodingException;
import java.security.cert.CertificateParsingException;
import java.util.Objects;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encodable;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AttestationPackageInfo implements Comparable<AttestationPackageInfo> {
    private static final int PACKAGE_NAME_INDEX = 0;
    private static final int VERSION_INDEX = 1;
    private final String packageName;
    private final long version;

    public AttestationPackageInfo(String str, long j10) {
        this.packageName = str;
        this.version = j10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttestationPackageInfo)) {
            return false;
        }
        AttestationPackageInfo attestationPackageInfo = (AttestationPackageInfo) obj;
        return Objects.equals(this.packageName, attestationPackageInfo.packageName) && this.version == attestationPackageInfo.version;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public long getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Objects.hash(this.packageName, Long.valueOf(this.version));
    }

    public String toString() {
        return getPackageName();
    }

    @Override // java.lang.Comparable
    public int compareTo(AttestationPackageInfo attestationPackageInfo) {
        int iCompareTo = this.packageName.compareTo(attestationPackageInfo.packageName);
        return iCompareTo != 0 ? iCompareTo : Long.compare(this.version, attestationPackageInfo.version);
    }

    public AttestationPackageInfo(ASN1Encodable aSN1Encodable) throws CertificateParsingException {
        if (aSN1Encodable instanceof ASN1Sequence) {
            ASN1Sequence aSN1Sequence = (ASN1Sequence) aSN1Encodable;
            try {
                this.packageName = Asn1Utils.getStringFromAsn1OctetStreamAssumingUTF8(aSN1Sequence.getObjectAt(0));
                this.version = Asn1Utils.getLongFromAsn1(aSN1Sequence.getObjectAt(1)).longValue();
                return;
            } catch (UnsupportedEncodingException e10) {
                throw new CertificateParsingException("Converting octet stream to String triggered an UnsupportedEncodingException", e10);
            }
        }
        throw new CertificateParsingException("Expected sequence for AttestationPackageInfo, found ".concat(aSN1Encodable.getClass().getName()));
    }
}
