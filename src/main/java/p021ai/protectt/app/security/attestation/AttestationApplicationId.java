package p021ai.protectt.app.security.attestation;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateParsingException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encodable;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AttestationApplicationId implements Comparable<AttestationApplicationId> {
    private static final int PACKAGE_INFOS_INDEX = 0;
    private static final int SIGNATURE_DIGESTS_INDEX = 1;
    private final List<AttestationPackageInfo> packageInfos;
    private final List<byte[]> signatureDigests;

    /* JADX INFO: compiled from: Obfuscated */
    public class ByteArrayComparator implements Comparator<byte[]> {
        private ByteArrayComparator() {
        }

        @Override // java.util.Comparator
        public int compare(byte[] bArr, byte[] bArr2) {
            int iCompare = Integer.compare(bArr.length, bArr2.length);
            if (iCompare != 0) {
                return iCompare;
            }
            for (int i10 = 0; i10 < bArr.length; i10++) {
                iCompare = Byte.compare(bArr[i10], bArr2[i10]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return iCompare;
        }
    }

    public AttestationApplicationId(Context context) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getPackageManager();
        String[] packagesForUid = packageManager.getPackagesForUid(context.getApplicationInfo().uid);
        if (packagesForUid == null || packagesForUid.length == 0) {
            throw new PackageManager.NameNotFoundException("No names found for uid");
        }
        this.packageInfos = new ArrayList();
        for (String str : packagesForUid) {
            this.packageInfos.add(new AttestationPackageInfo(str, packageManager.getPackageInfo(str, 0).versionCode));
        }
        this.packageInfos.sort(null);
        this.signatureDigests = new ArrayList();
        for (Signature signature : packageManager.getPackageInfo(packagesForUid[0], 64).signatures) {
            this.signatureDigests.add(MessageDigest.getInstance("SHA-256").digest(signature.toByteArray()));
        }
        this.signatureDigests.sort(new ByteArrayComparator());
    }

    private List<AttestationPackageInfo> parseAttestationPackageInfos(ASN1Encodable aSN1Encodable) throws CertificateParsingException {
        if (!(aSN1Encodable instanceof ASN1Set)) {
            throw new CertificateParsingException("Expected set for AttestationApplicationsInfos, found ".concat(aSN1Encodable.getClass().getName()));
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ASN1Encodable> it2 = ((ASN1Set) aSN1Encodable).iterator();
        while (it2.hasNext()) {
            arrayList.add(new AttestationPackageInfo(it2.next()));
        }
        return arrayList;
    }

    private List<byte[]> parseSignatures(ASN1Encodable aSN1Encodable) throws CertificateParsingException {
        if (!(aSN1Encodable instanceof ASN1Set)) {
            throw new CertificateParsingException("Expected set for Signature digests, found ".concat(aSN1Encodable.getClass().getName()));
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ASN1Encodable> it2 = ((ASN1Set) aSN1Encodable).iterator();
        while (it2.hasNext()) {
            arrayList.add(Asn1Utils.getByteArrayFromAsn1(it2.next()));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttestationApplicationId)) {
            return false;
        }
        AttestationApplicationId attestationApplicationId = (AttestationApplicationId) obj;
        return Objects.equals(this.packageInfos, attestationApplicationId.packageInfos) && Objects.equals(this.signatureDigests, attestationApplicationId.signatureDigests);
    }

    public List<AttestationPackageInfo> getAttestationPackageInfos() {
        return this.packageInfos;
    }

    public List<byte[]> getSignatureDigests() {
        return this.signatureDigests;
    }

    public int hashCode() {
        return Objects.hash(this.packageInfos, this.signatureDigests);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        this.packageInfos.size();
        Iterator<AttestationPackageInfo> it2 = this.packageInfos.iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
        }
        sb2.append('|');
        this.signatureDigests.size();
        for (byte[] bArr : this.signatureDigests) {
            for (byte b10 : bArr) {
                sb2.append(String.format("%02X ", Byte.valueOf(b10)));
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(AttestationApplicationId attestationApplicationId) {
        int iCompare = Integer.compare(this.packageInfos.size(), attestationApplicationId.packageInfos.size());
        if (iCompare != 0) {
            return iCompare;
        }
        for (int i10 = 0; i10 < this.packageInfos.size(); i10++) {
            int iCompareTo = this.packageInfos.get(i10).compareTo(attestationApplicationId.packageInfos.get(i10));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        int iCompare2 = Integer.compare(this.signatureDigests.size(), attestationApplicationId.signatureDigests.size());
        if (iCompare2 != 0) {
            return iCompare2;
        }
        ByteArrayComparator byteArrayComparator = new ByteArrayComparator();
        for (int i11 = 0; i11 < this.signatureDigests.size(); i11++) {
            iCompare2 = byteArrayComparator.compare(this.signatureDigests.get(i11), attestationApplicationId.signatureDigests.get(i11));
            if (iCompare2 != 0) {
                return iCompare2;
            }
        }
        return iCompare2;
    }

    public AttestationApplicationId(ASN1Encodable aSN1Encodable) throws CertificateParsingException {
        if (aSN1Encodable instanceof ASN1Sequence) {
            ASN1Sequence aSN1Sequence = (ASN1Sequence) aSN1Encodable;
            List<AttestationPackageInfo> attestationPackageInfos = parseAttestationPackageInfos(aSN1Sequence.getObjectAt(0));
            this.packageInfos = attestationPackageInfos;
            attestationPackageInfos.sort(null);
            List<byte[]> signatures = parseSignatures(aSN1Sequence.getObjectAt(1));
            this.signatureDigests = signatures;
            signatures.sort(new ByteArrayComparator());
            return;
        }
        throw new CertificateParsingException("Expected sequence for AttestationApplicationId, found ".concat(aSN1Encodable.getClass().getName()));
    }
}
