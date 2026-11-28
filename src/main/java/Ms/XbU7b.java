package Ms;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b extends RFQ3AA8 {
    public final byte[] gmzPK;
    public final byte[] zYD7SXW6;

    public XbU7b(LNd998w lNd998w, byte[] bArr) {
        super(false, lNd998w);
        this.gmzPK = wt.MY3jR.c1pvtY(bArr, 0, bArr.length - 32);
        this.zYD7SXW6 = wt.MY3jR.c1pvtY(bArr, bArr.length - 32, bArr.length);
    }

    public static byte[] eLbhX59K(byte[] bArr, byte[] bArr2) {
        return wt.MY3jR.mTWLV(bArr, bArr2);
    }

    public byte[] getEncoded() {
        return eLbhX59K(this.gmzPK, this.zYD7SXW6);
    }

    public XbU7b(LNd998w lNd998w, byte[] bArr, byte[] bArr2) {
        super(false, lNd998w);
        this.gmzPK = wt.MY3jR.oZ7qYn(bArr);
        this.zYD7SXW6 = wt.MY3jR.oZ7qYn(bArr2);
    }
}
