package p487ps;

import java.io.IOException;
import java.security.Principal;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.AliKj1I;
import p211gr.U080F;
import p637ur.RFQ3AA8;
import p696wr.ZQB7k;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd extends ZQB7k implements Principal {
    public N1vNRFSd(RFQ3AA8 rfq3aa8) {
        super((AliKj1I) rfq3aa8.toASN1Primitive());
    }

    public static AliKj1I c1pvtY(U080F u080f) throws IOException {
        try {
            return AliKj1I.egsKh(u080f.uTIfLNK0());
        } catch (IllegalArgumentException e10) {
            throw new IOException("not an ASN.1 Sequence: " + e10);
        }
    }

    @Override // p211gr.O5Z56VT6, wt.N1vNRFSd
    public byte[] getEncoded() {
        try {
            return eLbhX59K(ASN1Encoding.DER);
        } catch (IOException e10) {
            throw new RuntimeException(e10.toString());
        }
    }

    @Override // java.security.Principal
    public String getName() {
        return toString();
    }

    public N1vNRFSd(ZQB7k zQB7k) {
        super((AliKj1I) zQB7k.toASN1Primitive());
    }

    public N1vNRFSd(byte[] bArr) {
        super(c1pvtY(new U080F(bArr)));
    }
}
