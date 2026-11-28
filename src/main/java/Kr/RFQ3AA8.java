package Kr;

import Or.Db8eU7XV;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends org.bouncycastle.crypto.Jg4Z0Io9 implements LNd998w {
    public byte[] aXYSYCVY;
    public byte[] eLbhX59K;
    public byte[] eszJ2B0a;
    public org.bouncycastle.crypto.N1vNRFSd ivfTYNl;
    public boolean osx7Pl0E;
    public int zDWsfFRp;

    public RFQ3AA8(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this.ivfTYNl = n1vNRFSd;
        int iEszJ2B0a = n1vNRFSd.eszJ2B0a();
        this.zDWsfFRp = iEszJ2B0a;
        this.eszJ2B0a = new byte[iEszJ2B0a];
        this.aXYSYCVY = new byte[iEszJ2B0a];
        this.eLbhX59K = new byte[iEszJ2B0a];
    }

    private int dUI84(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.zDWsfFRp + i10 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        for (int i12 = 0; i12 < this.zDWsfFRp; i12++) {
            byte[] bArr3 = this.aXYSYCVY;
            bArr3[i12] = (byte) (bArr3[i12] ^ bArr[i10 + i12]);
        }
        int iELbhX59K = this.ivfTYNl.eLbhX59K(this.aXYSYCVY, 0, bArr2, i11);
        byte[] bArr4 = this.aXYSYCVY;
        System.arraycopy(bArr2, i11, bArr4, 0, bArr4.length);
        return iELbhX59K;
    }

    public static LNd998w oZ7qYn(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        return new RFQ3AA8(n1vNRFSd);
    }

    private int osx7Pl0E(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = this.zDWsfFRp;
        if (i10 + i12 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        System.arraycopy(bArr, i10, this.eLbhX59K, 0, i12);
        int iELbhX59K = this.ivfTYNl.eLbhX59K(bArr, i10, bArr2, i11);
        for (int i13 = 0; i13 < this.zDWsfFRp; i13++) {
            int i14 = i11 + i13;
            bArr2[i14] = (byte) (bArr2[i14] ^ this.aXYSYCVY[i13]);
        }
        byte[] bArr3 = this.aXYSYCVY;
        this.aXYSYCVY = this.eLbhX59K;
        this.eLbhX59K = bArr3;
        return iELbhX59K;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        return this.osx7Pl0E ? dUI84(bArr, i10, bArr2, i11) : osx7Pl0E(bArr, i10, bArr2, i11);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.ivfTYNl.eszJ2B0a();
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return this.ivfTYNl.getAlgorithmName() + "/CBC";
    }

    @Override // Kr.LNd998w
    public org.bouncycastle.crypto.N1vNRFSd getUnderlyingCipher() {
        return this.ivfTYNl;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        boolean z11 = this.osx7Pl0E;
        this.osx7Pl0E = z10;
        if (jqavh instanceof Db8eU7XV) {
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            if (bArrEszJ2B0a.length != this.zDWsfFRp) {
                throw new IllegalArgumentException("initialisation vector must be the same length as block size");
            }
            System.arraycopy(bArrEszJ2B0a, 0, this.eszJ2B0a, 0, bArrEszJ2B0a.length);
            jqavh = db8eU7XV.aXYSYCVY();
        } else {
            wt.MY3jR.mK94T(this.eszJ2B0a, (byte) 0);
        }
        reset();
        if (jqavh != null) {
            this.ivfTYNl.init(z10, jqavh);
        } else if (z11 != z10) {
            throw new IllegalArgumentException("cannot change encrypting state without providing key.");
        }
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
        byte[] bArr = this.eszJ2B0a;
        System.arraycopy(bArr, 0, this.aXYSYCVY, 0, bArr.length);
        wt.MY3jR.mK94T(this.eLbhX59K, (byte) 0);
        this.ivfTYNl.reset();
    }
}
