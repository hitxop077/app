package Er;

import org.bouncycastle.crypto.Kuh1mAB7;

/* JADX INFO: loaded from: classes5.dex */
public class AXWzg4r implements Kuh1mAB7, org.bouncycastle.crypto.LksRT6 {
    public static final byte[] q1ORKN = wt.AXWzg4r.dUI84("ParallelHash");
    public final LNd998w aXYSYCVY;
    public final byte[] dUI84;
    public final int eLbhX59K;
    public final LNd998w eszJ2B0a;
    public final int ivfTYNl;
    public boolean oZ7qYn;
    public final byte[] osx7Pl0E;
    public final org.bouncycastle.crypto.SFMiYa qLLw0g;
    public int rjljd6i;
    public final int zDWsfFRp;
    public int zPJpxWz;

    public AXWzg4r(int i10, byte[] bArr, int i11, int i12) {
        this(i10, bArr, i11, i12, org.bouncycastle.crypto.SFMiYa.ANY);
    }

    private void eszJ2B0a() {
        eLbhX59K(this.osx7Pl0E, 0, this.zPJpxWz);
        this.zPJpxWz = 0;
    }

    @Override // org.bouncycastle.crypto.Kuh1mAB7
    public int aXYSYCVY(byte[] bArr, int i10, int i11) {
        if (this.oZ7qYn) {
            zDWsfFRp(this.zDWsfFRp);
        }
        int iAXYSYCVY = this.eszJ2B0a.aXYSYCVY(bArr, i10, i11);
        reset();
        return iAXYSYCVY;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        if (this.oZ7qYn) {
            zDWsfFRp(this.zDWsfFRp);
        }
        int iAXYSYCVY = this.eszJ2B0a.aXYSYCVY(bArr, i10, getDigestSize());
        reset();
        return iAXYSYCVY;
    }

    public final void eLbhX59K(byte[] bArr, int i10, int i11) {
        this.aXYSYCVY.update(bArr, i10, i11);
        LNd998w lNd998w = this.aXYSYCVY;
        byte[] bArr2 = this.dUI84;
        lNd998w.aXYSYCVY(bArr2, 0, bArr2.length);
        LNd998w lNd998w2 = this.eszJ2B0a;
        byte[] bArr3 = this.dUI84;
        lNd998w2.update(bArr3, 0, bArr3.length);
        this.rjljd6i++;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "ParallelHash" + this.eszJ2B0a.getAlgorithmName().substring(6);
    }

    @Override // org.bouncycastle.crypto.IMpOqqn
    public int getByteLength() {
        return this.eszJ2B0a.getByteLength();
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return this.zDWsfFRp;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        this.eszJ2B0a.reset();
        wt.MY3jR.dUI84(this.osx7Pl0E);
        byte[] bArrELbhX59K = UvR31Td.eLbhX59K(this.ivfTYNl);
        this.eszJ2B0a.update(bArrELbhX59K, 0, bArrELbhX59K.length);
        this.rjljd6i = 0;
        this.zPJpxWz = 0;
        this.oZ7qYn = true;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) {
        byte[] bArr = this.osx7Pl0E;
        int i10 = this.zPJpxWz;
        int i11 = i10 + 1;
        this.zPJpxWz = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            eszJ2B0a();
        }
    }

    public final void zDWsfFRp(int i10) {
        if (this.zPJpxWz != 0) {
            eszJ2B0a();
        }
        byte[] bArrZDWsfFRp = UvR31Td.zDWsfFRp(this.rjljd6i);
        byte[] bArrZDWsfFRp2 = UvR31Td.zDWsfFRp(i10 * 8);
        this.eszJ2B0a.update(bArrZDWsfFRp, 0, bArrZDWsfFRp.length);
        this.eszJ2B0a.update(bArrZDWsfFRp2, 0, bArrZDWsfFRp2.length);
        this.oZ7qYn = false;
    }

    public AXWzg4r(int i10, byte[] bArr, int i11, int i12, org.bouncycastle.crypto.SFMiYa sFMiYa) {
        this.eszJ2B0a = new LNd998w(i10, q1ORKN, bArr);
        this.aXYSYCVY = new LNd998w(i10, new byte[0], new byte[0]);
        this.eLbhX59K = i10;
        this.ivfTYNl = i11;
        this.zDWsfFRp = (i12 + 7) / 8;
        this.osx7Pl0E = new byte[i11];
        this.dUI84 = new byte[(i10 * 2) / 8];
        this.qLLw0g = sFMiYa;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, i10, sFMiYa));
        reset();
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        int iMax = Math.max(0, i11);
        if (this.zPJpxWz != 0) {
            while (i12 < iMax) {
                int i13 = this.zPJpxWz;
                byte[] bArr2 = this.osx7Pl0E;
                if (i13 == bArr2.length) {
                    break;
                }
                this.zPJpxWz = i13 + 1;
                bArr2[i13] = bArr[i12 + i10];
                i12++;
            }
            if (this.zPJpxWz == this.osx7Pl0E.length) {
                eszJ2B0a();
            }
        }
        if (i12 < iMax) {
            while (true) {
                int i14 = iMax - i12;
                int i15 = this.ivfTYNl;
                if (i14 < i15) {
                    break;
                }
                eLbhX59K(bArr, i10 + i12, i15);
                i12 += this.ivfTYNl;
            }
        }
        while (i12 < iMax) {
            update(bArr[i12 + i10]);
            i12++;
        }
    }

    public AXWzg4r(AXWzg4r aXWzg4r) {
        this.eszJ2B0a = new LNd998w(aXWzg4r.eszJ2B0a);
        this.aXYSYCVY = new LNd998w(aXWzg4r.aXYSYCVY);
        int i10 = aXWzg4r.eLbhX59K;
        this.eLbhX59K = i10;
        this.ivfTYNl = aXWzg4r.ivfTYNl;
        this.zDWsfFRp = aXWzg4r.zDWsfFRp;
        this.osx7Pl0E = wt.MY3jR.oZ7qYn(aXWzg4r.osx7Pl0E);
        this.dUI84 = wt.MY3jR.oZ7qYn(aXWzg4r.dUI84);
        org.bouncycastle.crypto.SFMiYa sFMiYa = aXWzg4r.qLLw0g;
        this.qLLw0g = sFMiYa;
        this.oZ7qYn = aXWzg4r.oZ7qYn;
        this.rjljd6i = aXWzg4r.rjljd6i;
        this.zPJpxWz = aXWzg4r.zPJpxWz;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, i10, sFMiYa));
    }
}
