package p021ai.protectt.app.security.attestation.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
class DLTaggedObjectParser extends BERTaggedObjectParser {
    private final boolean _constructed;

    public DLTaggedObjectParser(int i10, int i11, boolean z10, ASN1StreamParser aSN1StreamParser) {
        super(i10, i11, aSN1StreamParser);
        this._constructed = z10;
    }

    private ASN1StreamParser checkConstructed() throws IOException {
        if (this._constructed) {
            return this._parser;
        }
        throw new IOException("Explicit tags must be constructed (see X.690 8.14.2)");
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.BERTaggedObjectParser, p021ai.protectt.app.security.attestation.bouncycastle.asn1.InMemoryRepresentable
    public ASN1Primitive getLoadedObject() throws IOException {
        return this._parser.loadTaggedDL(this._tagClass, this._tagNo, this._constructed);
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.BERTaggedObjectParser, p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObjectParser
    public ASN1Encodable parseBaseUniversal(boolean z10, int i10) throws IOException {
        if (z10) {
            return checkConstructed().parseObject(i10);
        }
        return this._constructed ? this._parser.parseImplicitConstructedDL(i10) : this._parser.parseImplicitPrimitive(i10);
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.BERTaggedObjectParser, p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObjectParser
    public ASN1Encodable parseExplicitBaseObject() throws IOException {
        return checkConstructed().readObject();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.BERTaggedObjectParser, p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObjectParser
    public ASN1TaggedObjectParser parseExplicitBaseTagged() throws IOException {
        return checkConstructed().parseTaggedObject();
    }

    @Override // p021ai.protectt.app.security.attestation.bouncycastle.asn1.BERTaggedObjectParser, p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObjectParser
    public ASN1TaggedObjectParser parseImplicitBaseTagged(int i10, int i11) throws IOException {
        return new DLTaggedObjectParser(i10, i11, this._constructed, this._parser);
    }
}
