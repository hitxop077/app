package Gr;

import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class ZnYtB8l implements org.bouncycastle.crypto.N1vNRFSd {
    public int aXYSYCVY;
    public int eLbhX59K;
    public int eszJ2B0a;
    public boolean ivfTYNl = false;
    public boolean osx7Pl0E;
    public int zDWsfFRp;

    private int dUI84(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iIvfTYNl = ivfTYNl(bArr, i10);
        int iIvfTYNl2 = ivfTYNl(bArr, i10 + 4);
        int i12 = iIvfTYNl;
        int i13 = 0;
        for (int i14 = 0; i14 != 32; i14++) {
            i13 -= 1640531527;
            i12 += (((iIvfTYNl2 << 4) + this.eszJ2B0a) ^ (iIvfTYNl2 + i13)) ^ ((iIvfTYNl2 >>> 5) + this.aXYSYCVY);
            iIvfTYNl2 += (((i12 << 4) + this.eLbhX59K) ^ (i12 + i13)) ^ ((i12 >>> 5) + this.zDWsfFRp);
        }
        rjljd6i(i12, bArr2, i11);
        rjljd6i(iIvfTYNl2, bArr2, i11 + 4);
        return 8;
    }

    private void oZ7qYn(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("Key size must be 128 bits.");
        }
        this.eszJ2B0a = ivfTYNl(bArr, 0);
        this.aXYSYCVY = ivfTYNl(bArr, 4);
        this.eLbhX59K = ivfTYNl(bArr, 8);
        this.zDWsfFRp = ivfTYNl(bArr, 12);
    }

    private int osx7Pl0E(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iIvfTYNl = ivfTYNl(bArr, i10);
        int iIvfTYNl2 = ivfTYNl(bArr, i10 + 4);
        int i12 = -957401312;
        for (int i13 = 0; i13 != 32; i13++) {
            iIvfTYNl2 -= (((iIvfTYNl << 4) + this.eLbhX59K) ^ (iIvfTYNl + i12)) ^ ((iIvfTYNl >>> 5) + this.zDWsfFRp);
            iIvfTYNl -= (((iIvfTYNl2 << 4) + this.eszJ2B0a) ^ (iIvfTYNl2 + i12)) ^ ((iIvfTYNl2 >>> 5) + this.aXYSYCVY);
            i12 += 1640531527;
        }
        rjljd6i(iIvfTYNl, bArr2, i11);
        rjljd6i(iIvfTYNl2, bArr2, i11 + 4);
        return 8;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (!this.ivfTYNl) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        }
        if (i10 + 8 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i11 + 8 <= bArr2.length) {
            return this.osx7Pl0E ? dUI84(bArr, i10, bArr2, i11) : osx7Pl0E(bArr, i10, bArr2, i11);
        }
        throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "TEA";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("invalid parameter passed to TEA init - " + jqavh.getClass().getName());
        }
        this.osx7Pl0E = z10;
        this.ivfTYNl = true;
        oZ7qYn(((Or.VX4rr) jqavh).aXYSYCVY());
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 128, jqavh, TPlO3.eszJ2B0a(z10)));
    }

    public final int ivfTYNl(byte[] bArr, int i10) {
        int i11 = ((bArr[i10 + 1] & UByte.MAX_VALUE) << 16) | (bArr[i10] << 24);
        return (bArr[i10 + 3] & UByte.MAX_VALUE) | i11 | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 8);
    }

    public final void rjljd6i(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) (i10 >>> 24);
        bArr[i11 + 1] = (byte) (i10 >>> 16);
        bArr[i11 + 2] = (byte) (i10 >>> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
