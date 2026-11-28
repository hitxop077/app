package Ys;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b extends LNd998w {
    public final AAnYcst gmzPK;
    public final MY3jR zYD7SXW6;

    public XbU7b(N1vNRFSd n1vNRFSd, byte[] bArr) {
        super(true, n1vNRFSd);
        int iAXYSYCVY = n1vNRFSd.aXYSYCVY();
        int i10 = iAXYSYCVY * 4;
        if (bArr.length != i10) {
            throw new IllegalArgumentException("private key encoding does not match parameters");
        }
        int i11 = iAXYSYCVY * 2;
        this.gmzPK = new AAnYcst(wt.MY3jR.c1pvtY(bArr, 0, iAXYSYCVY), wt.MY3jR.c1pvtY(bArr, iAXYSYCVY, i11));
        int i12 = iAXYSYCVY * 3;
        this.zYD7SXW6 = new MY3jR(wt.MY3jR.c1pvtY(bArr, i11, i12), wt.MY3jR.c1pvtY(bArr, i12, i10));
    }

    public byte[] eLbhX59K() {
        MY3jR mY3jR = this.zYD7SXW6;
        return wt.MY3jR.mTWLV(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY);
    }

    public byte[] getEncoded() {
        AAnYcst aAnYcst = this.gmzPK;
        byte[] bArr = aAnYcst.eszJ2B0a;
        byte[] bArr2 = aAnYcst.aXYSYCVY;
        MY3jR mY3jR = this.zYD7SXW6;
        return wt.MY3jR.rtsRj(new byte[][]{bArr, bArr2, mY3jR.eszJ2B0a, mY3jR.aXYSYCVY});
    }

    public XbU7b(N1vNRFSd n1vNRFSd, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(true, n1vNRFSd);
        this.gmzPK = new AAnYcst(bArr, bArr2);
        this.zYD7SXW6 = new MY3jR(bArr3, bArr4);
    }
}
