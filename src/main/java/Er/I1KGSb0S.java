package Er;

import org.bouncycastle.crypto.Kuh1mAB7;

/* JADX INFO: loaded from: classes5.dex */
public class I1KGSb0S implements Kuh1mAB7, org.bouncycastle.crypto.LksRT6 {
    public static final byte[] ivfTYNl = wt.AXWzg4r.dUI84("TupleHash");
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final LNd998w eszJ2B0a;
    public boolean zDWsfFRp;

    public I1KGSb0S(int i10, byte[] bArr, int i11) {
        this.eszJ2B0a = new LNd998w(i10, ivfTYNl, bArr);
        this.aXYSYCVY = i10;
        this.eLbhX59K = (i11 + 7) / 8;
        reset();
    }

    private void eszJ2B0a(int i10) {
        byte[] bArrZDWsfFRp = UvR31Td.zDWsfFRp(((long) i10) * 8);
        this.eszJ2B0a.update(bArrZDWsfFRp, 0, bArrZDWsfFRp.length);
        this.zDWsfFRp = false;
    }

    @Override // org.bouncycastle.crypto.Kuh1mAB7
    public int aXYSYCVY(byte[] bArr, int i10, int i11) {
        if (this.zDWsfFRp) {
            eszJ2B0a(getDigestSize());
        }
        int iAXYSYCVY = this.eszJ2B0a.aXYSYCVY(bArr, i10, i11);
        reset();
        return iAXYSYCVY;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        if (this.zDWsfFRp) {
            eszJ2B0a(getDigestSize());
        }
        int iAXYSYCVY = this.eszJ2B0a.aXYSYCVY(bArr, i10, getDigestSize());
        reset();
        return iAXYSYCVY;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "TupleHash" + this.eszJ2B0a.getAlgorithmName().substring(6);
    }

    @Override // org.bouncycastle.crypto.IMpOqqn
    public int getByteLength() {
        return this.eszJ2B0a.getByteLength();
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return this.eLbhX59K;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        this.eszJ2B0a.reset();
        this.zDWsfFRp = true;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) {
        byte[] bArrEszJ2B0a = UvR31Td.eszJ2B0a(b10);
        this.eszJ2B0a.update(bArrEszJ2B0a, 0, bArrEszJ2B0a.length);
    }

    public I1KGSb0S(I1KGSb0S i1KGSb0S) {
        LNd998w lNd998w = new LNd998w(i1KGSb0S.eszJ2B0a);
        this.eszJ2B0a = lNd998w;
        int i10 = lNd998w.osx7Pl0E;
        this.aXYSYCVY = i10;
        this.eLbhX59K = (i10 * 2) / 8;
        this.zDWsfFRp = i1KGSb0S.zDWsfFRp;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) {
        byte[] bArrAXYSYCVY = UvR31Td.aXYSYCVY(bArr, i10, i11);
        this.eszJ2B0a.update(bArrAXYSYCVY, 0, bArrAXYSYCVY.length);
    }
}
