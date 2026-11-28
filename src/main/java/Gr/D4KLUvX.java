package Gr;

import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class D4KLUvX implements org.bouncycastle.crypto.N1vNRFSd {
    public boolean ivfTYNl;
    public int[] eszJ2B0a = new int[4];
    public int[] aXYSYCVY = new int[32];
    public int[] eLbhX59K = new int[32];
    public boolean zDWsfFRp = false;

    private int dUI84(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iIvfTYNl = ivfTYNl(bArr, i10);
        int iIvfTYNl2 = ivfTYNl(bArr, i10 + 4);
        for (int i12 = 0; i12 < 32; i12++) {
            iIvfTYNl += (((iIvfTYNl2 << 4) ^ (iIvfTYNl2 >>> 5)) + iIvfTYNl2) ^ this.aXYSYCVY[i12];
            iIvfTYNl2 += (((iIvfTYNl << 4) ^ (iIvfTYNl >>> 5)) + iIvfTYNl) ^ this.eLbhX59K[i12];
        }
        rjljd6i(iIvfTYNl, bArr2, i11);
        rjljd6i(iIvfTYNl2, bArr2, i11 + 4);
        return 8;
    }

    private int ivfTYNl(byte[] bArr, int i10) {
        int i11 = ((bArr[i10 + 1] & UByte.MAX_VALUE) << 16) | (bArr[i10] << 24);
        return (bArr[i10 + 3] & UByte.MAX_VALUE) | i11 | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 8);
    }

    private void oZ7qYn(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("Key size must be 128 bits.");
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < 4) {
            this.eszJ2B0a[i10] = ivfTYNl(bArr, i11);
            i10++;
            i11 += 4;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < 32; i13++) {
            int[] iArr = this.aXYSYCVY;
            int[] iArr2 = this.eszJ2B0a;
            iArr[i13] = iArr2[i12 & 3] + i12;
            i12 -= 1640531527;
            this.eLbhX59K[i13] = iArr2[(i12 >>> 11) & 3] + i12;
        }
    }

    private int osx7Pl0E(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iIvfTYNl = ivfTYNl(bArr, i10);
        int iIvfTYNl2 = ivfTYNl(bArr, i10 + 4);
        for (int i12 = 31; i12 >= 0; i12--) {
            iIvfTYNl2 -= (((iIvfTYNl << 4) ^ (iIvfTYNl >>> 5)) + iIvfTYNl) ^ this.eLbhX59K[i12];
            iIvfTYNl -= (((iIvfTYNl2 << 4) ^ (iIvfTYNl2 >>> 5)) + iIvfTYNl2) ^ this.aXYSYCVY[i12];
        }
        rjljd6i(iIvfTYNl, bArr2, i11);
        rjljd6i(iIvfTYNl2, bArr2, i11 + 4);
        return 8;
    }

    private void rjljd6i(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) (i10 >>> 24);
        bArr[i11 + 1] = (byte) (i10 >>> 16);
        bArr[i11 + 2] = (byte) (i10 >>> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (!this.zDWsfFRp) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        }
        if (i10 + 8 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i11 + 8 <= bArr2.length) {
            return this.ivfTYNl ? dUI84(bArr, i10, bArr2, i11) : osx7Pl0E(bArr, i10, bArr2, i11);
        }
        throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "XTEA";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("invalid parameter passed to TEA init - " + jqavh.getClass().getName());
        }
        this.ivfTYNl = z10;
        this.zDWsfFRp = true;
        oZ7qYn(((Or.VX4rr) jqavh).aXYSYCVY());
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 128, jqavh, TPlO3.eszJ2B0a(z10)));
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
