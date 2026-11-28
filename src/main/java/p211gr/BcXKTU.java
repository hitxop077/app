package p211gr;

import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;

/* JADX INFO: loaded from: classes5.dex */
public class BcXKTU extends Jg4Z0Io9 {
    public BcXKTU(XbU7b xbU7b) {
        super(xbU7b.toASN1Primitive().eLbhX59K(ASN1Encoding.DER));
    }

    public static void d3penA(H8UuVVi h8UuVVi, boolean z10, byte[] bArr, int i10, int i11) {
        h8UuVVi.mTWLV(z10, 4, bArr, i10, i11);
    }

    public static int myMyVU(boolean z10, int i10) {
        return H8UuVVi.dUI84(z10, i10);
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return false;
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) {
        h8UuVVi.yxejkub(z10, 4, this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, this.njNibPNp.length);
    }

    public BcXKTU(byte[] bArr) {
        super(bArr);
    }

    @Override // p211gr.Jg4Z0Io9, p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        return this;
    }

    @Override // p211gr.Jg4Z0Io9, p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        return this;
    }
}
