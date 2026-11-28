package p211gr;

import java.io.IOException;
import kotlin.UByte;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;

/* JADX INFO: loaded from: classes5.dex */
public class CuakH3s9 extends AAnYcst {
    public CuakH3s9(XbU7b xbU7b) {
        super(xbU7b.toASN1Primitive().eLbhX59K(ASN1Encoding.DER), 0);
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return false;
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        byte[] bArr = this.njNibPNp;
        int i10 = bArr[0] & UByte.MAX_VALUE;
        int length = bArr.length - 1;
        byte b10 = bArr[length];
        byte b11 = (byte) ((255 << i10) & b10);
        if (b10 == b11) {
            h8UuVVi.yxejkub(z10, 3, bArr);
        } else {
            h8UuVVi.rJCQt16(z10, 3, bArr, 0, length, b11);
        }
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, this.njNibPNp.length);
    }

    public CuakH3s9(byte[] bArr) {
        this(bArr, 0);
    }

    public CuakH3s9(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    public CuakH3s9(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    @Override // p211gr.AAnYcst, p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        return this;
    }

    @Override // p211gr.AAnYcst, p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        return this;
    }
}
