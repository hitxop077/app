package p021ai.protectt.app.security.attestation.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
class LazyEncodedSequence extends ASN1Sequence {
    private byte[] encoded;

    public LazyEncodedSequence(byte[] bArr) throws IOException {
        if (bArr == null) {
            throw new NullPointerException("'encoded' cannot be null");
        }
        this.encoded = bArr;
    }

    private synchronized void force() {
        if (this.encoded != null) {
            ASN1InputStream aSN1InputStream = new ASN1InputStream(this.encoded, true);
            try {
                ASN1EncodableVector vector = aSN1InputStream.readVector();
                aSN1InputStream.close();
                this.elements = vector.takeElements();
                this.encoded = null;
            } catch (IOException e10) {
                throw new ASN1ParsingException("malformed ASN.1: " + e10, e10);
            }
        }
    }

    private synchronized byte[] getContents() {
        return this.encoded;
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Primitive
    public void encode(ASN1OutputStream aSN1OutputStream, boolean z10) throws IOException {
        byte[] contents = getContents();
        if (contents != null) {
            aSN1OutputStream.writeEncodingDL(z10, 48, contents);
        } else {
            super.toDLObject().encode(aSN1OutputStream, z10);
        }
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Primitive
    public int encodedLength(boolean z10) throws IOException {
        byte[] contents = getContents();
        return contents != null ? ASN1OutputStream.getLengthOfEncodingDL(z10, contents.length) : super.toDLObject().encodedLength(z10);
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence
    public ASN1Encodable getObjectAt(int i10) {
        force();
        return super.getObjectAt(i10);
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence
    public Enumeration getObjects() {
        byte[] contents = getContents();
        return contents != null ? new LazyConstructionEnumeration(contents) : super.getObjects();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence, p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Primitive, p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Object
    public int hashCode() {
        force();
        return super.hashCode();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence, p021ai.protectt.app.security.attestation.bouncycastle.util.Iterable, java.lang.Iterable
    public Iterator<ASN1Encodable> iterator() {
        force();
        return super.iterator();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence
    public int size() {
        force();
        return super.size();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence
    public ASN1BitString toASN1BitString() {
        return ((ASN1Sequence) toDLObject()).toASN1BitString();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence
    public ASN1External toASN1External() {
        return ((ASN1Sequence) toDLObject()).toASN1External();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence
    public ASN1OctetString toASN1OctetString() {
        return ((ASN1Sequence) toDLObject()).toASN1OctetString();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence
    public ASN1Set toASN1Set() {
        return ((ASN1Sequence) toDLObject()).toASN1Set();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence
    public ASN1Encodable[] toArray() {
        force();
        return super.toArray();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence
    public ASN1Encodable[] toArrayInternal() {
        force();
        return super.toArrayInternal();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence, p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Primitive
    public ASN1Primitive toDERObject() {
        force();
        return super.toDERObject();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence, p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Primitive
    public ASN1Primitive toDLObject() {
        force();
        return super.toDLObject();
    }
}
