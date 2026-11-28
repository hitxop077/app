package Ys;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 extends LNd998w {
    public final MY3jR gmzPK;

    public W7Cnq5(N1vNRFSd n1vNRFSd, byte[] bArr) {
        super(false, n1vNRFSd);
        int iAXYSYCVY = n1vNRFSd.aXYSYCVY();
        int i10 = iAXYSYCVY * 2;
        if (bArr.length != i10) {
            throw new IllegalArgumentException("public key encoding does not match parameters");
        }
        this.gmzPK = new MY3jR(wt.MY3jR.c1pvtY(bArr, 0, iAXYSYCVY), wt.MY3jR.c1pvtY(bArr, iAXYSYCVY, i10));
    }

    public byte[] getEncoded() {
        MY3jR mY3jR = this.gmzPK;
        return wt.MY3jR.mTWLV(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY);
    }
}
