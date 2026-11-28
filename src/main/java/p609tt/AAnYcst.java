package p609tt;

import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst extends Or.AAnYcst {
    public byte[] gmzPK;
    public int vo5p9AUA;

    public AAnYcst(int i10, byte[] bArr) {
        super(false);
        if (bArr.length != RFQ3AA8.aXYSYCVY(i10)) {
            throw new IllegalArgumentException("invalid key size for security category");
        }
        this.vo5p9AUA = i10;
        this.gmzPK = MY3jR.oZ7qYn(bArr);
    }

    public byte[] aXYSYCVY() {
        return MY3jR.oZ7qYn(this.gmzPK);
    }

    public int eLbhX59K() {
        return this.vo5p9AUA;
    }
}
