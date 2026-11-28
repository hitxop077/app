package p609tt;

import Or.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR extends AAnYcst {
    public byte[] gmzPK;
    public int vo5p9AUA;

    public MY3jR(int i10, byte[] bArr) {
        super(true);
        if (bArr.length != RFQ3AA8.eszJ2B0a(i10)) {
            throw new IllegalArgumentException("invalid key size for security category");
        }
        this.vo5p9AUA = i10;
        this.gmzPK = wt.MY3jR.oZ7qYn(bArr);
    }

    public byte[] aXYSYCVY() {
        return wt.MY3jR.oZ7qYn(this.gmzPK);
    }

    public int eLbhX59K() {
        return this.vo5p9AUA;
    }
}
