package Ts;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w extends MY3jR {
    public final byte[] gmzPK;
    public final byte[] zYD7SXW6;

    public LNd998w(AAnYcst aAnYcst, byte[] bArr) {
        super(false, aAnYcst);
        byte[] bArrC1pvtY = wt.MY3jR.c1pvtY(bArr, 0, 32);
        this.gmzPK = bArrC1pvtY;
        this.zYD7SXW6 = wt.MY3jR.c1pvtY(bArr, bArrC1pvtY.length, bArr.length);
    }

    public byte[] getEncoded() {
        byte[] bArr = new byte[aXYSYCVY().eszJ2B0a()];
        byte[] bArr2 = this.gmzPK;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        byte[] bArr3 = this.zYD7SXW6;
        System.arraycopy(bArr3, 0, bArr, this.gmzPK.length, bArr3.length);
        return bArr;
    }
}
