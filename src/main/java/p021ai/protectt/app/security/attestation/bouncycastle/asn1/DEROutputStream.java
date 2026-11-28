package p021ai.protectt.app.security.attestation.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
class DEROutputStream extends DLOutputStream {
    public DEROutputStream(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.DLOutputStream, p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1OutputStream
    public void writeElements(ASN1Encodable[] aSN1EncodableArr) throws IOException {
        for (ASN1Encodable aSN1Encodable : aSN1EncodableArr) {
            aSN1Encodable.toASN1Primitive().toDERObject().encode(this, true);
        }
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.DLOutputStream, p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1OutputStream
    public void writePrimitive(ASN1Primitive aSN1Primitive, boolean z10) throws IOException {
        aSN1Primitive.toDERObject().encode(this, z10);
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.DLOutputStream, p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1OutputStream
    public void writePrimitives(ASN1Primitive[] aSN1PrimitiveArr) throws IOException {
        for (ASN1Primitive aSN1Primitive : aSN1PrimitiveArr) {
            aSN1Primitive.toDERObject().encode(this, true);
        }
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1OutputStream
    public DEROutputStream getDERSubStream() {
        return this;
    }
}
