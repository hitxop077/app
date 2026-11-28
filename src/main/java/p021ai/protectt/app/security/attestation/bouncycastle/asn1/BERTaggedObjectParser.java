package p021ai.protectt.app.security.attestation.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
class BERTaggedObjectParser implements ASN1TaggedObjectParser {
    final ASN1StreamParser _parser;
    final int _tagClass;
    final int _tagNo;

    public BERTaggedObjectParser(int i10, int i11, ASN1StreamParser aSN1StreamParser) {
        this._tagClass = i10;
        this._tagNo = i11;
        this._parser = aSN1StreamParser;
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.InMemoryRepresentable
    public ASN1Primitive getLoadedObject() throws IOException {
        return this._parser.loadTaggedIL(this._tagClass, this._tagNo);
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObjectParser
    public int getTagClass() {
        return this._tagClass;
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObjectParser
    public int getTagNo() {
        return this._tagNo;
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObjectParser
    public boolean hasContextTag() {
        return this._tagClass == 128;
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObjectParser
    public boolean hasTag(int i10, int i11) {
        return this._tagClass == i10 && this._tagNo == i11;
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObjectParser
    public boolean hasTagClass(int i10) {
        return this._tagClass == i10;
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObjectParser
    public ASN1Encodable parseBaseUniversal(boolean z10, int i10) throws IOException {
        return z10 ? this._parser.parseObject(i10) : this._parser.parseImplicitConstructedIL(i10);
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObjectParser
    public ASN1Encodable parseExplicitBaseObject() throws IOException {
        return this._parser.readObject();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObjectParser
    public ASN1TaggedObjectParser parseExplicitBaseTagged() throws IOException {
        return this._parser.parseTaggedObject();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObjectParser
    public ASN1TaggedObjectParser parseImplicitBaseTagged(int i10, int i11) throws IOException {
        return new BERTaggedObjectParser(i10, i11, this._parser);
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new ASN1ParsingException(e10.getMessage());
        }
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObjectParser
    public boolean hasContextTag(int i10) {
        return this._tagClass == 128 && this._tagNo == i10;
    }
}
