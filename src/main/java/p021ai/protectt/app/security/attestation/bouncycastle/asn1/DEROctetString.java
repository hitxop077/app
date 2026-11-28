package p021ai.protectt.app.security.attestation.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class DEROctetString extends ASN1OctetString {
    public DEROctetString(byte[] bArr) {
        super(bArr);
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Primitive
    public void encode(ASN1OutputStream aSN1OutputStream, boolean z10) throws IOException {
        aSN1OutputStream.writeEncodingDL(z10, 4, this.string);
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Primitive
    public boolean encodeConstructed() {
        return false;
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Primitive
    public int encodedLength(boolean z10) {
        return ASN1OutputStream.getLengthOfEncodingDL(z10, this.string.length);
    }

    public DEROctetString(ASN1Encodable aSN1Encodable) throws IOException {
        super(aSN1Encodable.toASN1Primitive().getEncoded(ASN1Encoding.DER));
    }

    public static void encode(ASN1OutputStream aSN1OutputStream, boolean z10, byte[] bArr, int i10, int i11) throws IOException {
        aSN1OutputStream.writeEncodingDL(z10, 4, bArr, i10, i11);
    }

    public static int encodedLength(boolean z10, int i10) {
        return ASN1OutputStream.getLengthOfEncodingDL(z10, i10);
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1OctetString, p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Primitive
    public ASN1Primitive toDERObject() {
        return this;
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1OctetString, p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Primitive
    public ASN1Primitive toDLObject() {
        return this;
    }
}
