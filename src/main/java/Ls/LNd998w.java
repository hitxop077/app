package Ls;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w extends AAnYcst {
    public final byte[] dNE3s;
    public final byte[] fdmP9GD;
    public final byte[] gmzPK;
    public final byte[] pz7TsV;
    public final byte[] vskcqLTQ;
    public final byte[] xINpNt2d;
    public final byte[] zYD7SXW6;

    public LNd998w(RFQ3AA8 rfq3aa8, byte[] bArr, N1vNRFSd n1vNRFSd) {
        super(true, rfq3aa8);
        MY3jR mY3jREszJ2B0a = rfq3aa8.eszJ2B0a(null);
        this.gmzPK = wt.MY3jR.c1pvtY(bArr, 0, 32);
        this.zYD7SXW6 = wt.MY3jR.c1pvtY(bArr, 32, 64);
        this.xINpNt2d = wt.MY3jR.c1pvtY(bArr, 64, 128);
        int iAXYSYCVY = (mY3jREszJ2B0a.aXYSYCVY() * mY3jREszJ2B0a.eLbhX59K()) + 128;
        this.fdmP9GD = wt.MY3jR.c1pvtY(bArr, 128, iAXYSYCVY);
        int iEszJ2B0a = (mY3jREszJ2B0a.eszJ2B0a() * mY3jREszJ2B0a.eLbhX59K()) + iAXYSYCVY;
        this.vskcqLTQ = wt.MY3jR.c1pvtY(bArr, iAXYSYCVY, iEszJ2B0a);
        this.pz7TsV = wt.MY3jR.c1pvtY(bArr, iEszJ2B0a, (mY3jREszJ2B0a.eszJ2B0a() * 416) + iEszJ2B0a);
        if (n1vNRFSd != null) {
            this.dNE3s = n1vNRFSd.zDWsfFRp();
        } else {
            this.dNE3s = null;
        }
    }

    public N1vNRFSd eLbhX59K() {
        return new N1vNRFSd(aXYSYCVY(), this.gmzPK, this.dNE3s);
    }

    public byte[] getEncoded() {
        return wt.MY3jR.rtsRj(new byte[][]{this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV});
    }

    public LNd998w(RFQ3AA8 rfq3aa8, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7) {
        super(true, rfq3aa8);
        this.gmzPK = wt.MY3jR.oZ7qYn(bArr);
        this.zYD7SXW6 = wt.MY3jR.oZ7qYn(bArr2);
        this.xINpNt2d = wt.MY3jR.oZ7qYn(bArr3);
        this.fdmP9GD = wt.MY3jR.oZ7qYn(bArr4);
        this.vskcqLTQ = wt.MY3jR.oZ7qYn(bArr5);
        this.pz7TsV = wt.MY3jR.oZ7qYn(bArr6);
        this.dNE3s = wt.MY3jR.oZ7qYn(bArr7);
    }
}
